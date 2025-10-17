// Sem 'package'

// Importação para manipular datas
import java.time.LocalDate; 

// Classe abstrata (Superclasse) 'Imovel' que serve como base para outros tipos de imóveis
public abstract class Imovel {

    // ENCAPSULAMENTO:Atributo ID para identificar cada imóvel. Só esta classe tem acesso.
    private int id; 
    
    // Encapsulamento que permite acesso direto das classes-filhas.
    protected String endereco;
    protected String numero;
    protected boolean alugado;

    // Relações com outras classes. 'Imovel' "tem um" Proprietario.
    private Proprietario proprietario;
    private Inquilino inquilino; 

    // Atributos específicos de 'Imovel'
    private double valorAluguelBase;
    private double condominio;
    private double taxaManutencao;
    private boolean permitePets;
    private double valorCaucao;
    private LocalDate dataDisponibilidade; 

    // CONSTRUTOR: inicializar o objeto new'Imovel'
    public Imovel(String endereco, String numero, Proprietario proprietario,
                  double valorAluguelBase, double condominio, double taxaManutencao,
                  boolean permitePets, double valorCaucao) {

       
        // inicializa os atributos da classe Imovel. Atribuição de atributo de instância.
        this.endereco = endereco;
        this.numero = numero;
        this.proprietario = proprietario;
        this.valorAluguelBase = valorAluguelBase;
        this.condominio = condominio;
        this.taxaManutencao = taxaManutencao;
        this.permitePets = permitePets;
        this.valorCaucao = valorCaucao;
        
        // Inicializa o estado do imóvel como disponível
        this.alugado = false;
        this.inquilino = null;
        this.dataDisponibilidade = LocalDate.now(); 
    }

    // MÉTODO ABSTRATO: Cada tipo de imóvel implementa sua própria versão
    public abstract String verificarDisponibilidade();

    // MÉTODO: Calcula o valor total do aluguel com base no número de meses
    public CalculaAluguel calcularAluguel(int meses) {
        double valorMensalTotal = this.valorAluguelBase + this.condominio + this.taxaManutencao;
        double subTotalAluguel = valorMensalTotal * meses;

        // Aplica descontos progressivos para contratos mais longos
        double percentualDesconto = 0.0;
        if (meses >= 36) { percentualDesconto = 0.10; }
        else if (meses >= 24) { percentualDesconto = 0.05; }
        else if (meses >= 12) { percentualDesconto = 0.02; }

        // Cálculo do valor do desconto
        double valorDesconto = subTotalAluguel * percentualDesconto;
        
        // Se o imóvel já está alugado, não cobra caução
        double valorCaucaoFinal = this.alugado ? 0.0 : this.valorCaucao;

        // Cálculo do valor total a pagar
        double valorTotal = (subTotalAluguel - valorDesconto) + valorCaucaoFinal;

        // Retorna um objeto com todos os detalhes do cálculo
        return new CalculaAluguel(
            valorAluguelBase,
            condominio + taxaManutencao,
            meses,
            subTotalAluguel,
            percentualDesconto,
            valorDesconto,
            valorCaucaoFinal,
            valorTotal
        );
    }

    // MÉTODO: Aluga o imóvel para um inquilino por um número específico de meses
    public boolean alugar(Inquilino inquilino, int mesesContrato) {
        if (this.alugado) {
            return false; 
        }
        this.alugado = true;
        this.inquilino = inquilino;
        this.dataDisponibilidade = LocalDate.now().plusMonths(mesesContrato);
        return true;
    }

    // MÉTODO: Disponibiliza o imóvel novamente
    public void disponibilizar() {
        this.alugado = false;
        this.inquilino = null;
        this.dataDisponibilidade = LocalDate.now();
    }

    // GETTER: Permite ler o 'private int id'. (Encapsulamento)
    public int getId() {
        return id;
    }

    // SETTER: Permite definir o 'private int id'. (Encapsulamento)
    public void setId(int id) {
        this.id = id;
    }

    // GETTER: Permite ler o 'private boolean alugado'
    public boolean estaAlugado() {
        return alugado;
    }

    // GETTER: Permite ler o 'private Proprietario proprietario'
    public String contatoProprietario() {
        return proprietario.getNome() + " - Tel: " + proprietario.getTelefone();
    }
    
    // Getters simples para os outros atributos 'private'
    public String getEndereco() { return endereco; }
    
    // --- CORREÇÃO AQUI ---
    // Estava 'getNmero()', mudei para 'getNumero()' (faltava o 'u')
    public String getNumero() { return numero; }
    // --- FIM DA CORREÇÃO ---

    public Proprietario getProprietario() { return proprietario; }
    public Inquilino getInquilino() { return inquilino; }
    public boolean isPermitePets() { return permitePets; }
    public LocalDate getDataDisponibilidade() { return dataDisponibilidade; }

    // GETTER para 'valorAluguelBase' (ENCAPSULAMENTO)
    public double getValorAluguelBase() {
        return valorAluguelBase;
    }

    // SETTER para 'valorAluguelBase' (ENCAPSULAMENTO)
    public boolean setValorAluguelBase(double novoValor) {
        // Só permite alterar se o imóvel não estiver alugado
        if (!this.alugado) {
            this.valorAluguelBase = novoValor;
            return true;
        }
        return false; 
    }
}