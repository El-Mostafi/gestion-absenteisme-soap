package org.example.client.generated;

import java.net.MalformedURLException;
import java.net.URL;
import javax.xml.namespace.QName;
import javax.xml.ws.Service;
import javax.xml.ws.WebEndpoint;
import javax.xml.ws.WebServiceClient;
import javax.xml.ws.WebServiceException;

/**
 * Classe de service générée pour accéder au web service
 */
@WebServiceClient(name = "AbsenteismeService",
                  targetNamespace = "http://service.example.org/",
                  wsdlLocation = "http://localhost:8091/absenteisme?wsdl")
public class AbsenteismeServiceImplService extends Service {

    private final static URL ABSENTEISMESERVICEIMPLSERVICE_WSDL_LOCATION;
    private final static WebServiceException ABSENTEISMESERVICEIMPLSERVICE_EXCEPTION;
    private final static QName ABSENTEISMESERVICEIMPLSERVICE_QNAME =
        new QName("http://service.example.org/", "AbsenteismeService");

    static {
        URL url = null;
        WebServiceException e = null;
        try {
            url = new URL("http://localhost:8091/absenteisme?wsdl");
        } catch (MalformedURLException ex) {
            e = new WebServiceException(ex);
        }
        ABSENTEISMESERVICEIMPLSERVICE_WSDL_LOCATION = url;
        ABSENTEISMESERVICEIMPLSERVICE_EXCEPTION = e;
    }

    public AbsenteismeServiceImplService() {
        super(__getWsdlLocation(), ABSENTEISMESERVICEIMPLSERVICE_QNAME);
    }

    public AbsenteismeServiceImplService(URL wsdlLocation) {
        super(wsdlLocation, ABSENTEISMESERVICEIMPLSERVICE_QNAME);
    }

    public AbsenteismeServiceImplService(URL wsdlLocation, QName serviceName) {
        super(wsdlLocation, serviceName);
    }

    /**
     * Obtenir le port du service
     *
     * @return AbsenteismeService
     */
    @WebEndpoint(name = "AbsenteismeServicePort")
    public AbsenteismeService getAbsenteismeServicePort() {
        return super.getPort(new QName("http://service.example.org/", "AbsenteismeServicePort"),
                           AbsenteismeService.class);
    }

    private static URL __getWsdlLocation() {
        if (ABSENTEISMESERVICEIMPLSERVICE_EXCEPTION != null) {
            throw ABSENTEISMESERVICEIMPLSERVICE_EXCEPTION;
        }
        return ABSENTEISMESERVICEIMPLSERVICE_WSDL_LOCATION;
    }

}


