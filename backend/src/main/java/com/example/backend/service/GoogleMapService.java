package com.example.backend.service;

import com.google.maps.model.PlaceDetails;

public interface GoogleMapService {
    PlaceDetails getPlaceDetails(String placeId);
    //String getPlaceIdByAddress(String address);
}
