package com.immobilier.corba;
import org.omg.CORBA.*;
import org.omg.PortableServer.*;
import org.omg.CosNaming.*;

public class CorbaServer {
    public static void main(String[] args) {
        try {
            ORB orb = ORB.init(args, null);
            POA rootpoa = POAHelper.narrow(orb.resolve_initial_references("RootPOA"));
            rootpoa.the_POAManager().activate();

            BienServiceImpl bienServant = new BienServiceImpl();
            org.omg.CORBA.Object ref = rootpoa.servant_to_reference(bienServant);
            Immobilier.BienService href = Immobilier.BienServiceHelper.narrow(ref);

            org.omg.CORBA.Object objRef = orb.resolve_initial_references("NameService");
            NamingContextExt ncRef = NamingContextExtHelper.narrow(objRef);
            NameComponent[] path = ncRef.to_name("BienService");
            ncRef.rebind(path, href);

            System.out.println("CORBA BienService prêt.");
            orb.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
