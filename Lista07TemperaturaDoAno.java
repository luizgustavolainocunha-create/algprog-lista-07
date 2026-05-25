import java.util.ArrayList;
import java.util.Scanner;

public class Lista07TemperaturaDoAno {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Double> temperaturas = new ArrayList<>();
            
            String[] meses = {
                "Janeiro", "Fevereiro", "Março", "Abril",
                "Maio", "Junho", "Julho", "Agosto",
                "Setembro", "Outubro", "Novembro", "Dezembro"
            };
            
            double soma = 0;
            
            // Entrada de temperaturas
            for (int i = 0; i < 12; i++) {
                System.out.print("Digite a temperatura média de " + meses[i] + ": ");
                double temp = sc.nextDouble();
                
                temperaturas.add(temp);
                soma += temp;
            }
            
            // Média anual
            double media = soma / 12;
            
            System.out.println("\nMédia anual: " + media);
            
            // Temperaturas acima da média
            System.out.println("\nMeses com temperatura acima da média:");
            
            for (int i = 0; i < temperaturas.size(); i++) {
                if (temperaturas.get(i) > media) {
                    System.out.println(meses[i] + ": " + temperaturas.get(i));
                }
            }
        }
    }
}