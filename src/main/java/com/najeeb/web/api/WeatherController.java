package com.najeeb.web.api;

import com.najeeb.ResourceResponse;
import com.najeeb.WeatherResource;
import com.najeeb.request.WeatherData;
import org.joda.time.DateTime;
import org.springframework.hateoas.RepresentationModel;

import java.util.List;

public interface WeatherController {
    /**
     * Receives weather data from a sensor
     *
     * @param input
     * @param loggedInUser
     */
    RepresentationModel<ResourceResponse> receiveWeatherData(WeatherData input, User loggedInUser); //User class not implemented

    /**
     *
     * @param sensorNames
     * @param allSensors
     * @param metricsRequested
     * @param statistics
     * @param dateFrom
     * @param dateTo
     * @return
     */
    RepresentationModel<WeatherResource> getWeatherData(
            List<String> sensorNames, Boolean allSensors, List<String> metricsRequested,
            String statistics, DateTime dateFrom, DateTime dateTo);




}
