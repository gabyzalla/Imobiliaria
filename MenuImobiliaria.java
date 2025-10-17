// Sem 'package'

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Scanner;
// Importacao necessaria para formatar a data
import java.time.format.DateTimeFormatter; 

public class MenuImobiliaria {
    
    private final ImovelService service;
    private final Scanner scanner;
    private final NumberFormat currencyFormatter;

    public MenuImobiliaria(ImovelService service, Scanner scanner) {
        this.service = service;
        this.scanner = scanner;
        this.currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));
    }

    public void iniciar() {
        System.out.println("Bem-vindo ao Sistema de Corretora Imobiliaria");
        int opcao; 

        do {
            exibirMenu(); 
            try {
                opcao = Integer.parseInt(scanner.nextLine()); 
                processarOpcao(opcao); 

            } catch (NumberFormatException e) {
                // --- Texto corrigido sem acento ---
                System.out.println("Erro: Opcao invalida! Digite apenas numeros.");
                opcao = -1; 
            } catch (Exception e) {
                System.out.println("Ocorreu um erro. " + e.getMessage());
                opcao = -1; 
            }
        } while (opcao != 0); 

        System.out.println("Sistema finalizado.");
    }


    private void exibirMenu() {
        System.out.println("\n--- MENU PRINCIPAL ---");
        System.out.println("[1]. Cadastrar Imovel");
        System.out.println("[2]. Alugar Imovel");
        System.out.println("[3]. Disponibilizar Imovel (Encerrar Contrato)");
        System.out.println("[4]. Calcular Valor do Aluguel");
        System.out.println("[5]. Listar TODOS os Imoveis");
        System.out.println("[6]. Listar Imoveis ALUGADOS");
        System.out.println("[7]. Deletar Imovel");
        System.out.println("[0]. Sair");
        // --- Texto corrigido sem acento ---
        System.out.print("Digite sua opcao: ");
    }

    private void processarOpcao(int opcao) {
        switch (opcao) {
            case 1 -> cadastrarImovel();
            case 2 -> alugarImovel();
            case 3 -> disponibilizarImovel();
            case 4 -> calcularAluguel();
            case 5 -> listarTodosImoveis();
            case 6 -> listarImoveisAlugados();
            case 7 -> deletarImovel();
            case 0 -> {} // Sair
            // --- Texto corrigido sem acento ---
            default -> System.out.println("Opcao invalida.");
        }
    }

    // --- Métodos Auxiliares ---

    private void pressionarEnterParaContinuar() {
        System.out.println("\nPressione Enter para continuar...");
        scanner.nextLine();
    }

    private String lerString(String prompt) {
        System.out.print(prompt + ": ");
        return scanner.nextLine();
    }

    private double lerDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(lerString(prompt));
            } catch (NumberFormatException e) {
                // --- Texto corrigido sem acento ---
                System.out.println("Valor invalido. Digite um numero (ex: 1500.50).");
            }
        }
    }

    private int lerInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(lerString(prompt));
            } catch (NumberFormatException e) {
                // --- Texto corrigido sem acento ---
                System.out.println("Valor invalido. Digite um numero inteiro.");
            }
        }
    }

    private boolean lerBoolean(String prompt) {
        while (true) {
            String input = lerString(prompt + " (s/n)").toLowerCase();
            if ("s".equals(input)) return true;
            if ("n".equals(input)) return false;
            // --- Texto corrigido sem acento ---
            System.out.println("Resposta invalida. Digite 's' para sim ou 'n' para nao.");
        }
    }

    private Proprietario lerDadosProprietario() {
        System.out.println("--- Dados do Proprietario ---");
        String nome = lerString("Nome do Proprietario");
        String tel = lerString("Telefone do Proprietario");
        String cpf = lerString("CPF do Proprietario");
        return new Proprietario(nome, tel, cpf);
    }

    private Inquilino lerDadosInquilino() {
        System.out.println("--- Dados do Inquilino ---");
        String nome = lerString("Nome do Inquilino");
        String tel = lerString("Telefone do Inquilino");
        String cpf = lerString("CPF do Inquilino");
        return new Inquilino(nome, tel, cpf);
    }
    
    // Helper para exibir listas formatadas com ID
    private boolean exibirListaDeImoveis(List<Imovel> lista, String titulo) {
        System.out.println("\n--- " + titulo + " ---");
        if (lista.isEmpty()) {
            // --- Texto corrigido sem acento ---
            System.out.println("Nenhum imovel encontrado.");
            return false;
        }

        for (Imovel imovel : lista) {
            System.out.println("---------------------------------");
            // AQUI MOSTRAMOS O ID!
            System.out.printf("[ID: %d] %s\n", imovel.getId(), imovel.verificarDisponibilidade());
            
            // Mostra informações extras se for a lista de "Todos"
            if (titulo.contains("TODOS")) {
                 // --- Texto corrigido sem acento ---
                 System.out.println("Permite Pets: " + (imovel.isPermitePets() ? "Sim" : "Nao"));
                 System.out.println("Proprietario: " + imovel.contatoProprietario());
            }
            
            // Mostra informações extras se for a lista de "Alugados"
            if (titulo.contains("ALUGADOS") && imovel.getInquilino() != null) {
                 System.out.println("Inquilino: " + imovel.getInquilino().getNome());
            }
        }
        return true;
    }
    
    // --- Métodos de Ação (Atualizados) ---

    private void cadastrarImovel() {
        System.out.println("--- Cadastro de Novo Imovel ---");
        Proprietario prop = lerDadosProprietario();

        System.out.println("--- Dados do Imovel ---");
        String endereco = lerString("Endereco (Rua/Av.)");
        String numero = lerString("Numero do Predio/Casa");

        double aluguelBase = lerDouble("Valor do Aluguel Mensal (ex: 2000.00)");
        double condominio = lerDouble("Valor Condominio");
        // --- Texto corrigido sem acento ---
        double manutencao = lerDouble("Taxa Manutencao");
        double caucao = lerDouble("Valor Caucao (ex: 3x aluguel)");
        // --- Texto corrigido sem acento ---
        boolean pets = lerBoolean("Permite pets?");

        System.out.println("Tipo de Imovel: 1. Casa | 2. Apartamento | 3. Comercial");
        // --- Texto corrigido sem acento ---
        int tipo = lerInt("Digite o numero correspondente ao tipo");

        Imovel novoImovel = null;
        switch (tipo) {
            case 1:
                novoImovel = new Casa(endereco, numero, prop, aluguelBase, condominio, manutencao, pets, caucao);
                break;
            case 2:
                // --- Texto corrigido sem acento ---
                String unidade = lerString("Numero do Apartamento (ex: 101)"); 
                novoImovel = new Apartamento(endereco, numero, unidade, prop, aluguelBase, condominio, manutencao, pets, caucao); 
                break;
            case 3:
                // --- Texto corrigido sem acento ---
                String tipoNegocio = lerString("Tipo de negocio permitido (ex: Loja)");
                novoImovel = new Comercio(endereco, numero, prop, aluguelBase, condominio, manutencao, pets, caucao, tipoNegocio);
                break;
            default:
                // --- Texto corrigido sem acento ---
                System.out.println("Tipo invalido. Cadastro cancelado.");
                pressionarEnterParaContinuar(); 
                return;
        }

        if (service.cadastrarImovel(novoImovel)) {
            System.out.println("Imovel cadastrado com sucesso!");
        } else {
            // --- Texto corrigido sem acento ---
            System.out.println("Erro: Imovel com este endereco e numero ja existe.");
        }
        pressionarEnterParaContinuar(); 
    }

    
    // --- MÉTODO ATUALIZADO ---
    private void alugarImovel() {
        System.out.println("--- Alugar Imovel ---");
        
        List<Imovel> disponiveis = service.getImoveisDisponiveis();
        // --- Texto corrigido sem acento ---
        boolean temDisponiveis = exibirListaDeImoveis(disponiveis, "Imoveis Disponiveis para Aluguel");
        
        if (!temDisponiveis) {
            pressionarEnterParaContinuar();
            return; 
        }

        System.out.println("---------------------------------");
        // --- Texto corrigido sem acento ---
        int id = lerInt("Digite o ID do imovel que deseja alugar");
        
        Inquilino inquilino = lerDadosInquilino();
        // --- Texto corrigido sem acento ---
        int meses = lerInt("Tempo de contrato (em meses)");

        // 1. Calcula os custos *ANTES* de alugar, para pegar o valor do caução.
        Optional<CalculaAluguel> calculoOpt = service.calcularAluguel(id, meses);

        // Verifica se o cálculo foi bem-sucedido
        if (calculoOpt.isEmpty()) {
            // --- Texto corrigido sem acento ---
            System.out.println("Erro: Imovel com ID " + id + " nao foi encontrado para calcular.");
            pressionarEnterParaContinuar();
            return;
        }
        
        // Guarda os valores calculados
        CalculaAluguel calc = calculoOpt.get();


        // 2. Tenta alugar
        if (service.alugarImovel(id, inquilino, meses)) {
            System.out.println("Imovel alugado com sucesso!");
            
            // 3. Busca o imóvel (agora alugado) para pegar a data de disponibilidade
            Optional<Imovel> imovelOpt = service.buscarPorId(id);
            
            if (imovelOpt.isPresent()) {
                Imovel imovelAlugado = imovelOpt.get();
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

                // Mostra os detalhes do contrato e os valores
                // --- Textos corrigidos sem acento ---
                System.out.println("\n--- Detalhes do Contrato ---");
                System.out.println("Imovel ID: " + imovelAlugado.getId());
                System.out.println("Inquilino: " + inquilino.getNome());
                System.out.println("Periodo: " + meses + " meses");
                System.out.println("Termino do contrato (Disponivel a partir de): " + imovelAlugado.getDataDisponibilidade().format(formatter));
                
                System.out.println("--- Detalhes Financeiros ---");
                double valorMensalTotal = calc.valorMensalBase() + calc.taxasMensais();
                System.out.println("Valor Mensal (Aluguel + Taxas): " + currencyFormatter.format(valorMensalTotal));
                System.out.println("Valor Caucao (Pago na entrada): " + currencyFormatter.format(calc.valorCaucao()));
                System.out.println("Valor Total (1o Pagamento): " + currencyFormatter.format(calc.valorTotalPagamento()));
            }

        } else {
            // --- Texto corrigido sem acento ---
            System.out.println("Erro: Nao foi possivel alugar. ID nao encontrado ou imovel ja alugado.");
        }
        pressionarEnterParaContinuar(); 
    }
    // --- FIM DA ATUALIZAÇÃO ---


    private void disponibilizarImovel() {
        // --- Texto corrigido sem acento ---
        System.out.println("--- Disponibilizar Imovel (Encerrar Contrato) ---");
        
        List<Imovel> alugados = service.getImoveisAlugados();
        boolean temAlugados = exibirListaDeImoveis(alugados, "Imoveis Alugados");
        
        if (!temAlugados) {
            pressionarEnterParaContinuar();
            return; 
        }
        
        System.out.println("---------------------------------");
        // --- Texto corrigido sem acento ---
        int id = lerInt("Digite o ID do imovel que deseja disponibilizar");

        if (service.disponibilizarImovel(id)) {
            // --- Texto corrigido sem acento ---
            System.out.println("Imovel marcado como disponivel.");
        } else {
            // --- Texto corrigido sem acento ---
            System.out.println("Erro: ID nao encontrado ou imovel ja estava disponivel.");
        }
        pressionarEnterParaContinuar(); 
    }

    private void calcularAluguel() {
        // --- Texto corrigido sem acento ---
        System.out.println("--- Calculo de Aluguel ---");
        
        List<Imovel> todos = service.getTodosImoveis();
        boolean temImoveis = exibirListaDeImoveis(todos, "Todos os Imoveis Cadastrados");

        if (!temImoveis) {
            pressionarEnterParaContinuar();
            return;
        }
        
        System.out.println("---------------------------------");
        // --- Texto corrigido sem acento ---
        int id = lerInt("Digite o ID do imovel para calcular");
        int meses = lerInt("Calcular para quantos meses?");

        Optional<CalculaAluguel> calculoOpt = service.calcularAluguel(id, meses);

        if (calculoOpt.isPresent()) {
            CalculaAluguel calc = calculoOpt.get();
            // --- Texto corrigido sem acento ---
            System.out.println("\n--- Projecao de Custos (Imovel ID: " + id + ", " + meses + " meses) ---");
            System.out.println("Aluguel Base Mensal: " + currencyFormatter.format(calc.valorMensalBase()));
            System.out.println("Taxas Mensais (Condom. + Manut.): " + currencyFormatter.format(calc.taxasMensais()));
            System.out.println("Subtotal (Aluguel + Taxas): " + currencyFormatter.format(calc.subTotalAluguel()));
            // --- Texto corrigido sem acento ---
            System.out.printf("Desconto Longo Prazo: %.1f%% (%s)\n", 
                (calc.percentualDesconto() * 100), 
                currencyFormatter.format(calc.valorDesconto()));
            // --- Texto corrigido sem acento ---
            System.out.println("Valor Caucao (Taxa unica): " + currencyFormatter.format(calc.valorCaucao()));
            System.out.println("----------------------------------------------");
            // --- Texto corrigido sem acento ---
            System.out.println("VALOR TOTAL (1o Pagto + Meses): " + currencyFormatter.format(calc.valorTotalPagamento()));
            if (calc.valorCaucao() == 0.0) {
                 // --- Texto corrigido sem acento ---
                 System.out.println("(Caucao nao incluida, pois o imovel ja consta como alugado)");
            }

        } else {
            // --- Texto corrigido sem acento ---
            System.out.println("Erro: Imovel nao encontrado.");
        }
        pressionarEnterParaContinuar(); 
    }

    private void listarTodosImoveis() {
        List<Imovel> lista = service.getTodosImoveis();
        exibirListaDeImoveis(lista, "Lista de TODOS os Imoveis");
        pressionarEnterParaContinuar(); 
    }

    private void listarImoveisAlugados() {
        List<Imovel> lista = service.getImoveisAlugados();
        exibirListaDeImoveis(lista, "Lista de Imoveis ALUGADOS");
        pressionarEnterParaContinuar(); 
    }

    private void deletarImovel() {
        System.out.println("--- Deletar Imovel ---");
        
        List<Imovel> todos = service.getTodosImoveis();
        boolean temImoveis = exibirListaDeImoveis(todos, "Todos os Imoveis Cadastrados");
        
        if (!temImoveis) {
            pressionarEnterParaContinuar();
            return;
        }
        
        System.out.println("---------------------------------");
        // --- Texto corrigido sem acento ---
        int id = lerInt("Digite o ID do imovel que deseja deletar");

        if (service.deletarImovel(id)) {
            System.out.println("Imovel (ID: " + id + ") deletado com sucesso.");
        } else {
            // --- Texto corrigido sem acento ---
            System.out.println("Erro: Imovel nao encontrado ou nao pode ser deletado (esta alugado).");
        }
        pressionarEnterParaContinuar(); 
    }
}