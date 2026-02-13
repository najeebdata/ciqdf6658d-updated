package com.najeeb.web.impl;

import com.najeeb.ResourceResponse;
import com.najeeb.WeatherResource;
import com.najeeb.assembler.WeatherResourceAssembler;
import com.najeeb.model.MetricsBySensor;
import com.najeeb.request.WeatherData;
import com.najeeb.service.api.WeatherDataService;
import com.najeeb.web.api.WeatherController;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.EntityLinks;
import org.springframework.hateoas.server.ExposesResourceFor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@ExposesResourceFor(MetricsBySensor.class)
@RequestMapping("/weatherdata")
public class WeatherControllerImpl implements WeatherController {
    private WeatherDataService weatherDataService;
    private WeatherResourceAssembler assembler;
    private EntityLinks entityLinks;

    @Autowired
    public WeatherControllerImpl(WeatherDataService weatherDataService, WeatherResourceAssembler assembler, EntityLinks entityLinks) {
        this.weatherDataService = weatherDataService;
        this.assembler = assembler;
        this.entityLinks = entityLinks;
    }

    @Override
    @RequestMapping(method = RequestMethod.POST, consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    //User class not implemented
    public RepresentationModel<ResourceResponse> receiveWeatherData(
            @RequestBody WeatherData input, @AuthenticationPrincipal User loggedInUser) {
        MetricsBySensor metricsBySensor = weatherDataService.save(input);
        ResourceResponse response = new ResourceResponse(metricsBySensor.getId());
        response.add(entityLinks.linkForItemResource(MetricsBySensor.class, metricsBySensor.getId()).withSelfRel());
        return response;
    }

    @Override
    @RequestMapping(method = RequestMethod.GET, produces = MediaType.APPLICATION_JSON_VALUE)
    public RepresentationModel<WeatherResource> getWeatherData(
            @RequestParam(value = "sensor_names", required = false) List<String> sensorNames,
            @RequestParam(value = "all_sensors", required = false, defaultValue = "false") Boolean allSensors,
            @RequestParam(value = "metrics", required = true) List<String> metricsRequested,
            @RequestParam(value = "statistics", required = false, defaultValue = "average") String statistics,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @RequestParam(value = "date_from", required = false) DateTime dateFrom,
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            @RequestParam(value = "date_to", required = false) DateTime dateTo) {

        Map<String, Integer> metricsResult = weatherDataService.getAvgByCriteria(sensorNames, allSensors,
                metricsRequested, statistics, dateFrom, dateTo);
        return assembler.toModel(metricsResult);
    }
}



















