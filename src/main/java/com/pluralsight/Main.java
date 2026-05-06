package com.pluralsight;

public class Main {
    public static void main(String[] args) {
        System.out.println(NameFormatter.format("Dr John B Alex, phd"));
        System.out.println(NameFormatter.format("Johnson B Alex, phd"));
        System.out.println(NameFormatter.format("Johnson B Alex"));
        System.out.println(NameFormatter.format("Johnson  Alex"));

        System.out.println(NameFormatter.format("Johnson ","Alex"));
        System.out.println(NameFormatter.format("Dr","Johnson","B","Mel","PhD"));
    }
}
