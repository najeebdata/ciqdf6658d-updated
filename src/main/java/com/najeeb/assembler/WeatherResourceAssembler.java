package com.najeeb.assembler;

import com.najeeb.WeatherResource;
import com.najeeb.web.api.WeatherController;
import org.springframework.hateoas.server.mvc.RepresentationModelAssemblerSupport;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class WeatherResourceAssembler
        extends RepresentationModelAssemblerSupport<Map<String, Integer>, WeatherResource> {
    public WeatherResourceAssembler() {
        super(WeatherController.class, WeatherResource.class);
    }

    @Override
    public WeatherResource toModel(Map<String, Integer> results) {
        return new WeatherResource(results.get("temperature"), results.get("humidity"),
                results.get("windspeed"), null);
    }
}
