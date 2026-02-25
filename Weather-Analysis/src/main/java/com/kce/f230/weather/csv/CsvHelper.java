package com.kce.f230.weather.csv;

import com.kce.f230.weather.entity.Weather;
import com.opencsv.CSVReader;
import org.springframework.core.io.ClassPathResource;

import java.io.InputStreamReader;
import java.util.*;

public class CsvHelper {

    public static List<Weather> readCSV() {

        List<Weather> list = new ArrayList<>();

        try (CSVReader reader = new CSVReader(
                new InputStreamReader(
                        new ClassPathResource("weather-data.csv").getInputStream()
                )
        )) {

            String[] r;
            reader.readNext();

            while ((r = reader.readNext()) != null) {

                Weather w = new Weather();

                w.setDatetime(r[0]);
                w.setCondition(r[1]);
                w.setDewPoint(parseDouble(r[2]));
                w.setFog(parseInt(r[3]));
                w.setHail(parseInt(r[4]));
                w.setHeatIndex(parseDouble(r[5]));
                w.setHumidity(parseDouble(r[6]));
                w.setPrecipitation(parseDouble(r[7]));
                w.setPressure(parseDouble(r[8]));
                w.setRain(parseInt(r[9]));
                w.setSnow(parseInt(r[10]));
                w.setTemperature(parseDouble(r[11]));
                w.setThunder(parseInt(r[12]));
                w.setTornado(parseInt(r[13]));
                w.setVisibility(parseDouble(r[14]));
                w.setWindDirDegree(parseDouble(r[15]));
                w.setWindDir(r[16]);
                w.setWindGust(parseDouble(r[17]));
                w.setWindChill(parseDouble(r[18]));
                w.setWindSpeed(parseDouble(r[19]));

                list.add(w);
            }

        } catch (Exception e) {
            throw new RuntimeException(e);
        }

        return list;
    }

    private static Double parseDouble(String v) {
        if (v == null || v.isBlank() || v.equals("-9999")) return null;
        return Double.valueOf(v);
    }

    private static Integer parseInt(String v) {
        if (v == null || v.isBlank()) return 0;
        return Integer.valueOf(v);
    }
}