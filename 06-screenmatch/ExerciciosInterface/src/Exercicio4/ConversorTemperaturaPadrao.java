package Exercicio4;

public class ConversorTemperaturaPadrao implements ConversorTemperatura {

    public double getFahrenheit() {
        return fahrenheit;
    }

    public void setFahrenheit(double fahrenheit) {
        this.fahrenheit = fahrenheit;
    }

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double celsius) {
        this.celsius = celsius;
    }

    private double fahrenheit;
    private double celsius;


    public void celsiusParaFahrenheit(){
        fahrenheit = (this.celsius*1.8) + 32;
        System.out.println(celsius+ " graus celsius em fahrenheit são: "+fahrenheit +" graus");

    }
    public void fahrenheitParaCelsius(){
        celsius = (this.fahrenheit-32) / 1.8;
        System.out.println(fahrenheit+ " graus fahrenheit em celsius são: "+celsius +" graus");

    }
}
