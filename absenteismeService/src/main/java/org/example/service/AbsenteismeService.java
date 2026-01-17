package org.example.service;

import org.example.model.Student;
import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.jws.soap.SOAPBinding.Style;

/**
 * Interface du service web de gestion d'absentéisme
 * Conformément aux spécifications du TP3
 */
@WebService(name = "AbsenteismeService")
@SOAPBinding(style = Style.RPC)
public interface AbsenteismeService {

    /**
     * Add - Ajouter un étudiant avec toutes ses informations
     * Récupère: nom, prénom, cne, niveau, nombre d'heures d'absentéisme
     * @param nom Nom de l'étudiant
     * @param prenom Prénom de l'étudiant
     * @param cne Code National de l'Étudiant
     * @param niveau Niveau de l'étudiant (ex: L1, L2, M1...)
     * @param heuresAbsence Nombre d'heures d'absentéisme
     * @return true si l'ajout est réussi, false sinon
     */
    @WebMethod(operationName = "Add")
    boolean Add(
        @WebParam(name = "nom") String nom,
        @WebParam(name = "prenom") String prenom,
        @WebParam(name = "cne") String cne,
        @WebParam(name = "niveau") String niveau,
        @WebParam(name = "heuresAbsence") double heuresAbsence
    );

    /**
     * Read - Retourner le taux d'absence d'un étudiant donné
     * @param numeroEtudiant Le numéro (CNE) de l'étudiant
     * @return Le taux d'absence en pourcentage
     */
    @WebMethod(operationName = "Read")
    double Read(@WebParam(name = "numeroEtudiant") String numeroEtudiant);

    /**
     * Update - Mettre à jour les informations d'un étudiant
     * @param cne Code National de l'Étudiant
     * @param nom Nouveau nom (optionnel, null pour garder l'ancien)
     * @param prenom Nouveau prénom (optionnel, null pour garder l'ancien)
     * @param niveau Nouveau niveau (optionnel, null pour garder l'ancien)
     * @param heuresAbsence Nouvelles heures d'absence (-1 pour ne pas modifier)
     * @return true si la mise à jour est réussie, false sinon
     */
    @WebMethod(operationName = "Update")
    boolean Update(
        @WebParam(name = "cne") String cne,
        @WebParam(name = "nom") String nom,
        @WebParam(name = "prenom") String prenom,
        @WebParam(name = "niveau") String niveau,
        @WebParam(name = "heuresAbsence") double heuresAbsence
    );

    /**
     * Delete - Supprimer un étudiant de la liste des étudiants non-assidus
     * @param numeroEtudiant Le numéro (CNE) de l'étudiant à supprimer
     * @return true si la suppression est réussie, false sinon
     */
    @WebMethod(operationName = "Delete")
    boolean Delete(@WebParam(name = "numeroEtudiant") String numeroEtudiant);

    /**
     * BlackListCreate - Dresser une liste noire des étudiants avec taux >= seuil
     * Liste triée par nombre d'heures d'absentéisme (décroissant)
     * En cas d'égalité, tri alphabétique par nom
     * @param seuilPourcentage Seuil en pourcentage (ex: 50.0 pour 50%)
     * @return Tableau des étudiants de la liste noire, trié
     */
    @WebMethod(operationName = "BlackListCreate")
    Student[] BlackListCreate(@WebParam(name = "seuilPourcentage") double seuilPourcentage);
}

