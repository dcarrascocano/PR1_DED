package edu.uoc.ds.adt.model;

public class WeatherStationDataSummaryItem {
    private final int year;
    private final double accumulatedPrecipitation;
    private final double meanAvgAirTemperature;
    private final int rows;

    public WeatherStationDataSummaryItem(int year,
                                         double accumulatedPrecipitation,
                                         double meanAvgAirTemperature,
                                         int rows) {
        this.year = year;
        this.accumulatedPrecipitation = accumulatedPrecipitation;
        this.meanAvgAirTemperature = meanAvgAirTemperature;
        this.rows = rows;
    }

    public double getAccumulatedPrecipitation() {
        return accumulatedPrecipitation;
    }

    public double getMeanAvgAirTemperature() {
        return meanAvgAirTemperature;
    }

    public int numRows() {
        return rows;
    }
}