package com.example.backend.client;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.InputStreamReader;
import java.io.Reader;

public class GoogleMapsRestClient {

    private final String apiKey = "AIzaSyCKPwknt_6B7pPTM7rtu5VCO1Cm-S57o8Y";

//    public GoogleMapsRestClient(String apiKey) {
//        this.apiKey = apiKey;
//    }

    public String getPlaceDetails(String placeId) throws IOException {
        String baseUrl = "https://maps.googleapis.com/maps/api/place/details/json";
        String parameters = "placeid=" + placeId + "&key=" + apiKey;
        URL url = new URL(baseUrl + "?" + parameters);

        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.connect();

        int responseCode = connection.getResponseCode();
        if (responseCode != 200) {
            throw new IOException("Failed to get details for placeId: " + placeId);
        }

        Reader reader = new InputStreamReader(connection.getInputStream());
        char[] buffer = new char[4096];
        int read;
        StringBuilder result = new StringBuilder();
        while ((read = reader.read(buffer, 0, buffer.length)) > 0) {
            result.append(buffer, 0, read);
        }

        return result.toString();
    }
}