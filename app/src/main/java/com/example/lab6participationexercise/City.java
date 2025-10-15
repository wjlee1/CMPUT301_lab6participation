package com.example.lab6participationexercise;

/**
 * Defines a city data structure
 * @author wjlee1
 * @version 1
 */
public class City implements Comparable<City> {
    private String city;
    private String province;

    /**
     * Constructor
     * @param city City
     * @param province Province
     */
    City(String city, String province){
        this.city = city;
        this.province = province;
    }

    /**
     * Get city name
     * @return city name
     */
    String getCityName(){
        return this.city;
    }

    /**
     * Get province name
     * @return province name
     */
    String getProvinceName(){
        return this.province;
    }

    /**
     * Compares to another city
     * @param o the object to be compared.
     * @return 0 if the same, negative if a less than b, positive if a greater than b
     */
    @Override
    public int compareTo(City o) {
        return this.city.compareTo(o.getCityName()); // this.city refers to the city name
    }
}