package com;

import com.car.Car;

import java.util.*;
import java.util.stream.Collectors;

public class Tasks {
    public static void task1(){
        System.out.println("№1");
        Random random = new Random();
        Car[] cars = new Car[50];
        for (int i = 0; i < cars.length; i++){
            cars[i] = new Car(random.nextInt(2000,2026));
        }

        float avgAge = 0;
        for (Car car : cars){
            avgAge += 2025 - car.getYear();
            if(car.getYear() > 2015){
                System.out.println(car);
            }
        }
        System.out.println("Средний возраст авто " + (avgAge / cars.length));
    }
    public static void task2(){
        System.out.println("\n№2");
        List<String> carModels = new ArrayList<>();
        carModels = List.<String>of("BMW X5","Toyota Camry","Tesla Cybertruck","BMW X5","Lada Kalina","Renault Logan","Toyota Camry");

        Set<String> carModelsSet = carModels.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .peek(System.out::println)
                .collect(Collectors.toSet());

        carModelsSet = carModelsSet.stream()
                .map(s -> s.contains("Tesla") ? "ELECTRO_CAR" : s)
                .collect(Collectors.toSet());
        System.out.println(carModelsSet);
    }
    public static void task3(){
        System.out.println("\n№3");
        Car car1 = new Car(2000,"1111111111111111A","Camri","Toyota",1000,6000000);
        Car car2 = new Car(2022,"1bBBBBBBBBBBBBBBB","CyberTruck","Tesla",0,10000000);
        Car car3 = new Car(2000,"1111111111111111A","Kalina","Lada",10000,1000000);
        Car car4 = new Car(2001,"ABCDEFGHIJKLMNOPA","X5","BMW",8000,5000000);
        Car car5 = new Car(2005,"A2BC3EFGHIJKLMNOP","I8","BMW",5000,4000000);

        Set<Car> carSet = new HashSet<>(List.of(car1,car2,car3,car4,car5));

        System.out.println(carSet);
        System.out.println("car1 equals car2 = " + car1.equals(car2));

        List<Car> carList = new ArrayList<>(carSet.stream().toList());
        carList.sort(null);

        System.out.println("Отсортированный:\n" + carList);
    }
    public static void task4() {
        System.out.println("\n№4");
        List<Car> cars = new ArrayList<>();
        cars.add(new Car(2007, "1111111111111111A", "Camri", "Toyota", 10000, 6000000));
        cars.add(new Car(2000, "1111111111111221A", "Corolla", "Toyota", 15000, 5000000));
        cars.add(new Car(2014, "2111111111111221A", "Rav4", "Toyota", 20000, 4500000));
        cars.add(new Car(2022, "1bBBBBBBBBBBBBBBB", "CyberTruck", "Tesla", 5000, 10000000));
        cars.add(new Car(2000, "1111111111111111A", "Kalina", "Lada", 100000, 1000000));
        cars.add(new Car(2001, "ABCDEFGHIJKLMNOPA", "X5", "BMW", 80000, 5000000));
        cars.add(new Car(2005, "A2BC3EFGHIJKLMNOP", "I8", "BMW", 25000, 4000000));
        cars.add(new Car(1969, "F3BC1EFGHIJKLMNAA", "250", "Ikarus", 10000, 10000000));

        //сортировка + пробег меньше 50000
        List<Car> result = cars.stream()
                .filter(o -> o.getMileage() < 50000)
                .sorted(Comparator.comparing(Car::getCost).reversed())
                .toList();
        System.out.println("Отсортированные + с пробегом меньше 50000\n" + result);

        //топ-3 самых дорогих
        result = cars.stream()
                .sorted(Comparator.comparing(Car::getCost).reversed())
                .limit(3)
                .toList();
        System.out.println("\nТоп-3 самые дорогие машины\n" + result);

        //средний пробег
        double avgMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.println("\nСредний пробег: " + avgMileage);

        //мапа
        Map<String, List<Car>> carMap = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        System.out.println("\nMap:\n" + carMap);
    }

}
