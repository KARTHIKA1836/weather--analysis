package com.kce.f230.weather.service.imple;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.kce.f230.weather.entity.Weather;
import com.kce.f230.weather.util.BadRequestException;
import com.kce.f230.weather.util.ResourceNotFoundException;
import com.kce.f230.weather.repository.WeatherRepository;
import com.kce.f230.weather.service.WeatherService;

@Service
public class WeatherServiceImpl implements WeatherService {

    private final WeatherRepository repo;

    public WeatherServiceImpl(WeatherRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Weather> getAll(String sort) {

        if (sort != null && sort.isBlank()) {
            throw new BadRequestException("Sort field cannot be empty");
        }

        List<Weather> data = sort == null ? repo.findAll() : repo.findAll(Sort.by(sort));

        if (data.isEmpty()) {
            throw new ResourceNotFoundException("No weather data found");
        }

        return data;
    }

    @Override
    public List<Weather> findByCondition(String condition) {

        if (condition == null || condition.isBlank()) {
            throw new BadRequestException("Condition must be provided");
        }

        List<Weather> list = repo.findByCondition(condition);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No data for condition: " + condition);
        }

        return list;
    }

    @Override
    public List<Weather> hotAbove(Double temp) {

        if (temp == null) {
            throw new BadRequestException("Temperature value required");
        }

        List<Weather> list = repo.findByTemperatureGreaterThan(temp);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No hot days above " + temp);
        }

        return list;
    }

    @Override
    public List<Weather> tempRange(Double min, Double max) {

        if (min == null || max == null || min > max) {
            throw new BadRequestException("Invalid temperature range");
        }

        List<Weather> list = repo.findByTemperatureBetween(min, max);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No data in range");
        }

        return list;
    }

    @Override
    public List<Weather> highHumidity(Double humidity) {

        if (humidity == null) {
            throw new BadRequestException("Humidity value required");
        }

        List<Weather> list = repo.findByHumidityGreaterThan(humidity);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No high humidity days found");
        }

        return list;
    }

    @Override
    public List<Weather> rainyDays() {

        List<Weather> list = repo.findByRain(1);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No rainy days found");
        }

        return list;
    }

    @Override
    public List<Weather> snowyDays() {

        List<Weather> list = repo.findBySnow(1);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No snowy days found");
        }

        return list;
    }

    @Override
    public List<Weather> windyDays(Double speed) {

        if (speed == null) {
            throw new BadRequestException("Wind speed required");
        }

        List<Weather> list = repo.findByWindSpeedGreaterThan(speed);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No windy days found");
        }

        return list;
    }

    @Override
    public List<Weather> pressureRange(Double min, Double max) {

        if (min == null || max == null || min > max) {
            throw new BadRequestException("Invalid pressure range");
        }

        List<Weather> list = repo.findByPressureBetween(min, max);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No pressure data found");
        }

        return list;
    }

    @Override
    public List<Weather> highVisibility(Double visibility) {

        if (visibility == null) {
            throw new BadRequestException("Visibility value required");
        }

        List<Weather> list = repo.findByVisibilityGreaterThan(visibility);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No visibility data found");
        }

        return list;
    }

    @Override
    public List<Weather> thunderDays() {

        List<Weather> list = repo.findByThunder(1);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No thunder days found");
        }

        return list;
    }

    @Override
    public List<Weather> tornadoDays() {

        List<Weather> list = repo.findByTornado(1);

        if (list.isEmpty()) {
            throw new ResourceNotFoundException("No tornado days found");
        }

        return list;
    }
}