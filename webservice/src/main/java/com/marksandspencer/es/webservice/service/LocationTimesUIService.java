package com.marksandspencer.es.webservice.service;

import com.marksandspencer.es.webservice.domain.location.times.ui.LocationTimesUI;
import com.marksandspencer.es.webservice.domain.response.MessageResponse;

public interface LocationTimesUIService {

    LocationTimesUI getLocationTimesBysapSiteCode(final String sapSiteCode);

    MessageResponse updateLocationData(final LocationTimesUI locationTimesUI);

}
