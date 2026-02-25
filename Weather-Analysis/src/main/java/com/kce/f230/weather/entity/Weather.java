package com.kce.f230.weather.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import lombok.Data;

@Data
@Document(collection = "weather")
public class Weather {

    @Id
    private String id;

    @Field("datetime_utc")
    private String datetime;

    @Field("_conds")
    private String condition;

    @Field("_dewptm")
    private Double dewPoint;

    @Field("_fog")
    private Integer fog;

    @Field("_hail")
    private Integer hail;

    @Field("_heatind")
    private Double heatIndex;

    @Field("_hum")
    private Double humidity;

    @Field("_precipm")
    private Double precipitation;

    @Field("_pressurem")
    private Double pressure;

    @Field("_rain")
    private Integer rain;

    @Field("_snow")
    private Integer snow;

    @Field("_tempm")
    private Double temperature;

    @Field("_thunder")
    private Integer thunder;

    @Field("_tornado")
    private Integer tornado;

    @Field("_vism")
    private Double visibility;

    @Field("_wdird")
    private Double windDirDegree;

    @Field("_wdire")
    private String windDir;

    @Field("_wgustm")
    private Double windGust;

    @Field("_windchillm")
    private Double windChill;

    @Field("_wspdm")
    private Double windSpeed;
}