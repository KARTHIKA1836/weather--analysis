package com.kce.f230.weather.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.kce.f230.weather.entity.Weather;

public interface WeatherRepository extends MongoRepository<Weather, String> {

    List<Weather> findByCondition(String condition);

    List<Weather> findByTemperatureGreaterThan(Double temperature);

    List<Weather> findByTemperatureBetween(Double min, Double max);

    List<Weather> findByHumidityGreaterThan(Double humidity);

    List<Weather> findByRain(Integer rain);

    List<Weather> findBySnow(Integer snow);

    List<Weather> findByWindSpeedGreaterThan(Double windSpeed);

    List<Weather> findByPressureBetween(Double min, Double max);

    List<Weather> findByVisibilityGreaterThan(Double visibility);

    List<Weather> findByThunder(Integer thunder);

    List<Weather> findByTornado(Integer tornado);

}