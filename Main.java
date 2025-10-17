// Sem 'package'

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 1. Cria as dependências de forma simples
        Scanner scanner = new Scanner(System.in);
        ImovelService service = new ImovelService();
        MenuImobiliaria ui = new MenuImobiliaria(service, scanner);

        // 2. Inicia a aplicação
        ui.iniciar();

        // 3. Fecha o scanner ao final
        scanner.close();
    }
}