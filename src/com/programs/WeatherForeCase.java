package com.programs;

import java.time.LocalDate;
import java.util.List;

public interface WeatherForeCase {
            List<Double> getTemperatures(LocalDate date);
}
