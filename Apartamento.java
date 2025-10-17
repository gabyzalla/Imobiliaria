// Importação da classe 'DateTimeFormatter' para formatar a data para 'DD/MM/AAAA'
import java.time.format.DateTimeFormatter;

// HERANÇA -> 'Apartamento' (filha) herda de 'Imovel' (pai)
public class Apartamento extends Imovel {

    private String numeroApartamento; // ENCAPSULAMENTO. Só esta classe pode acessar este atributo

    // CONSTRUTOR: inicializar o objeto new'Apartamento'
    public Apartamento(String endereco, String numeroPredio, String numeroApartamento, Proprietario proprietario,
                       double valorAluguelBase, double condominio, double taxaManutencao,
                       boolean permitePets, double valorCaucao) {

        // inicializa os atributos herdados de Imovel
        super(endereco, numeroPredio, proprietario, valorAluguelBase, condominio, taxaManutencao, permitePets, valorCaucao);

        // inicializa o atributo específico de Apartamento
        this.numeroApartamento = numeroApartamento;
    }

   // GETTER para 'numeroApartamento' (ENCAPSULAMENTO)
    public String getNumeroApartamento() {
        return numeroApartamento;
    }

    // Implementação do Polimorfismo (sobrescrita)
    @Override
    public String verificarDisponibilidade() {

        // Formata a string base com as informações do apartamento
        String infoBase = String.format("O apartamento de numero %s (Predio em %s, %s)", 
                                        getNumeroApartamento(), getEndereco(), getNumero());

        // Verifica se está alugado e retorna a mensagem apropriada
        if (estaAlugado()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return String.format("%s esta alugado. Disponivel a partir de %s.", 
                                 infoBase, getDataDisponibilidade().format(formatter));
        } else {
            return String.format("%s esta disponivel.", infoBase);
        }
    }
}