package edu.uoc.ds.adt;

import edu.uoc.ds.adt.model.WeatherStationData;
import edu.uoc.ds.adt.model.WeatherStationDataSummaryItem;
import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;

public class PR1WeatherStationDataQueue {

    private final Queue<WeatherStationData> queue;

    // Total (with no dependency for  poll() over the queue)
    private double totalPrecipitation = 0.0;
    private double totalAvgAirTemperature = 0.0;
    private int totalRows = 0;

    // Added by year (HashMap  not used in ArchitectureTest)
    private final int[] years;
    private final double[] yearAccumPrecip;
    private final double[] yearAccumAvgTemp;
    private final int[] yearRows;

    public PR1WeatherStationDataQueue(int capacity, int[] years) {
        this.queue = new QueueArrayImpl<>(capacity);

        this.years = years.clone();
        this.yearAccumPrecip = new double[years.length];
        this.yearAccumAvgTemp = new double[years.length];
        this.yearRows = new int[years.length];
    }

    public Queue<WeatherStationData> getQueue() {
        return queue;
    }

    public void add(WeatherStationData data) {
        queue.add(data);

        // Global
        totalPrecipitation += data.getPrecipitation();
        totalAvgAirTemperature += data.getAvgAirTemperature();
        totalRows++;

        // By year
        int y = data.getLastUpdated().getYear();
        int idx = indexOfYear(y);
        if (idx >= 0) {
            yearAccumPrecip[idx] += data.getPrecipitation();
            yearAccumAvgTemp[idx] += data.getAvgAirTemperature();
            yearRows[idx]++;
        }
    }

    public double getMeanPrecipitation() {
        return totalRows == 0 ? 0.0 : totalPrecipitation / totalRows;
    }

    public double getMeanAvgAirTemperature() {
        return totalRows == 0 ? 0.0 : totalAvgAirTemperature / totalRows;
    }

    public WeatherStationDataSummaryItem getWeatherStationDataSumaryItem(int year) {
        int idx = indexOfYear(year);
        if (idx < 0) {
            return new WeatherStationDataSummaryItem(year, 0.0, 0.0, 0);
        }

        int rows = yearRows[idx];
        double meanTemp = rows == 0 ? 0.0 : (yearAccumAvgTemp[idx] / rows);

        return new WeatherStationDataSummaryItem(
                year,
                yearAccumPrecip[idx],
                meanTemp,
                rows
        );
    }

    private int indexOfYear(int year) {
        for (int i = 0; i < years.length; i++) {
            if (years[i] == year) return i;
        }
        return -1;
    }
}