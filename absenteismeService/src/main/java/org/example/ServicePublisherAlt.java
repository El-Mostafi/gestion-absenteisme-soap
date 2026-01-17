package org.example;

import org.example.service.AbsenteismeServiceImpl;
import javax.xml.ws.Endpoint;

/**
 * Classe pour publier le service web sur le port 8081 (port alternatif)
 */
public class ServicePublisherAlt {
    
    private static final String URL = "http://localhost:8081/absenteisme";
    
    public static void main(String[] args) {
        System.out.println("=================================================");
        System.out.println("  Démarrage du Service Web d'Absentéisme");
        System.out.println("  PORT ALTERNATIF: 8081");
        System.out.println("=================================================");
        System.out.println();
        
        try {
            // Publier le service web
            Endpoint endpoint = Endpoint.publish(URL, new AbsenteismeServiceImpl());
            
            System.out.println("✓ Service web publié avec succès!");
            System.out.println("✓ URL du service: " + URL);
            System.out.println("✓ WSDL disponible à: " + URL + "?wsdl");
            System.out.println();
            System.out.println("Le service est maintenant en écoute sur le PORT 8081...");
            System.out.println("Appuyez sur Ctrl+C pour arrêter le service");
            System.out.println("=================================================");
            
            // Garder le service actif
            Thread.currentThread().join();
            
        } catch (Exception e) {
            System.err.println("✗ Erreur lors du démarrage du service:");
            e.printStackTrace();
        }
    }
}

