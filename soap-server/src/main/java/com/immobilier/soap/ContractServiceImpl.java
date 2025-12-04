package com.immobilier.soap;
import jakarta.jws.WebService;
import java.time.LocalDateTime;

@WebService(endpointInterface = "com.immobilier.soap.ContractService")
public class ContractServiceImpl implements ContractService {

    @Override
    public String generateContract(long bienId, long acheteurId) {
        String xml = "<contract>" +
            "<id>" + System.currentTimeMillis() + "</id>" +
            "<bienId>" + bienId + "</bienId>" +
            "<acheteurId>" + acheteurId + "</acheteurId>" +
            "<date>" + LocalDateTime.now().toString() + "</date>" +
            "<status>generated</status>" +
            "</contract>";
        System.out.println("Contract generated for bienId=" + bienId + " acheteurId=" + acheteurId);
        return xml;
    }

    @Override
    public String signContract(String contractXml) {
        String signed = contractXml.replace("</contract>", "<signedBy>notary</signedBy></contract>");
        System.out.println("Contract signed.");
        return signed;
    }
}
