package org.example.service;

import org.example.model.Student;
import javax.jws.WebService;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

/**
 * Implémentation du service web de gestion d'absentéisme
 * Conformément aux spécifications du TP3
 */
@WebService(
    endpointInterface = "org.example.service.AbsenteismeService",
    serviceName = "AbsenteismeService",
    portName = "AbsenteismeServicePort"
)
public class AbsenteismeServiceImpl implements AbsenteismeService {

    // Base de données en mémoire (Map thread-safe avec CNE comme clé)
    private final Map<String, Student> studentsDB = new ConcurrentHashMap<>();

    // Constructeur avec quelques données de test
    public AbsenteismeServiceImpl() {
        initializeTestData();
    }

    private void initializeTestData() {
        // Données de test conformes au TP
        Student s1 = new Student("CNE001", "Alami", "Ahmed", "L3", 15.0);
        Student s2 = new Student("CNE002", "Bennani", "Fatima", "M1", 55.0);
        Student s3 = new Student("CNE003", "Idrissi", "Mohammed", "L2", 8.0);
        Student s4 = new Student("CNE004", "Tazi", "Sara", "M2", 60.0);

        studentsDB.put(s1.getCne(), s1);
        studentsDB.put(s2.getCne(), s2);
        studentsDB.put(s3.getCne(), s3);
        studentsDB.put(s4.getCne(), s4);

        System.out.println("=== Base de données initialisée ===");
        System.out.println("Nombre d'étudiants: " + studentsDB.size());
        System.out.println("Total heures de cours: 100h");
        System.out.println("================================");
    }

    /**
     * Add - Ajouter un étudiant avec toutes ses informations
     */
    @Override
    public boolean Add(String nom, String prenom, String cne, String niveau, double heuresAbsence) {
        try {
            if (cne == null || cne.trim().isEmpty()) {
                System.out.println("Erreur: CNE invalide");
                return false;
            }

            if (studentsDB.containsKey(cne)) {
                System.out.println("Erreur: Un étudiant avec le CNE " + cne + " existe déjà");
                return false;
            }

            Student student = new Student(cne, nom, prenom, niveau, heuresAbsence);
            studentsDB.put(cne, student);

            System.out.println("✓ Étudiant ajouté: " + student);
            return true;
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout: " + e.getMessage());
            return false;
        }
    }

    /**
     * Read - Retourner le taux d'absence d'un étudiant donné
     */
    @Override
    public double Read(String numeroEtudiant) {
        try {
            Student student = studentsDB.get(numeroEtudiant);
            if (student == null) {
                System.out.println("Erreur: Étudiant non trouvé avec CNE " + numeroEtudiant);
                return -1.0; // -1 pour indiquer que l'étudiant n'existe pas
            }

            double taux = student.getTauxAbsence();
            System.out.println("✓ Taux d'absence pour " + student.getNom() + " " + student.getPrenom() +
                             ": " + String.format("%.2f", taux) + "%");
            return taux;
        } catch (Exception e) {
            System.out.println("Erreur lors de la lecture: " + e.getMessage());
            return -1.0;
        }
    }

    /**
     * Update - Mettre à jour les informations d'un étudiant
     */
    @Override
    public boolean Update(String cne, String nom, String prenom, String niveau, double heuresAbsence) {
        try {
            Student student = studentsDB.get(cne);
            if (student == null) {
                System.out.println("Erreur: Étudiant non trouvé avec CNE " + cne);
                return false;
            }

            // Mettre à jour les champs s'ils ne sont pas null ou -1
            if (nom != null && !nom.trim().isEmpty()) {
                student.setNom(nom);
            }
            if (prenom != null && !prenom.trim().isEmpty()) {
                student.setPrenom(prenom);
            }
            if (niveau != null && !niveau.trim().isEmpty()) {
                student.setNiveau(niveau);
            }
            if (heuresAbsence >= 0) {
                student.setHeuresAbsence(heuresAbsence);
            }

            System.out.println("✓ Étudiant mis à jour: " + student);
            return true;
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour: " + e.getMessage());
            return false;
        }
    }

    /**
     * Delete - Supprimer un étudiant de la liste des étudiants non-assidus
     */
    @Override
    public boolean Delete(String numeroEtudiant) {
        try {
            Student removed = studentsDB.remove(numeroEtudiant);
            if (removed != null) {
                System.out.println("✓ Étudiant supprimé: " + removed);
                return true;
            } else {
                System.out.println("Erreur: Aucun étudiant trouvé avec CNE " + numeroEtudiant);
                return false;
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la suppression: " + e.getMessage());
            return false;
        }
    }

    /**
     * BlackListCreate - Dresser une liste noire des étudiants avec taux >= seuil
     * Liste triée par nombre d'heures d'absentéisme (décroissant)
     * En cas d'égalité, tri alphabétique par nom
     */
    @Override
    public Student[] BlackListCreate(double seuilPourcentage) {
        try {
            // Filtrer les étudiants avec taux >= seuil
            List<Student> blackList = studentsDB.values().stream()
                .filter(s -> s.getTauxAbsence() >= seuilPourcentage)
                .sorted() // Utilise la méthode compareTo de Student
                .collect(Collectors.toList());

            System.out.println("=== Liste Noire (seuil: " + seuilPourcentage + "%) ===");
            System.out.println("Nombre d'étudiants: " + blackList.size());
            for (Student s : blackList) {
                System.out.println("  - " + s.getNom() + " " + s.getPrenom() +
                                 " (CNE: " + s.getCne() + ")" +
                                 " - " + s.getHeuresAbsence() + "h" +
                                 " (" + String.format("%.2f", s.getTauxAbsence()) + "%)");
            }
            System.out.println("=========================================");

            return blackList.toArray(new Student[0]);
        } catch (Exception e) {
            System.out.println("Erreur lors de la création de la liste noire: " + e.getMessage());
            return new Student[0];
        }
    }
}

