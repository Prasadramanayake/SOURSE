package LW03;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Temperature temp = new Temperature();
        Scanner input = new Scanner(System.in);
        System.out.print("Enter celsius Value: ");
        double farValue = input.nextDouble();
        temp.setCelsius(farValue);
        System.out.printf("The equivalent Fahrenheit value is: "+ temp.getFahrenheit());

    }
}
