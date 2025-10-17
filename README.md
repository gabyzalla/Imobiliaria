# Projeto Corretora Imobiliária

Este é um projeto simples em Java desenvolvido como parte de um desafio técnico, focado em aplicar os conceitos fundamentais da Programação Orientada a Objetos (POO). O sistema simula, via console, o gerenciamento básico de aluguel de imóveis (casas, apartamentos e comércios).

## Objetivo

O objetivo principal foi criar um sistema de console funcional que demonstrasse o entendimento e a aplicação dos pilares da POO:
* **Herança:** Utilizada na relação entre a superclasse abstrata `Imovel` e suas subclasses concretas (`Casa`, `Apartamento`, `Comercio`).
* **Polimorfismo:** Aplicado na sobrescrita do método `verificarDisponibilidade()`, que exibe informações diferentes para cada tipo de imóvel.
* **Encapsulamento:** Utilizado através de atributos `private` e `protected`, com acesso controlado por métodos `getters` e `setters`.
* **Composição:** Demonstrada pela relação "tem um" entre `Imovel` e as classes `Proprietario` e `Inquilino`.

##  Funcionalidades Implementadas

* **Cadastro de Imóveis:** Permite cadastrar Casas, Apartamentos e Pontos Comerciais, incluindo detalhes como endereço, proprietário, valor do aluguel mensal, taxas (condomínio, manutenção), caução e se permite pets.
* **Identificação Única:** Cada imóvel cadastrado recebe um ID numérico único para fácil gerenciamento.
* **Aluguel de Imóveis:** Permite alugar um imóvel disponível para um inquilino, especificando o tempo de contrato. Exibe um resumo do contrato (inquilino, período, data de término, valores) após o aluguel.
* **Disponibilização de Imóveis:** Permite marcar um imóvel alugado como disponível novamente (simulando o fim de um contrato).
* **Cálculo de Aluguel:** Calcula o valor total projetado do aluguel para um determinado período, incluindo taxas, caução (se aplicável) e descontos por longo prazo (1, 2 ou 3+ anos).
* **Listagem de Imóveis:**
    * Lista todos os imóveis cadastrados com seus detalhes.
    * Lista apenas os imóveis que estão atualmente alugados.
    * Lista apenas os imóveis disponíveis para alugar (usado nas funções de aluguel).
* **Deleção de Imóveis:** Permite deletar um imóvel (desde que não esteja alugado).
* **Previsão de Disponibilidade:** Calcula e exibe a data em que um imóvel alugado ficará disponível novamente.
* **Interface de Console:** Interação com o usuário através de um menu de texto simples e intuitivo, com pausas para leitura das mensagens.

## Tecnologias Utilizadas

* **Java:** Linguagem de programação principal. 
* **Programação Orientada a Objetos (POO).

## Estrutura do Projeto (Simplificada)

Todos os arquivos `.java` estão localizados na mesma pasta (pacote padrão):

* `Imovel.java`: Classe abstrata base para todos os imóveis.
* `Casa.java`, `Apartamento.java`, `Comercio.java`: Subclasses concretas de `Imovel`.
* `Proprietario.java`, `Inquilino.java`: Classes usadas na composição.
* `ImovelService.java`: Classe responsável pela lógica de negócio e gerenciamento da lista de imóveis (atua como repositório em memória).
* `MenuImobiliaria.java`: Classe responsável pela interface com o usuário (menu do console).
* `CalculaAluguel.java`: `record` (DTO) usado para transportar os dados do cálculo de aluguel.
* `Main.java`: Ponto de entrada da aplicação, responsável por inicializar e conectar as classes.

## Observações

* **Persistência de Dados:** Este projeto utiliza uma `ArrayList` em memória para armazenar os imóveis. Isso significa que **todos os dados cadastrados são perdidos** quando o programa é fechado.
* **Foco nos Conceitos:** O projeto prioriza a demonstração clara dos conceitos de POO em detrimento de funcionalidades avançadas ou tratamento de erros exaustivo.

## Pontos de Melhoria (Próximos Passos)

Embora o projeto cumpra os requisitos básicos do desafio focando nos pilares da POO, existem várias oportunidades para evoluí-lo seguindo práticas de desenvolvimento mais robustas:

* **Aplicação dos Princípios SOLID:**
    * **SRP (Princípio da Responsabilidade Única):** Separar a classe `ImovelService` em duas: uma `ImovelService` focada apenas nas regras de negócio e uma `ImovelRepository` dedicada ao acesso e armazenamento dos dados (atualmente, `ImovelService` faz as duas coisas).
    * **DIP (Princípio da Inversão de Dependência):** Introduzir interfaces (como `ImovelRepository`) para que as classes de serviço dependam de abstrações, não de implementações concretas. Isso facilitaria a troca da forma de armazenamento (ex: de memória para banco de dados) e melhoraria a testabilidade.
    * **Organização em Pacotes:** Estruturar o código em pacotes (`model`, `service`, `repository`, `ui`) para melhorar a organização, clareza e manutenção do projeto, alinhado com o SRP.
* **Tratamento de Erros Mais Robusto:** Adicionar validações mais detalhadas para as entradas do usuário (ex: formato de CPF, telefone, valores numéricos negativos).
* **Testes Unitários:** Implementar testes automatizados para garantir a corretude das regras de negócio na classe `ImovelService`.
