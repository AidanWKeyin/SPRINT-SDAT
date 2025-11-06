package com.sprintweek.cli;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Arrays;
import java.util.List;

public class ApiClient {
    private final String baseUrl;
    private final ObjectMapper om = new ObjectMapper();
    public ApiClient(String baseUrl){ this.baseUrl = baseUrl; }

    public <T> List<T> getList(String path, Class<T[]> clazz){
        try {
            URL url = new URL(baseUrl + path);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            try(InputStream is = conn.getInputStream()){
                return Arrays.asList(om.readValue(is, clazz));
            }
        } catch(Exception e){ throw new RuntimeException(e); }
    }
}
