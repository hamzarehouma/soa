package com.immobilier.client;
import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class NotificationConsumer {
    private String brokerUrl = "tcp://localhost:61616";
    private String topicName = "Notifications";
    private Connection conn;

    public void startListening() throws JMSException {
        ConnectionFactory factory = new ActiveMQConnectionFactory(brokerUrl);
        conn = factory.createConnection();
        conn.start();
        Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE);
        Destination dest = session.createTopic(topicName);
        MessageConsumer consumer = session.createConsumer(dest);
        consumer.setMessageListener(message -> {
            if (message instanceof TextMessage) {
                try {
                    System.out.println("[Notification reçue] " + ((TextMessage) message).getText());
                } catch (JMSException e) { e.printStackTrace(); }
            }
        });
        System.out.println("Notification consumer démarré (ActiveMQ).");
    }

    public void stop() {
        try { if (conn != null) conn.close(); } catch(Exception e){}
    }
}
