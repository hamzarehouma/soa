package com.immobilier.corba;
import Immobilier.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/*
 * IMPORTANT: This implementation assumes you generated IDL Java classes
 * using idlj or jacorb idl compiler and the package is 'Immobilier'.
 *
 * Generate stubs/skeletons before compiling:
 * idlj -fall BienService.idl -td ../java
 *
 */
public class BienServiceImpl extends BienServicePOA {
    private List<Immobilier.Bien> biens = Collections.synchronizedList(new ArrayList<>());
    private AtomicLong seq = new AtomicLong(1);

    @Override
    public long addBien(Immobilier.Bien b) {
        long id = seq.getAndIncrement();
        b.id = id;
        b.disponible = true;
        biens.add(b);
        System.out.println("Bien ajouté id=" + id + " titre=" + b.titre);
        return id;
    }

    @Override
    public Immobilier.Bien[] listBiens() {
        synchronized (biens) {
            return biens.toArray(new Immobilier.Bien[0]);
        }
    }

    @Override
    public boolean checkDisponibilite(long bienId) {
        synchronized (biens) {
            for (Immobilier.Bien b : biens) {
                if (b.id == bienId) return b.disponible;
            }
        }
        return false;
    }
}
