package LW03;

import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Temperature temp = new Temperature();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter Fahrenheit Value: ");
        double celValue = input.nextDouble();
        temp.setFahrenheit(celValue);
        System.out.printf("The equivalent Celsius value is: " + temp.getCelsius());
    }
}