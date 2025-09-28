package LW03;

public class Temperature {
    private double celsius;
    private double fahrenheit;


    public Temperature() {
    }

    public Temperature(double celsius) {
        this.celsius = celsius;
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        this.celsius =fahrenheit;
        fahrenheit=(celsius*9/5)+32;
    }

    public double getFahrenheit() {
        return fahrenheit;
    }

    public void setFahrenheit(double fahrenheit) {
        this.fahrenheit = celsius;
        celsius=(fahrenheit-32)*5/9;
    }
}
