package com.car;

public enum CarType {
    SEDAN,
    SUV,
    ELECTRIC,
    BUS,
    OTHER;

    public static CarType fromString(String str){
        if(str == null){
            return OTHER;
        }
        try{
            return CarType.valueOf(str);
        }
        catch(Exception e){
            return OTHER;
        }
    }
}
