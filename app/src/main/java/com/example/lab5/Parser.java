package com.example.lab5;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import java.io.InputStream;
import java.util.ArrayList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

public class Parser {

    public static ArrayList<CurrencyRate> parseXml(InputStream stream) {
        ArrayList<CurrencyRate> list = new ArrayList<>();

        try {
            DocumentBuilderFactory f = DocumentBuilderFactory.newInstance();
            DocumentBuilder b = f.newDocumentBuilder();
            Document doc = b.parse(stream);

            NodeList cubes = doc.getElementsByTagName("Cube");
// Ciklas eina per kiekviena cubes elementa ir is jo paima valiutos duomenis
            for (int i = 0; i < cubes.getLength(); i++) {
                Element e = (Element) cubes.item(i);

                if (e.hasAttribute("currency")) {
                    String code = e.getAttribute("currency");
                    double rate = Double.parseDouble(e.getAttribute("rate"));
                    list.add(new CurrencyRate(code, rate));
                }
            }

        } catch (Exception ignored) {}

        return list;
    }
}
