package com.pluralsight;

public class Vehicle extends Asset {
    private String makeModel;
    private int odometer, year;
    public Vehicle(double originalCost,
                   String dataAcquired,
                   String description,
                   String makeModel,
                   int odometer,
                   int year) {

        super(description,dataAcquired,originalCost);
        this.makeModel = makeModel;
        this.odometer = odometer;
        this.year = year;

    }

    public String getMakeModel() {
        return makeModel;
    }

    public void setMakeModel(String makeModel) {
        this.makeModel = makeModel;
    }

    public int getOdometer() {
        return odometer;
    }

    public void setOdometer(int odometer) {
        this.odometer = odometer;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public double getOriginalCost() {
        if(year <= 3 ) {
            originalCost= originalCost* 0.97;
        } else if (year <= ) {


        }

    }
}
