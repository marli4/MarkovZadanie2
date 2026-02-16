package com.car;

import java.util.Objects;

public class Car implements Comparable<Car> {
    private int year;
    private String vin;
    private String model;
    private String manufacturer;
    private int mileage;
    private int cost;
    private CarType carType;

    public Car(){};

    public Car(int year) {
        this.year = year;
    }
    public Car(int year, String vin, String model, String manufacturer, int mileage, int cost) {
        this.year = year;
        this.setVin(vin);
        this.model = model;
        this.manufacturer = manufacturer;
        this.mileage = mileage;
        this.cost = cost;
        this.carType = CarType.OTHER;
    }
    public Car(int year, String vin, String model, String manufacturer, int mileage, int cost, CarType carType) {
        this.year = year;
        this.setVin(vin);
        this.model = model;
        this.manufacturer = manufacturer;
        this.mileage = mileage;
        this.cost = cost;
        this.carType = carType;
    }

    @Override
    public String toString() {
        return "Car{" +
                "year=" + year +
                ", vin='" + vin + '\'' +
                ", model='" + model + '\'' +
                ", manufacturer='" + manufacturer + '\'' +
                ", mileage=" + mileage +
                ", cost=" + cost +
                ", type=" + carType +
                "}\n";
    }

    @Override
    public boolean equals(Object obj){
        if(obj == this){
            return true;
        }
        if(obj == null || obj.getClass() != this.getClass()){
            return false;
        }
        return this.vin.equals(((Car) obj).vin);
    }
    @Override
    public int hashCode(){
        return Objects.hash(vin);
    }
    @Override
    public int compareTo(Car o) {
        return this.year - o.year;
    }

    public int getYear() {
        return year;
    }

    public String getVin() {
        return vin;
    }

    public String getModel() {
        return model;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getMileage() {
        return mileage;
    }

    public int getCost() {
        return cost;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public void setVin(String vin) {
        if (vin.length() > 17) vin = vin.substring(0,17);
        else if (vin.length() < 17) vin = "AAAAAAAAAAAAAAAAA";
        this.vin = vin.toUpperCase();
    }

    public void setModel(String model) {
        this.model = model;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public void setCost(int cost) {
        this.cost = cost;
    }

    public CarType getCarType() {
        return carType;
    }

    public void setCarType(CarType carType) {
        this.carType = carType;
    }
}
