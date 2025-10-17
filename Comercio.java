//Importação para formatar a data para 'DD/MM/AAAA'
import java.time.format.DateTimeFormatter;

// HERANÇA -> 'Comercio' (filha) herda de 'Imovel' (pai)
public class Comercio extends Imovel {

    // Atributo específico de 'Comercio'
    private String tipoNegocioPermitido; 

    // CONSTRUTOR: inicializar o objeto new'Comercio'
    public Comercio(String endereco, String numero, Proprietario proprietario,
                    double valorAluguelBase, double condominio, double taxaManutencao,
                    boolean permitePets, double valorCaucao, String tipoNegocioPermitido) {

        // inicializa os atributos herdados de Imovel
        super(endereco, numero, proprietario, valorAluguelBase, condominio, taxaManutencao, permitePets, valorCaucao);

        // inicializa o atributo específico de Comercio
        this.tipoNegocioPermitido = tipoNegocioPermitido;
    }

    // GETTER para 'tipoNegocioPermitido' (ENCAPSULAMENTO)
    public String getTipoNegocioPermitido() {
        return tipoNegocioPermitido;
    }

    // Implementação do Polimorfismo (sobrescrita)
    @Override
    public String verificarDisponibilidade() {
        String infoBase = String.format("O ponto comercial (tipo: %s) em %s, %s", 
                                        getTipoNegocioPermitido(), getEndereco(), getNumero());
        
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