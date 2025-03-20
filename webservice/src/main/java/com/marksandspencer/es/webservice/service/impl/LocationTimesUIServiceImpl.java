package com.marksandspencer.es.webservice.service.impl;

import com.marksandspencer.es.webservice.domain.location.times.ui.LocationTimesUI;
import com.marksandspencer.es.webservice.domain.response.MessageResponse;
import com.marksandspencer.es.webservice.exception.NoSapSiteCodeFoundException;
import com.marksandspencer.es.webservice.repository.LocationTimesUIRepository;
import com.marksandspencer.es.webservice.service.LocationTimesUIService;
import jakarta.inject.Singleton;

@Singleton
public class LocationTimesUIServiceImpl implements LocationTimesUIService {

    private final LocationTimesUIRepository locationTimesUIRepository;

    public LocationTimesUIServiceImpl(final LocationTimesUIRepository locationTimesUIRepository) {
        this.locationTimesUIRepository = locationTimesUIRepository;
    }


    @Override
    public LocationTimesUI getLocationTimesBysapSiteCode(final String sapSiteCode) {
        final LocationTimesUI locationTimes = null;
//        final LocationTimesUI locationTimes = locationTimesUIRepository.getLocationTimesBysapSiteCode(sapSiteCode);
        if (locationTimes == null) {
            throw new NoSapSiteCodeFoundException("sapsitecode with id " + sapSiteCode + " could not be found.");
        } else {
            if (locationTimes.getHourTypes().size() != 0) {
                for (int i = 0; i < locationTimes.getHourTypes().size(); i++) {
                    if (locationTimes.getHourTypes().get(i).getHourTypeId().equals("SVC_BANK")) {
                        locationTimes.setBank(true);
                    }

                    if (locationTimes.getHourTypes().get(i).getHourTypeId().equals("STORE_OPEN_HOURS")) {
                        locationTimes.setStore(true);
                    }

                }
            }
        }
        return locationTimes;
    }

    @Override
    public MessageResponse updateLocationData(final LocationTimesUI locationTimesUI) {
        final LocationTimesUI locationTimes = locationTimesUIRepository.save(locationTimesUI);
        return new MessageResponse("Location has successfully been updated");

    }


}
