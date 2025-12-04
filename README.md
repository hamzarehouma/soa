ProjetImmobilier - Multi-module Maven project
===========================================

Modules:
 - corba-server : IDL (BienService.idl) + serveur CORBA (Java). Requires IDL-to-Java stubs generation.
 - rest-server  : Servlets (Jakarta) exposant /annonces and /utilisateurs. Publie notifications JMS via ActiveMQ.
 - soap-server  : JAX-WS SOAP service ContractService (generate/sign).
 - client       : Console client that listens JMS notifications and calls REST/SOAP (CORBA client placeholders).

Pré-requis:
 - Java 11+
 - Maven
 - Apache ActiveMQ (démarré sur tcp://localhost:61616)
 - Tomcat 10+ (ou tout container Jakarta EE compatible) pour déployer rest-server.war
 - Pour CORBA: idl compiler (idlj or jacorb idl2java) et un ORB / NameService compatible (tnameserv / JacORB)

Étapes rapides pour tester:
1) Démarrer ActiveMQ (par ex. unzip apache-activemq, puis `bin/activemq start`)
2) Générer stubs CORBA (optionnel si vous utilisez JacORB):
   cd corba-server/src/main/idl
   idlj -fall BienService.idl -td ../../java
   (ou utiliser jacorb idl2java)
3) Compiler les modules:
   mvn -pl corba-server,rest-server,soap-server,client -am clean package
4) Déployer rest-server/target/rest-server.war sur Tomcat (context /rest-server)
5) Lancer le SOAP server (standalone):
   java -cp soap-server/target/soap-server-1.0-SNAPSHOT.jar com.immobilier.soap.SoapServerLauncher
6) Lancer CORBA server (après avoir généré stubs et démarré naming service si nécessaire):
   java -cp corba-server/target/corba-server-1.0-SNAPSHOT.jar com.immobilier.corba.CorbaServer
7) Lancer le client console:
   java -cp client/target/client-1.0-SNAPSHOT.jar com.immobilier.client.ConsoleClient

Remarques:
 - Le code CORBA suppose que vous avez généré les classes Java à partir de l'IDL (package Immobilier).
 - Pour SOAP client, vous pouvez faire `wsimport` sur http://localhost:9000/soap/ContractService?wsdl pour générer les classes client.
 - Les implémentations sont en mémoire (pas de base de données). Ce projet est une base pour développement et intégration.

