package org.example.config;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import org.example.util.Json;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ConfigurationManager {
    private static ConfigurationManager configurationManager;
    private static Configuration currentConfiguration;

    private ConfigurationManager() {
    }
    public static ConfigurationManager getInstance() {
        if(configurationManager==null)
            configurationManager= new ConfigurationManager();
        return configurationManager;
    }

    // used to load a config file by path provider
    public void loadConfigurationFiles(String filePath) {

        FileReader fileReader = null;
        try {
            fileReader = new FileReader(filePath);
        } catch (FileNotFoundException e) {
            throw new HttpConfigurationException(e);
        }
        StringBuffer sb= new StringBuffer();
        int i;
        try{
            while ((i = fileReader.read()) != -1) {
                sb.append((char) i);
            }
        }catch (Exception e){
            throw new HttpConfigurationException(e);
        }
        JsonNode config = null;
        try {
            config = Json.parse(sb.toString());
        } catch (JsonProcessingException e) {
            throw new HttpConfigurationException("Error parsing the configuration file",e);
        }
        try {
            currentConfiguration = Json.fromJson(config, Configuration.class);
        } catch (JsonProcessingException e) {
            throw new HttpConfigurationException("Error parsing the configuration file,internal",e);
        }
    }

    //returns current loaded configurations
    public Configuration getCurrentConfiguration(){
        if(currentConfiguration==null){
            throw new HttpConfigurationException("No current Config set");
        }
        return currentConfiguration;

    }
}
