package com.najeeb.dao.impl;



import com.datastax.oss.driver.api.core.cql.ResultSet;
import com.datastax.oss.driver.api.core.cql.Row;
import com.datastax.oss.driver.api.core.cql.Statement;
import com.datastax.oss.driver.api.querybuilder.QueryBuilder;
import com.datastax.oss.driver.api.querybuilder.select.Select;
import com.datastax.oss.driver.api.querybuilder.select.SelectFrom;
import com.datastax.oss.driver.api.querybuilder.select.Selector;
import com.datastax.oss.driver.api.querybuilder.term.Term;
import com.najeeb.dao.api.MetricsBySensorDao;
import com.najeeb.model.MetricsBySensor;
import org.apache.commons.collections4.CollectionUtils;
import org.joda.time.DateTime;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.cassandra.core.CassandraOperations;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.time.Instant;

import static com.datastax.oss.driver.api.querybuilder.QueryBuilder.literal;

@Repository
public class MetricsBySensorDaoImpl implements MetricsBySensorDao {
    private CassandraOperations cassandraOperations;

    @Autowired
    public MetricsBySensorDaoImpl(CassandraOperations cassandraOperations) {
        this.cassandraOperations = cassandraOperations;
    }

    @Override
    public void save(MetricsBySensor metricsBySensor) {
        cassandraOperations.insert(metricsBySensor);
    }

    @Override
    public List<MetricsBySensor> getByCriteria(List<String> sensorNames, Boolean allSensors,
                                               List<String> metricsRequested, String statistics,
                                               DateTime dateFrom, DateTime dateTo) {

        Select select;
        if (CollectionUtils.isNotEmpty(metricsRequested)) {
            select = QueryBuilder.selectFrom("metrics_by_sensor").columns(metricsRequested);
        } else {
            select = QueryBuilder.selectFrom("metrics_by_sensor").all();
        }

        if (CollectionUtils.isNotEmpty(sensorNames)) {
            List<Term> sensorNameTerms = sensorNames.stream().map(QueryBuilder::literal).collect(Collectors.toList());
            select.whereColumn("sensor_name").in(sensorNameTerms);
        }

        if (dateFrom != null && dateTo != null) {
            select.whereColumn("metrics_received_at").isGreaterThanOrEqualTo(literal(dateFrom))
                    .whereColumn("metrics_received_at").isLessThanOrEqualTo(literal(dateTo));
        }

        return cassandraOperations.select(select.asCql(), MetricsBySensor.class);
    }

    @Override
    public Map<String, Integer> getAvgByCriteria(
            List<String> sensorNames, Boolean allSensors, List<String> metricsRequested,
            String Statistics, DateTime dateFrom, DateTime dateTo) {
        SelectFrom selectFrom = QueryBuilder.selectFrom("metrics_by_sensor");
        Select select = null;

        if (metricsRequested.contains("temperature")) {
            select = selectFrom.function("avg", Selector.column("temperature")).as("temp");
        }
        if (metricsRequested.contains("humidity")) {
            select = select.function("avg", Selector.column("humidity")).as("humidity");
        }
        if (metricsRequested.contains("windspeed")) {
            select = select.function("avg", Selector.column("windspeed")).as("windspeed");
        }
        if (CollectionUtils.isNotEmpty(sensorNames)) {
            List<Term> sensorNameTerms = sensorNames.stream().map(QueryBuilder::literal).collect(Collectors.toList());
            select = select.whereColumn("sensor_name").in(sensorNameTerms);
        }

        if (dateFrom != null && dateTo != null) {
            Instant from = Instant.ofEpochMilli(dateFrom.getMillis());
            Instant to = Instant.ofEpochMilli(dateTo.getMillis());
            select = select.whereColumn("metrics_received_at")
                    .isGreaterThanOrEqualTo(literal(from))
                    .whereColumn("metrics_received_at").isLessThanOrEqualTo(literal(to));
        }

        Statement statement = select.allowFiltering().build();
        ResultSet resultSet = cassandraOperations.getCqlOperations().queryForResultSet(statement);
        Row row = resultSet.one();
        Map<String, Integer> result = new HashMap<>();
        if (row.getColumnDefinitions().contains("temp")) {
            result.put("temperature", row.getInt("temp"));
        }
        if (row.getColumnDefinitions().contains("humidity")) {
            result.put("humidity", row.getInt("humidity"));
        }
        if (row.getColumnDefinitions().contains("windspeed")) {
            result.put("windspeed", row.getInt("windspeed"));
        }

        return result;
    }
}
