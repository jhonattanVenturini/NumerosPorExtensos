package br.com.senai.s042.stubclasses;

import jakarta.xml.ws.Service;
import javax.xml.namespace.QName;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;

public class ConversorNumerico {
     public static void main(String[] args) throws MalformedURLException {
        final String WSOL = "https://www.dataaccess.com/webservicesserver/NumberConversion.wso?WSDL";
        final String TARGET = "http://www.dataaccess.com/webservicesserver/";
        final String NAME = "NumberConversion";

        URL url = new URL(WSOL);
        QName qName = new QName(TARGET , NAME);
        Service service = Service.create(url , qName);

        NumberConversionSoapType conversorNumerico = service.getPort(NumberConversionSoapType.class);
        String numeroConvertido = conversorNumerico.numberToWords(BigInteger.valueOf(10));
        System.out.println(numeroConvertido);
     }

}
