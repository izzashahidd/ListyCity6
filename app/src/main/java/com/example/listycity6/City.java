package com.example.listycity6;

/**
 * This is a class that defines a City.
 */
public class City implements Comparable {

    /** Name of the city */
    private String city;

    /** Name of the province */
    private String province;

    /**
     * Constructs a City with a name and province.
     * @param city city name
     * @param province province name
     */
    City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * @return the city name
     */
    String getCityName() {
        return this.city;
    }

    /**
     * @return the province name
     */
    String getProvinceName() {
        return this.province;
    }

    @Override
    public int compareTo(Object o) {
        City other = (City) o;
        return this.city.compareTo(other.getCityName());
    }
}