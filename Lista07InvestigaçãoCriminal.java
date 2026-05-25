import java.util.ArrayList;
import java.util.Scanner;

public class Lista07InvestigaçãoCriminal {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<String> respostas;
            respostas = new ArrayList<>();
            
            String[] perguntas = {
                "Telefonou para a vítima?",
                "Esteve no local do crime?",
                "Mora perto da vítima?",
                "Devia para a vítima?",
                "Já trabalhou com a vítima?"
            };
            
            int positivas = 0;
            
            for (String pergunta : perguntas) {
                System.out.print(pergunta + " (sim/nao): ");
                String resposta = sc.nextLine();
                
                respostas.add(resposta);
                
                if (resposta.equalsIgnoreCase("sim")) {
                    positivas++;
                }
            }
            
            System.out.println("\nClassificação:");
            
            if (positivas == 2) {
                System.out.println("Suspeita");
            } else if (positivas >= 3 && positivas <= 4) {
                System.out.println("Cúmplice");
            } else if (positivas == 5) {
                System.out.println("Assassino");
            } else {
                System.out.println("Inocente");
            }
        }
    }
}