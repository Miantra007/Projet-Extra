import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.imageio.ImageIO;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;

import java.awt.image.BufferedImage;

public class Main {

    public static void main(String[] args) throws WriterException, IOException {

        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/Patient/api/patients"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                ObjectMapper mapper = new ObjectMapper();

                // ignorer etatCivil et sexe
                mapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

                Patient[] patients = mapper.readValue(response.body(), Patient[].class);

                for (Patient patient : patients) {

                    int id = patient.getId();

                    String url = "http://localhost:8081/patient/" + id;

                    String dossier = "/usr/local/cdn/patients/" + id + "/qrcode";

                    String chemin = dossier + "/" + id + "-qrcode.jpeg";

                    // Créer le dossier s'il n'existe pas
                    java.nio.file.Files.createDirectories(java.nio.file.Paths.get(dossier));
                    genererQRCode(url, chemin);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void genererQRCode(String contenu, String chemin) throws WriterException, IOException {

        int largeur = 300;
        int hauteur = 300;

        // Générer les données du QR Code
        QRCodeWriter qrCodeWriter = new QRCodeWriter();

        // matrice de pixel
        BitMatrix bitMatrix = qrCodeWriter.encode(
                contenu,
                BarcodeFormat.QR_CODE,
                largeur,
                hauteur);

        // Créer une image à partir des données du QR Code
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

        // Enregistrer l'image au format JPEG
        Path destination = Paths.get(chemin);

        ImageIO.write(image, "JPEG", destination.toFile());
    }
}