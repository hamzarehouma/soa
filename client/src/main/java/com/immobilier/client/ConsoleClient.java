package com.immobilier.client;
import java.util.*;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.hc.client5.http.fluent.Request;

public class ConsoleClient {
    private static final Scanner sc = new Scanner(System.in);
    private static final ObjectMapper mapper = new ObjectMapper();

    public static void main(String[] args) throws Exception {
        NotificationConsumer consumer = new NotificationConsumer();
        consumer.startListening();
        System.out.println("Client unifié démarré. Tapez l'option:");
        printMenu();
        while(true){
            String cmd = sc.nextLine().trim();
            switch(cmd){
                case "1": addBienViaCorba(); break;
                case "2": listBiensViaCorba(); break;
                case "3": createAnnonceViaRest(); break;
                case "4": listAnnoncesViaRest(); break;
                case "5": generateContractViaSoap(); break;
                case "q": consumer.stop(); System.exit(0); break;
                default: printMenu();
            }
        }
    }

    private static void printMenu(){
        System.out.println("1) Ajouter bien via CORBA (non implémenté — générer stubs IDL)");
        System.out.println("2) Lister biens via CORBA (non implémenté)");
        System.out.println("3) Créer annonce via REST");
        System.out.println("4) Lister annonces via REST");
        System.out.println("5) Générer contrat via SOAP");
        System.out.println("q) Quit");
    }

    private static void addBienViaCorba() {
        System.out.println("Option CORBA : configurer ORB et générer stubs depuis l'IDL pour utiliser.");
    }

    private static void listBiensViaCorba() {
        System.out.println("Option CORBA : configurer ORB et générer stubs depuis l'IDL pour utiliser.");
    }

    private static void createAnnonceViaRest() throws Exception {
        System.out.print("bienId: ");
        long bienId = Long.parseLong(sc.nextLine().trim());
        System.out.print("description: ");
        String desc = sc.nextLine().trim();
        Map<String,Object> payload = new HashMap<>();
        payload.put("bienId", bienId);
        payload.put("description", desc);
        String json = mapper.writeValueAsString(payload);
        String resp = Request.post("http://localhost:8080/rest-server/annonces")
                .bodyString(json, org.apache.hc.core5.http.ContentType.APPLICATION_JSON)
                .execute()
                .returnContent()
                .asString();
        System.out.println("Annonce créée: " + resp);
    }

    private static void listAnnoncesViaRest() throws Exception {
        String resp = Request.get("http://localhost:8080/rest-server/annonces")
                .execute().returnContent().asString();
        System.out.println("Annonces: " + resp);
    }

    private static void generateContractViaSoap() throws Exception {
        System.out.println("Appel SOAP simple (utiliser wsimport pour générer un client si nécessaire). ");
        System.out.print("bienId: ");
        long bienId = Long.parseLong(sc.nextLine().trim());
        System.out.print("acheteurId: ");
        long acheteurId = Long.parseLong(sc.nextLine().trim());
        // Simple HTTP POST to SOAP endpoint could be implemented; here we instruct user to use wsimport or dynamic client.
        System.out.println("Pour appeler SOAP: wsimport -keep -p com.immobilier.soap http://localhost:9000/soap/ContractService?wsdl");
    }
}
