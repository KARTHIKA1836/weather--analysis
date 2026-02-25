package com.kce.f230.weather.service;

import java.util.List;
import com.kce.f230.weather.entity.Weather;

public interface WeatherService {

    List<Weather> getAll(String sort);

    List<Weather> findByCondition(String condition);

    List<Weather> hotAbove(Double temp);

    List<Weather> tempRange(Double min, Double max);

    List<Weather> highHumidity(Double humidity);

    List<Weather> rainyDays();

    List<Weather> snowyDays();

    List<Weather> windyDays(Double speed);

    List<Weather> pressureRange(Double min, Double max);

    List<Weather> highVisibility(Double visibility);

    List<Weather> thunderDays();

    List<Weather> tornadoDays();

}