package com.pluralsight;

public class House extends Asset{
    private String address;
    private int conditions, squareFoot, lotSize;

    public House(String description, String dataAcquired, double originalCost, String address, int conditions, int squareFoot, int lotSize) {
        super(description, dataAcquired, originalCost);
        this.address = address;
        this.conditions = conditions;
        this.squareFoot = squareFoot;
        this.lotSize = lotSize;
    }
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public int getConditions() {
        return conditions;
    }

    public void setConditions(int conditions) {
        this.conditions = conditions;
    }

    public int getSquareFoot() {
        return squareFoot;
    }

    public void setSquareFoot(int squareFoot) {
        this.squareFoot = squareFoot;
    }

    public int getLotSize() {
        return lotSize;
    }

    public void setLotSize(int lotSize) {
        this.lotSize = lotSize;
    }
    @Override
    public double getOriginalCost() {
        if(getConditions() == 1){
            originalCost = 180.00 * squareFoot;
        } else if (getConditions() == 2) {
            originalCost = 130.00 * squareFoot;
        } else if (getConditions() == 3) {
            originalCost = 90.00 * squareFoot;
        } else if (getConditions() == 4) {
            originalCost = 80.00 *  squareFoot;

        } return originalCost * 0.25 * lotSize;

    }

}
