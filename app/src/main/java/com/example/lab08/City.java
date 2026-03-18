package com.example.lab08;

public class City {
    private String cityName;
    private String province;

    public City(String cityName, String province) {
        this.cityName = cityName;
        this.province = province;
    }

    public String getCityName() {
        return cityName;
    }

    public String getProvince() {
        return province;
    }
}