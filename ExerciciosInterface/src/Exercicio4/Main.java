package Exercicio4;

//Crie uma interface ConversorTemperatura com os métodos
// celsiusParaFahrenheit() e fahrenheitParaCelsius().
// Implemente uma classe ConversorTemperaturaPadrao que implementa
// essa interface com as fórmulas de conversão e exibe os resultados.

public class Main {
    public static void main(String[] args) {

        ConversorTemperaturaPadrao cidade1 = new ConversorTemperaturaPadrao();
        ConversorTemperaturaPadrao cidade2 = new ConversorTemperaturaPadrao();
        cidade1.setCelsius(22);
        cidade2.setFahrenheit(13);
        cidade1.celsiusParaFahrenheit();
        cidade2.fahrenheitParaCelsius();




    }
}
