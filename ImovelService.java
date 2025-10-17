import java.util.List; // Importação para usar 'List'
import java.util.ArrayList; // Importação para usar 'ArrayList'
import java.util.Optional; // Importação para usar 'Optional'
import java.util.stream.Collectors; // Importação para usar 'Collectors'

// Serviço para gerenciar os imóveis
public class ImovelService {

    // Lista interna para armazenar os imóveis
    private final List<Imovel> imoveis = new ArrayList<>();
    
    // Atributo que controla a geração de IDs únicos
    private int proximoId = 1;

    // MÉTODO: Busca um imóvel pelo ID
    public Optional<Imovel> buscarPorId(int id) {
        return imoveis.stream()
                .filter(imovel -> imovel.getId() == id)
                .findFirst();
    }
    
    // MÉTODO: Busca um imóvel pelo endereço e número
    private Optional<Imovel> buscarPorEnderecoENumero(String endereco, String numero) {
        String endBusca = endereco.trim().toUpperCase();
        String numBusca = numero.trim().toUpperCase();

        // Busca o imóvel na lista
        return imoveis.stream()
                .filter(imovel -> imovel.getEndereco().trim().toUpperCase().equals(endBusca) &&
                                  imovel.getNumero().trim().toUpperCase().equals(numBusca))
                .findFirst();
    }

    // Método de Lógica de Negócio (Cadastrar)
    public boolean cadastrarImovel(Imovel imovel) {
        Optional<Imovel> existente = buscarPorEnderecoENumero(imovel.getEndereco(), imovel.getNumero());
        
        // Se já existe um imóvel com o mesmo endereço e número, não cadastra
        if (existente.isPresent()) {
            return false; 
        }
        
        // Atribui um ID único ao imóvel
        imovel.setId(this.proximoId);
        this.proximoId++;

        // Adiciona o imóvel à lista
        imoveis.add(imovel);
        return true;
    }

    // MÉTODO: Deleta um imóvel pelo ID
    public boolean deletarImovel(int id) {
        Optional<Imovel> imovelOpt = buscarPorId(id);
        if (imovelOpt.isEmpty()) {
            return false; // Não achou
        }

        // Verifica se o imóvel está alugado
        if (imovelOpt.get().estaAlugado()) {
            return false; // Não pode deletar imóvel alugado
        }
        
        // Remove o imóvel da lista
        imoveis.remove(imovelOpt.get());
        return true;
    }

    // MÉTODO: Atualiza um imóvel pelo ID
    public boolean alugarImovel(int id, Inquilino inquilino, int mesesContrato) {
        Optional<Imovel> imovelOpt = buscarPorId(id);
        
        // Verifica se o imóvel existe
        if (imovelOpt.isEmpty()) {
            return false; // Imóvel não existe
        }

        // Tenta alugar o imóvel
        Imovel imovel = imovelOpt.get();
        return imovel.alugar(inquilino, mesesContrato);
    }

    // MÉTODO: Atualiza um imóvel pelo ID
    public boolean disponibilizarImovel(int id) {
        Optional<Imovel> imovelOpt = buscarPorId(id);

        // Verifica se o imóvel existe
        if (imovelOpt.isEmpty()) {
            return false; // Imóvel não existe
        }
        
        // Disponibiliza o imóvel
        Imovel imovel = imovelOpt.get();
        if (!imovel.estaAlugado()) {
            return false; // Já estava disponível
        }

        // Disponibiliza o imóvel
        imovel.disponibilizar();
        return true;
    }

    // MÉTODO: Atualiza um imóvel pelo ID
    public Optional<CalculaAluguel> calcularAluguel(int id, int meses) {
        Optional<Imovel> imovelOpt = buscarPorId(id);
        
        // Verifica se o imóvel existe
        if (imovelOpt.isPresent()) {
            return Optional.of(imovelOpt.get().calcularAluguel(meses));
        }
        return Optional.empty();
    }
    
    // MÉTODO: Retorna todos os imóveis
    public List<Imovel> getTodosImoveis() {
        return imoveis;
    }

    // MÉTODO: Lista apenas os imóveis alugados
    public List<Imovel> getImoveisAlugados() {
        return imoveis.stream()
                .filter(Imovel::estaAlugado)
                .collect(Collectors.toList());
    }
    
    // MÉTODO: Lista apenas os imóveis disponíveis
    public List<Imovel> getImoveisDisponiveis() {
         return imoveis.stream()
                .filter(imovel -> !imovel.estaAlugado())
                .collect(Collectors.toList());
    }
}