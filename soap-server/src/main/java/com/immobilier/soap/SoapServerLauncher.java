package com.immobilier.soap;
import jakarta.xml.ws.Endpoint;

public class SoapServerLauncher {
    public static void main(String[] args) {
        String url = "http://localhost:9000/soap/ContractService";
        Endpoint.publish(url, new ContractServiceImpl());
        System.out.println("SOAP ContractService publié sur " + url);
    }
}
