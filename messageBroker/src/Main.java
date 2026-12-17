import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

import com.rabbitmq.client.ConnectionFactory;
import com.rabbitmq.client.Connection;
import com.rabbitmq.client.Channel;
import com.rabbitmq.client.DeliverCallback;
import com.rabbitmq.client.MessageProperties;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.awt.image.BufferedImage;

public class Main {

    private static final String QUEUE_NAME = "patient_qrcode_queue";

    public static void main(String[] args) throws WriterException, IOException {

        ConnectionFactory factory = new ConnectionFactory();

        factory.setHost("localhost");
        factory.setPort(5672);
        factory.setUsername(System.getenv("RABBITMQ_USER"));
        factory.setPassword(System.getenv("RABBITMQ_PASSWORD"));

        try {
            Connection connection = factory.newConnection();
            Channel channel = connection.createChannel();

            // Déclarer la même queue que le Producer
            channel.queueDeclare(
                    QUEUE_NAME,
                    true,
                    false,
                    false,
                    null);

            System.out.println("Consumer en attente de messages...");

            // Recevoir les messages
            DeliverCallback callback = (consumerTag, delivery) -> {

                String message = new String(
                        delivery.getBody(),
                        StandardCharsets.UTF_8);

                try {
                    int id = Integer.parseInt(message);

                    System.out.println("Patient reçu : " + id);
                    String url = "http://192.168.43.114:8081/patient/" + id;

                    String dossier = "/usr/local/cdn/patients/" + id + "/qrcode";

                    String chemin = dossier + "/" + id + "-qrcode.jpeg";

                    Files.createDirectories(Paths.get(dossier));

                    genererQRCode(url, chemin);

                    System.out.println("QR Code généré : " + chemin);

                    // Confirmer le traitement du message
                    channel.basicAck(delivery.getEnvelope().getDeliveryTag(), false);

                } catch (NumberFormatException e) {

                    System.out.println("Identifiant patient invalide : " + message);

                    channel.basicNack(
                            delivery.getEnvelope().getDeliveryTag(),
                            false,
                            false);

                } catch (Exception e) {

                    System.out.println("Erreur lors de la génération du QR Code");
                    e.printStackTrace();

                    channel.basicNack(
                            delivery.getEnvelope().getDeliveryTag(),
                            false,
                            true);
                }
            };

            // Désactiver l'acquittement automatique
            channel.basicConsume(QUEUE_NAME, false, callback, consumerTag -> {
            });

        } catch (Exception e) {
            System.out.println("Erreur de connexion à RabbitMQ");
            e.printStackTrace();
        }
    }

    public static void genererQRCode(String contenu, String chemin)
            throws WriterException, IOException {

        int largeur = 300;
        int hauteur = 300;

        QRCodeWriter qrCodeWriter = new QRCodeWriter();

        BitMatrix bitMatrix = qrCodeWriter.encode(
                contenu,
                BarcodeFormat.QR_CODE,
                largeur,
                hauteur);

        BufferedImage image = new BufferedImage(
                largeur,
                hauteur,
                BufferedImage.TYPE_INT_RGB);

        for (int x = 0; x < largeur; x++) {
            for (int y = 0; y < hauteur; y++) {

                if (bitMatrix.get(x, y)) {
                    image.setRGB(x, y, 0x000000);
                } else {
                    image.setRGB(x, y, 0xFFFFFF);
                }
            }
        }

        ImageIO.write(
                image,
                "JPEG",
                Paths.get(chemin).toFile());
    }
}