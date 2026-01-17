package org.example;

import org.example.service.AbsenteismeServiceImpl;
import javax.xml.ws.Endpoint;

/**
 * Classe pour publier le service web
 */
public class ServicePublisher {

    private static final String URL = "http://localhost:8080/absenteisme";

    public static void main(String[] args) {
        System.out.println("  Démarrage du Service Web d'Absentéisme");

        try {
            // Publier le service web
            Endpoint endpoint = Endpoint.publish(URL, new AbsenteismeServiceImpl());

            System.out.println("✓ Service web publié avec succès!");
            System.out.println("✓ URL du service: " + URL);
            System.out.println("✓ WSDL disponible à: " + URL + "?wsdl");
            System.out.println();
            System.out.println("Le service est maintenant en écoute...");
            System.out.println("Appuyez sur Ctrl+C pour arrêter le service");

            // Garder le service actif
            Thread.currentThread().join();

        } catch (Exception e) {
            System.err.println("✗ Erreur lors du démarrage du service:");
            e.printStackTrace();
        }
    }
}

