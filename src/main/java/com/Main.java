package com;

import com.car.Car;
import com.car.CarType;
import com.cardealership.CarDealership;

import java.util.Scanner;

public class Main {
    static void main(String[] args){
//        Tasks.task1();
//        Tasks.task2();
//        Tasks.task3();
//        Tasks.task4();

        Scanner sc = new Scanner(System.in);

        CarDealership carDealership = new CarDealership();
        carDealership.addCarToList(new Car(2007, "1111111111111111A", "Camri", "Toyota", 10000, 6000000, CarType.SEDAN));
        carDealership.addCarToList(new Car(2005, "1111111111111111A", "aaaaaaaaaaaa", "Tfsdfsdf", 10000, 6000000, CarType.SEDAN));
        carDealership.addCarToList(new Car(2000, "1111111111111221A", "Corolla", "Toyota", 15000, 5000000, CarType.SEDAN));
        carDealership.addCarToList(new Car(2014, "2111111111111221A", "Rav4", "Toyota", 20000, 4500000, CarType.OTHER));
        carDealership.addCarToList(new Car(2022, "1bBBBBBBBBBBBBBBB", "CyberTruck", "Tesla", 5000, 10000000, CarType.ELECTRIC));
        carDealership.addCarToList(new Car(2000, "1111111111111111A", "Kalina", "Lada", 100000, 1000000, CarType.SEDAN));
        carDealership.addCarToList(new Car(2001, "ABCDEFGHIJKLMNOPA", "X5", "BMW", 80000, 5000000, CarType.SEDAN));
        carDealership.addCarToList(new Car(2005, "A2BC3EFGHIJKLMNOP", "I8", "BMW", 25000, 4000000, CarType.OTHER));
        carDealership.addCarToList(new Car(1969, "F3BC1EFGHIJKLMNAA", "250", "Ikarus", 10000, 10000000, CarType.BUS));

        //меню
        String answer;
        do{
            System.out.println("Введите номер операции: ");
            answer = sc.next();

            switch (answer){
                case "0":
                    break;
                case "1":

            }
        }while(!answer.equals("0"));
        System.out.println("Введите номер операции:");

        System.out.println("\nfindByManufacturer(Toyota):\n" + carDealership.findByManufacturer("Toyota"));
        System.out.println("\nsortedByYear():\n" + carDealership.sortedByYear());
        System.out.println("\n");
        carDealership.printAvgCostByType(CarType.OTHER);
        System.out.println("\n");
        carDealership.printCarTypeStatistics();
    }
}
