package com.cardealership;

import com.car.Car;
import com.car.CarType;

import java.util.*;

public class CarDealership {
    List<Car> carList;

    public CarDealership(){
        carList = new ArrayList<>();
    }
    //добавить машину
    public void addCar(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Year:");
        int year = Integer.parseInt(sc.nextLine());
        System.out.println("VIN:");
        String vin = sc.nextLine();
        System.out.println("Model:");
        String model = sc.nextLine();
        System.out.println("Manufacturer:");
        String manufacturer = sc.nextLine();
        System.out.println("Mileage:");
        int mileage = Integer.parseInt(sc.nextLine());
        System.out.println("Cost");
        int cost = Integer.parseInt(sc.nextLine());
        System.out.println("Car type (SEDAN,SUV,ELECTRIC,BUS,OTHER):");
        CarType cartype = CarType.fromString(sc.nextLine());
        addCarToList(new Car(year,vin,model,manufacturer,mileage,cost,cartype));
    }
    public boolean addCarToList(Car car){
        for(int i = 0; i < carList.toArray().length; i++){
            if (carList.get(i).equals(car)){
                return false;
            }
        }
        carList.add(car);
        return true;
    }
    //найти все машины указанного производителя
    public List<Car> findByManufacturer(String manufacturer){
        return carList.stream()
                .filter(o -> o.getManufacturer().equals(manufacturer))
                .toList();
    }
    //вывести среднюю цену машин определенного типа
    public void printAvgCostByType(CarType type){
        System.out.println("Средняя цена " + type + ": " + (int) carList.stream()
                .filter(o -> o.getCarType() == type)
                .mapToInt(Car::getCost)
                .average()
                .orElse(0)
        );
    }
    //вернуть список машин, отсортированных по году выпуска от новых к старым
    public List<Car> sortedByYear(){
        return carList.stream()
                .sorted(Comparator.comparing(Car::getYear).reversed())
                .toList();
    }
    public void printCarTypeStatistics(){
        Map<CarType, Integer> typeStatistics = new HashMap<>();
        for(int i = 0; i < CarType.values().length; i++){
            typeStatistics.put(CarType.values()[i],0);
        }
        for(int i = 0; i < carList.toArray().length; i++){
            typeStatistics.put(carList.get(i).getCarType(), typeStatistics.get(carList.get(i).getCarType()) + 1);
        }
        System.out.println(typeStatistics);
    }
    //самая старая и самая новая машина в наличии
    public void printTheOldestAndTheNewest(){
        Car oldest = carList.stream().min(Comparator.comparing(Car::getYear)).orElseGet(() -> new Car());
        Car newest = carList.stream().max(Comparator.comparing(Car::getYear)).orElseGet(() -> new Car());
        System.out.println("Самая старая: " + oldest);
        System.out.println("Самая новая: " + newest);

    }
}
