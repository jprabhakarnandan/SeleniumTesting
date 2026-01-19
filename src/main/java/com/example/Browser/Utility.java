package com.example.Browser;

import java.io.FileReader;
import java.util.Properties;

public class Utility {
    public static String properties(String data) {
        String propertiesData = null;
        try {
            Properties properties = new Properties();
            properties.load(new FileReader("/home/labuser/Desktop/SeleniumMvProject/src/main/resources/Configure.properties"));
            propertiesData = properties.getProperty(data);
        } catch (Exception e) {
            System.out.println(e);;
        }
        return propertiesData;
    }

    public static void main(String[] args) {
        System.out.println(properties("url"));
    }
}