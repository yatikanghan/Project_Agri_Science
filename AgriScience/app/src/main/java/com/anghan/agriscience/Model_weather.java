package com.anghan.agriscience;

public class Model_weather {
    String windspeed, currentcity,country, description, deg,gust,pressure,humidity,sunrise,sunset;
    Double strtemprature;

    public Model_weather(String windspeed, String currentcity, String country, String description, String deg, String gust, String pressure, String humidity, String sunrise, String sunset, Double strtemprature) {
        this.windspeed = windspeed;
        this.currentcity = currentcity;
        this.country = country;
        this.description = description;
        this.deg = deg;
        this.gust = gust;
        this.pressure = pressure;
        this.humidity = humidity;
        this.sunrise = sunrise;
        this.sunset = sunset;
        this.strtemprature = strtemprature;
    }

    public Model_weather() {
    }

    public String getWindspeed() {
        return windspeed;
    }

    public void setWindspeed(String windspeed) {
        this.windspeed = windspeed;
    }

    public String getCurrentcity() {
        return currentcity;
    }

    public void setCurrentcity(String currentcity) {
        this.currentcity = currentcity;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDeg() {
        return deg;
    }

    public void setDeg(String deg) {
        this.deg = deg;
    }

    public String getGust() {
        return gust;
    }

    public void setGust(String gust) {
        this.gust = gust;
    }

    public String getPressure() {
        return pressure;
    }

    public void setPressure(String pressure) {
        this.pressure = pressure;
    }

    public String getHumidity() {
        return humidity;
    }

    public void setHumidity(String humidity) {
        this.humidity = humidity;
    }

    public String getSunrise() {
        return sunrise;
    }

    public void setSunrise(String sunrise) {
        this.sunrise = sunrise;
    }

    public String getSunset() {
        return sunset;
    }

    public void setSunset(String sunset) {
        this.sunset = sunset;
    }

    public Double getStrtemprature() {
        return strtemprature;
    }

    public void setStrtemprature(Double strtemprature) {
        this.strtemprature = strtemprature;
    }
}
