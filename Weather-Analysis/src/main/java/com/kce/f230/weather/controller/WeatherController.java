package com.kce.f230.weather.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.kce.f230.weather.entity.Weather;
import com.kce.f230.weather.service.WeatherService;

@RestController
@RequestMapping("/weather")
public class WeatherController {

    private final WeatherService service;

    public WeatherController(WeatherService service) {
        this.service = service;
    }

    // ================= BASIC =================

    @GetMapping
    public List<Weather> getAll(@RequestParam(required = false) String sort) {
        return service.getAll(sort);
    }

    // ================= FILTERS =================

    @GetMapping("/condition/{condition}")
    public List<Weather> byCondition(@PathVariable String condition) {
        return service.findByCondition(condition);
    }

    @GetMapping("/hot/{temp}")
    public List<Weather> hot(@PathVariable Double temp) {
        return service.hotAbove(temp);
    }

    @GetMapping("/temp-range")
    public List<Weather> range(@RequestParam Double min,
                               @RequestParam Double max) {
        return service.tempRange(min, max);
    }

    @GetMapping("/humidity/{value}")
    public List<Weather> humidity(@PathVariable Double value) {
        return service.highHumidity(value);
    }

    @GetMapping("/rainy")
    public List<Weather> rainy() {
        return service.rainyDays();
    }

    @GetMapping("/snowy")
    public List<Weather> snowy() {
        return service.snowyDays();
    }

    @GetMapping("/windy/{speed}")
    public List<Weather> windy(@PathVariable Double speed) {
        return service.windyDays(speed);
    }

    @GetMapping("/pressure-range")
    public List<Weather> pressure(@RequestParam Double min,
                                  @RequestParam Double max) {
        return service.pressureRange(min, max);
    }

    @GetMapping("/visibility/{value}")
    public List<Weather> visibility(@PathVariable Double value) {
        return service.highVisibility(value);
    }

    @GetMapping("/thunder")
    public List<Weather> thunder() {
        return service.thunderDays();
    }

    @GetMapping("/tornado")
    public List<Weather> tornado() {
        return service.tornadoDays();
    }
}