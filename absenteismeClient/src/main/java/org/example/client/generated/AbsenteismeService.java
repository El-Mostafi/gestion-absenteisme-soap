package org.example.client.generated;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;
import javax.xml.ws.Action;

/**
 * Interface du service web générée pour le client
 * Conformément aux spécifications du TP3
 */
@WebService(name = "AbsenteismeService", targetNamespace = "http://service.example.org/")
@SOAPBinding(style = SOAPBinding.Style.RPC)
public interface AbsenteismeService {

    @WebMethod(operationName = "Add")
    @WebResult(partName = "return")
    @Action(input = "http://service.example.org/AbsenteismeService/AddRequest",
            output = "http://service.example.org/AbsenteismeService/AddResponse")
    public boolean add(
        @WebParam(name = "nom", partName = "nom") String nom,
        @WebParam(name = "prenom", partName = "prenom") String prenom,
        @WebParam(name = "cne", partName = "cne") String cne,
        @WebParam(name = "niveau", partName = "niveau") String niveau,
        @WebParam(name = "heuresAbsence", partName = "heuresAbsence") double heuresAbsence
    );

    @WebMethod(operationName = "Read")
    @WebResult(partName = "return")
    @Action(input = "http://service.example.org/AbsenteismeService/ReadRequest",
            output = "http://service.example.org/AbsenteismeService/ReadResponse")
    public double read(
        @WebParam(name = "numeroEtudiant", partName = "numeroEtudiant") String numeroEtudiant
    );

    @WebMethod(operationName = "Update")
    @WebResult(partName = "return")
    @Action(input = "http://service.example.org/AbsenteismeService/UpdateRequest",
            output = "http://service.example.org/AbsenteismeService/UpdateResponse")
    public boolean update(
        @WebParam(name = "cne", partName = "cne") String cne,
        @WebParam(name = "nom", partName = "nom") String nom,
        @WebParam(name = "prenom", partName = "prenom") String prenom,
        @WebParam(name = "niveau", partName = "niveau") String niveau,
        @WebParam(name = "heuresAbsence", partName = "heuresAbsence") double heuresAbsence
    );

    @WebMethod(operationName = "Delete")
    @WebResult(partName = "return")
    @Action(input = "http://service.example.org/AbsenteismeService/DeleteRequest",
            output = "http://service.example.org/AbsenteismeService/DeleteResponse")
    public boolean delete(
        @WebParam(name = "numeroEtudiant", partName = "numeroEtudiant") String numeroEtudiant
    );

    @WebMethod(operationName = "BlackListCreate")
    @WebResult(partName = "return")
    @Action(input = "http://service.example.org/AbsenteismeService/BlackListCreateRequest",
            output = "http://service.example.org/AbsenteismeService/BlackListCreateResponse")
    public Student[] blackListCreate(
        @WebParam(name = "seuilPourcentage", partName = "seuilPourcentage") double seuilPourcentage
    );
}

