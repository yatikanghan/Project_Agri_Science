public class Model_weather {
    String temprature, windspeed, currentcity, country, description, pressure, humidity, deg,gust,sunrise,sunset;

    public Model_weather(String temprature, String windspeed, String currentcity, String country, String description, String pressure, String humidity, String deg, String gust, String sunrise, String sunset) {
        this.temprature = temprature;
        this.windspeed = windspeed;
        this.currentcity = currentcity;
        this.country = country;
        this.description = description;
        this.pressure = pressure;
        this.humidity = humidity;
        this.deg = deg;
        this.gust = gust;
        this.sunrise = sunrise;
        this.sunset = sunset;
    }

    public Model_weather() {
    }

    public String getTemprature() {
        return temprature;
    }

    public void setTemprature(String temprature) {
        this.temprature = temprature;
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
}
