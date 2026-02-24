package com.programs;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class WeatherForecast implements WeatherForeCase{

    CacheLRU cacheLRU = new CacheLRU(10);
    @Override
    public List<Double> getTemperatures(LocalDate date) {
        List<Double> data= new ArrayList<Double>() ;
        if(date!=null){
            System.out.println("Date:"+date);
             data = cacheLRU.get(date);
        }
        if(data==null){
            data = new ArrayList<>();
            System.out.println("Data will be picked from DB");

            //Database call if not data in the Cache.
            //Fetch it from the DB and add it in the cache as well.
        }
        System.out.println("Data will be picked from Cache");

        return data;
    }

    public static void main(String[] args) {
        List<Double> temperatures = new ArrayList<>();
        List<Double> test = new ArrayList<>();
        temperatures.add(1d);
        temperatures.add(2d);
        temperatures.add(3d);
        WeatherForecast weatherForecast = new WeatherForecast();
        weatherForecast.cacheLRU.put(LocalDate.now(),temperatures);

        test = weatherForecast.getTemperatures(LocalDate.now());

        System.out.println(test.toString());
    }
}
