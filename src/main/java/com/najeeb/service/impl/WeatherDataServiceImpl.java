package com.najeeb.service.impl;

import com.najeeb.dao.api.MetricsBySensorDao;
import com.najeeb.model.MetricsBySensor;
import com.najeeb.request.WeatherData;
import com.najeeb.service.api.WeatherDataService;
import io.micrometer.common.util.StringUtils;
import org.apache.commons.collections4.CollectionUtils;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class WeatherDataServiceImpl implements WeatherDataService {
    private MetricsBySensorDao metricsBySensorDao;

    @Autowired
    public WeatherDataServiceImpl(MetricsBySensorDao metricsBySensorDao) {
        this.metricsBySensorDao = metricsBySensorDao;
    }

    @Override
    // permission evaluation can be added here for security use @PreAuthorize
    public MetricsBySensor save(WeatherData weatherData) {
            List<String> metricsReceived = new ArrayList<>();
            if (weatherData.getTemperature() != null) {
                metricsReceived.add("temperature");
            }

            if (weatherData.getHumidity() != null) {
                metricsReceived.add("humidity");
            }

            if (weatherData.getWindspeed() != null) {
                metricsReceived.add("windspeed");
            }

            MetricsBySensor metricsBySensor = new MetricsBySensor(UUID.randomUUID(), weatherData.getSensorName(),
                weatherData.getSensorLocation(), DateTime.now().toDate(), metricsReceived,
                    weatherData.getTemperature(), weatherData.getHumidity(), weatherData.getWindspeed());
            metricsBySensorDao.save(metricsBySensor);
            return metricsBySensor;
    }

    @Override
    // permission evaluation can be added here for security
    public Map<String, Double> getByCriteria(
            List<String> sensorNames, Boolean allSensors, List<String> metricsRequested,
            String statistics, DateTime dateFrom, DateTime dateTo) {
        List<MetricsBySensor> metrics = metricsBySensorDao.getByCriteria(
                sensorNames, allSensors, metricsRequested, statistics, dateFrom, dateTo);

        if (CollectionUtils.isNotEmpty(metricsRequested)) {
            return getAvgOfMetricsRequested(metrics, metricsRequested);
        }

        if (StringUtils.isNotEmpty(statistics)) {
            return getByStatistic(metrics, statistics);
        }

        return new HashMap<>(); // empty result
    }

    @Override
    public Map<String, Integer> getAvgByCriteria(
            List<String> sensorNames, Boolean allSensors,
            List<String> metricsRequested, String statistics,
            DateTime dateFrom, DateTime dateTo) {
        return metricsBySensorDao.getAvgByCriteria(sensorNames, allSensors,
                metricsRequested, statistics, dateFrom, dateTo);
    }

    private Map<String, Double> getAvgOfMetricsRequested(
            List<MetricsBySensor> metrics, List<String> metricsRequested) {
        Map<String, Double> result = new HashMap<>();
        if (metricsRequested.contains("temperature")) {
            result.put("temperature", metrics.stream().map(MetricsBySensor::getTemperature)
                    .filter(Objects::nonNull).mapToInt(Integer::intValue)
                    .average().getAsDouble());
        }
        if (metricsRequested.contains("humidity")) {
            result.put("humidity", metrics.stream().map(MetricsBySensor::getHumidity)
                    .filter(Objects::nonNull).mapToInt(Integer::intValue)
                    .average().getAsDouble());
        }
        if (metricsRequested.contains("windspeed")) {
            result.put("windspeed", metrics.stream().map(MetricsBySensor::getWindSpeed)
                    .filter(Objects::nonNull).mapToInt(Integer::intValue)
                    .average().getAsDouble());
        }
        return result;
    }

    private Map<String, Double> getByStatistic(List<MetricsBySensor> metrics, String statistics) {
        Map<String, Double> result = new HashMap<>();
        switch (statistics.toLowerCase()) {
            case "min":
                result.put("temperature", (double) metrics.stream().map(MetricsBySensor::getTemperature)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .min().getAsInt());
                result.put("humidity", (double) metrics.stream().map(MetricsBySensor::getHumidity)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .min().getAsInt());
                result.put("windspeed", (double) metrics.stream().map(MetricsBySensor::getWindSpeed)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .min().getAsInt());

            case "max":
                result.put("temperature", (double) metrics.stream().map(MetricsBySensor::getTemperature)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .max().getAsInt());
                result.put("humidity", (double) metrics.stream().map(MetricsBySensor::getHumidity)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .max().getAsInt());
                result.put("windspeed", (double) metrics.stream().map(MetricsBySensor::getWindSpeed)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .max().getAsInt());

            case "sum":
                result.put("temperature", (double) metrics.stream().map(MetricsBySensor::getTemperature)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .sum());
                result.put("humidity", (double) metrics.stream().map(MetricsBySensor::getHumidity)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .sum());
                result.put("windspeed", (double) metrics.stream().map(MetricsBySensor::getWindSpeed)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .sum());

            case "average":
                result.put("temperature", metrics.stream().map(MetricsBySensor::getTemperature)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .average().getAsDouble());
                result.put("humidity", metrics.stream().map(MetricsBySensor::getHumidity)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .average().getAsDouble());
                result.put("windspeed", metrics.stream().map(MetricsBySensor::getWindSpeed)
                        .filter(Objects::nonNull).mapToInt(Integer::intValue)
                        .average().getAsDouble());

            default:
                throw new RuntimeException("unsupported statistic: " + statistics);
        }
    }
}
