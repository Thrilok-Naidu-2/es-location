package com.marksandspencer.es.webservice.service;


import com.marksandspencer.es.webservice.domain.location.times.LocationTimes;

public interface LocationTimesService {

    LocationTimes getLocationTimesById(final String locationId);

}
