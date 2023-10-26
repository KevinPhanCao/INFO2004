package com.example.backend.service.impl;

import com.example.backend.config.GoogleMapsConfig;
import com.example.backend.service.GoogleMapService;
import com.google.maps.GeoApiContext;
import com.google.maps.PlaceDetailsRequest;
import com.google.maps.PlacesApi;
import com.google.maps.errors.ApiException;
import com.google.maps.model.PlaceDetails;
import com.google.maps.model.PlacesSearchResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class GoogleMapServiceImpl implements GoogleMapService {

    private final GeoApiContext context;

    @Autowired
    public GoogleMapServiceImpl(GoogleMapsConfig config) {
        this.context = new GeoApiContext.Builder().apiKey(config.getApiKey()).build();
    }

    @Override
    public PlaceDetails getPlaceDetails(String placeId) {
        try {
            PlaceDetailsRequest request = PlacesApi.placeDetails(context, placeId);
            return request.await();
        } catch (ApiException | InterruptedException | IOException e) {
            // 根据你的应用需求，你可以做适当的异常处理，如日志记录、返回默认值等
            throw new RuntimeException("Error fetching place details.", e);
        }
    }
//    @Override
//    public String getPlaceIdByAddress(String address) {
//        PlacesSearchRequest request = new PlacesSearchRequest(context);
//        request.query(address);
//        try {
//            PlacesSearchResponse response = request.await();
//            if (response.results != null && response.results.length > 0) {
//                return response.results[0].placeId;
//            }
//            return null;
//        } catch (ApiException | InterruptedException | IOException e) {
//            throw new RuntimeException("Failed to fetch placeId for address", e);
//        }
//    }

}
