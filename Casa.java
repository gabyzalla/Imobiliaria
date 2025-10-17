//Importação para formatar a data para 'DD/MM/AAAA'
import java.time.format.DateTimeFormatter;

// HERANÇA -> 'Casa' (filha) herda de 'Imovel' (pai)
public class Casa extends Imovel {

    // CONSTRUTOR: inicializar o objeto new'Casa'
    public Casa(String endereco, String numero, Proprietario proprietario,
                double valorAluguelBase, double condominio, double taxaManutencao,
                boolean permitePets, double valorCaucao) {
        
        // inicializa os atributos herdados de Imovel
        super(endereco, numero, proprietario, valorAluguelBase, condominio, taxaManutencao, permitePets, valorCaucao);
    }

    // Implementação do Polimorfismo (sobrescrita)
    @Override
    public String verificarDisponibilidade() {
        // Formata a string base com as informações da casa
        String infoBase = String.format("A casa em %s, %s", getEndereco(), getNumero());

        // Verifica se está alugado e retorna a mensagem apropriada
        if (estaAlugado()) {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
            return String.format("%s esta alugada. Disponivel a partir de %s.", 
                                 infoBase, getDataDisponibilidade().format(formatter));
        } else {
            return String.format("%s esta disponivel.", infoBase);
        }
    }
}