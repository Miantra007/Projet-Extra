package messageBroker;

import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.MessageProperties;

import java.nio.charset.StandardCharsets;

public class Producer {

    private static final String QUEUE_NAME = "patient_qrcode_queue";

    public static void envoyerPatient(int idPatient) {

        ConnectionFactory factory = new ConnectionFactory();
        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername(System.getenv("RABBITMQ_USER"));
        factory.setPassword(System.getenv("RABBITMQ_PASSWORD"));

        try (
                Connection connection = factory.newConnection();
                Channel channel = connection.createChannel()) {

            // Créer la queue si elle n'existe pas
            channel.queueDeclare(
                    QUEUE_NAME,
                    true,
                    false,
                    false,
                    null);

            // Transformer l'ID en message
            String message = String.valueOf(idPatient);

            // Envoyer le message
            channel.basicPublish(
                    "",
                    QUEUE_NAME,
                    MessageProperties.PERSISTENT_TEXT_PLAIN,
                    message.getBytes(StandardCharsets.UTF_8));

            System.out.println("Patient envoyé dans RabbitMQ : " + idPatient);

        } catch (Exception e) {
            System.out.println("Erreur lors de l'envoi du message RabbitMQ");
            e.printStackTrace();
        }
    }
}