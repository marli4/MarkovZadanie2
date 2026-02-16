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
        System.out.println(carList.stream()
                .filter(o -> o.getCarType() == type)
                .mapToInt(Car::getCost)
                .average()
                .orElse(0)
        );
    }
    //вернуть список машин, отсортированных по году выпуска от новых к старым
    public List<Car> sortedByYear(){
        return carList.stream()
                .sorted(Comparator.comparing(Car::getYear))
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
}
