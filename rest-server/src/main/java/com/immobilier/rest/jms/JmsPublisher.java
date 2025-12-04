package com.immobilier.rest.jms;
import javax.jms.*;
import org.apache.activemq.ActiveMQConnectionFactory;

public class JmsPublisher {
    private String brokerUrl = "tcp://localhost:61616";
    private String topicName = "Notifications";

    public void publish(String messageText) {
        ConnectionFactory factory = new ActiveMQConnectionFactory(brokerUrl);
        try (Connection conn = factory.createConnection()) {
            conn.start();
            Session session = conn.createSession(false, Session.AUTO_ACKNOWLEDGE);
            Destination dest = session.createTopic(topicName);
            MessageProducer producer = session.createProducer(dest);
            TextMessage msg = session.createTextMessage(messageText);
            producer.send(msg);
            session.close();
        } catch (JMSException e) {
            e.printStackTrace();
        }
    }
}
