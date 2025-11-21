import java.util.Scanner;

public class ConversorTemperatura {
    public static void main(String[] args) {

        // Criação do Scanner para ler os dados do usuário
        Scanner input = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite a temperatura em Celsius (°C): ");
        double celsius = input.nextDouble();

        // Cálculos de conversão
        double fahrenheit = (celsius * 9 / 5) + 32;
        double kelvin = celsius + 273.15;

        // Exibição dos resultados
        System.out.println("\nPráticas\n");
        System.out.println("Temperatura em Celsius: " + celsius + " °C");
        System.out.println("Temperatura em Fahrenheit: " + fahrenheit + " °F");
        System.out.println("Temperatura em Kelvin: " + kelvin + " K");

        // Fechando o Scanner
        input.close();
    }
}
