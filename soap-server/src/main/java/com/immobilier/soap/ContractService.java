package com.immobilier.soap;
import jakarta.jws.WebService;
import jakarta.jws.WebMethod;

@WebService
public interface ContractService {
    @WebMethod
    String generateContract(long bienId, long acheteurId);

    @WebMethod
    String signContract(String contractXml);
}
