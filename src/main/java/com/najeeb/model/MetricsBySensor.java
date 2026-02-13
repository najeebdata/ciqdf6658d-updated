package com.najeeb.model;

import org.springframework.data.annotation.Transient;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKey;
import org.springframework.data.cassandra.core.mapping.Table;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Table("metrics_by_sensor")
public class MetricsBySensor {
    @PrimaryKey
    private UUID id;

    @Column("name")
    private String name;

    @Column("location")
    private String location;

    @Column("metrics_received_at")
    private Date metricsReceivedAt;

    @Column("metrics_received")
    private List<String> metricsReceived;

    @Column
    private Integer temperature;

    @Column
    private Integer humidity;

    @Column("wind_speed")
    private Integer windSpeed;

    @Transient
    private Integer tempAvg;

    @Transient
    private Integer tempMin;

    @Transient
    private Integer tempMax;

    @Transient
    private Integer tempSum;

    @Transient
    private Integer humidityAvg;

    @Transient
    private Integer humidityMin;

    @Transient
    private Integer humidityMax;

    @Transient
    private Integer humiditySum;

    @Transient
    private Integer windSpeedAvg;

    @Transient
    private Integer windSpeedMin;

    @Transient
    private Integer windSpeedMax;

    @Transient
    private Integer windSpeedSum;

    public MetricsBySensor(UUID id, String name, String location, Date metricsReceivedAt,
                           List<String> metricsReceived, Integer temperature, Integer humidity, Integer windSpeed) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.metricsReceivedAt = metricsReceivedAt;
        this.metricsReceived = metricsReceived;
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public Date getMetricsReceivedAt() {
        return metricsReceivedAt;
    }

    public void setMetricsReceivedAt(Date metricsReceivedAt) {
        this.metricsReceivedAt = metricsReceivedAt;
    }

    public List<String> getMetricsReceived() {
        return metricsReceived;
    }

    public void setMetricsReceived(List<String> metricsReceived) {
        this.metricsReceived = metricsReceived;
    }

    public Integer getTemperature() {
        return temperature;
    }

    public void setTemperature(Integer temperature) {
        this.temperature = temperature;
    }

    public Integer getHumidity() {
        return humidity;
    }

    public void setHumidity(Integer humidity) {
        this.humidity = humidity;
    }

    public Integer getWindSpeed() {
        return windSpeed;
    }

    public void setWindSpeed(Integer windSpeed) {
        this.windSpeed = windSpeed;
    }

    public Integer getTempAvg() {
        return tempAvg;
    }

    public void setTempAvg(Integer tempAvg) {
        this.tempAvg = tempAvg;
    }

    public Integer getTempMin() {
        return tempMin;
    }

    public void setTempMin(Integer tempMin) {
        this.tempMin = tempMin;
    }

    public Integer getTempMax() {
        return tempMax;
    }

    public void setTempMax(Integer tempMax) {
        this.tempMax = tempMax;
    }

    public Integer getTempSum() {
        return tempSum;
    }

    public void setTempSum(Integer tempSum) {
        this.tempSum = tempSum;
    }

    public Integer getHumidityAvg() {
        return humidityAvg;
    }

    public void setHumidityAvg(Integer humidityAvg) {
        this.humidityAvg = humidityAvg;
    }

    public Integer getHumidityMin() {
        return humidityMin;
    }

    public void setHumidityMin(Integer humidityMin) {
        this.humidityMin = humidityMin;
    }

    public Integer getHumidityMax() {
        return humidityMax;
    }

    public void setHumidityMax(Integer humidityMax) {
        this.humidityMax = humidityMax;
    }

    public Integer getHumiditySum() {
        return humiditySum;
    }

    public void setHumiditySum(Integer humiditySum) {
        this.humiditySum = humiditySum;
    }

    public Integer getWindSpeedAvg() {
        return windSpeedAvg;
    }

    public void setWindSpeedAvg(Integer windSpeedAvg) {
        this.windSpeedAvg = windSpeedAvg;
    }

    public Integer getWindSpeedMin() {
        return windSpeedMin;
    }

    public void setWindSpeedMin(Integer windSpeedMin) {
        this.windSpeedMin = windSpeedMin;
    }

    public Integer getWindSpeedMax() {
        return windSpeedMax;
    }

    public void setWindSpeedMax(Integer windSpeedMax) {
        this.windSpeedMax = windSpeedMax;
    }

    public Integer getWindSpeedSum() {
        return windSpeedSum;
    }

    public void setWindSpeedSum(Integer windSpeedSum) {
        this.windSpeedSum = windSpeedSum;
    }
}
