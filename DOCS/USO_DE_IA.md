# Uso de Inteligência Artificial

## 1. Contexto

Durante o desenvolvimento do **Beta — Gestão de Viagens e Reservas**, a Inteligência Artificial foi utilizada como ferramenta de apoio técnico, pesquisa e aprendizado.

Seu uso esteve concentrado em situações nas quais a equipe precisava compreender conceitos, pesquisar possibilidades de implementação ou esclarecer dúvidas que surgiram durante o desenvolvimento. A ferramenta foi utilizada de forma complementar ao conhecimento adquirido em aula, à documentação das tecnologias e aos testes realizados pela própria equipe.

## 2. Aplicações no projeto

A IA foi utilizada principalmente nas seguintes atividades:

- Pesquisa e esclarecimento de conceitos de **Kotlin e Jetpack Compose**;
- Apoio na compreensão da organização das entidades do sistema;
- Consulta sobre formas de implementar determinadas funcionalidades;
- Auxílio na identificação e compreensão de erros encontrados durante o desenvolvimento;
- Pesquisa de alternativas para organização de componentes da interface;
- Apoio na revisão de trechos de código e documentação.

Essas consultas ocorreram de acordo com as necessidades encontradas durante o desenvolvimento, e não como uma etapa de geração integral do projeto.

## 3. Entidades do sistema

A IA foi utilizada como apoio na etapa de modelagem e implementação das entidades necessárias ao aplicativo.

A partir dos requisitos definidos para o **Beta**, a equipe trabalhou com entidades relacionadas às principais informações do sistema, como:

- `Viagem`;
- `Onibus`;
- `Passageiro`;
- `Reserva`;
- `Pagamento`.

As consultas à IA ajudaram a equipe a compreender como estruturar essas informações no código e como relacioná-las às funcionalidades do aplicativo.

A definição dos dados necessários partiu dos requisitos do projeto e do problema que o aplicativo deveria solucionar. As sugestões obtidas foram analisadas e ajustadas pela equipe antes de serem utilizadas.

## 4. Apoio ao desenvolvimento

Durante a implementação, a IA também foi utilizada para esclarecer dúvidas relacionadas aos recursos utilizados no aplicativo, incluindo componentes do Jetpack Compose, listas, formulários, diálogos, menus, estados da interface e validações.

Esse apoio foi especialmente útil em situações nas quais a equipe precisava entender por que determinada implementação funcionava, como adaptá-la ao projeto ou como corrigir um problema encontrado durante o desenvolvimento.

A utilização da ferramenta esteve relacionada principalmente à compreensão e resolução de questões técnicas.

## 5. Processo de utilização

O uso da IA seguiu um processo de consulta, análise e adaptação:

1. A equipe identificava uma dúvida ou dificuldade durante o desenvolvimento;
2. A ferramenta era consultada para obter uma explicação ou possíveis soluções;
3. A equipe analisava a resposta e verificava sua adequação ao projeto;
4. O código ou a solução era adaptado às necessidades do aplicativo;
5. A implementação era testada para verificar seu funcionamento.

Esse processo permitiu utilizar a IA como recurso de apoio ao aprendizado e à resolução de problemas, mantendo a equipe envolvida nas decisões e na implementação.

## 6. Responsabilidade pelo projeto

As decisões relacionadas ao **problema, escopo, funcionalidades e regras de funcionamento do Beta** foram definidas pela equipe com base nas necessidades identificadas para a administradora da VaideBeta.

A IA não determinou quais funcionalidades deveriam existir no aplicativo. Sua utilização ocorreu principalmente no âmbito técnico, auxiliando a equipe a pesquisar, compreender e implementar aquilo que já havia sido definido como necessário para o projeto.

A equipe permaneceu responsável pela implementação, adaptação, testes e validação das soluções utilizadas.

## 7. Considerações finais

A Inteligência Artificial foi utilizada no projeto como uma ferramenta complementar de **pesquisa, aprendizado e apoio técnico**.

Seu uso contribuiu para reduzir dificuldades encontradas durante o desenvolvimento e ampliar a compreensão da equipe sobre as tecnologias utilizadas. As soluções adotadas no aplicativo foram avaliadas e adaptadas de acordo com os requisitos e objetivos definidos para o projeto.

Assim, o uso da IA fez parte do processo de desenvolvimento como um recurso de suporte, juntamente com as aulas, pesquisas, documentação técnica, testes e conhecimento desenvolvido pela própria equipe.

---

# 8. Registros individuais de utilização da IA

Nesta seção, cada integrante deverá registrar como utilizou a Inteligência Artificial durante sua participação no desenvolvimento do projeto.

Os registros devem apresentar as consultas realizadas, os prompts utilizados e as alterações feitas a partir das respostas recebidas.

## 8.1. Ana Beatrys

**Funcionalidade desenvolvida:** Tela de listagem de viagens.

**Ferramenta utilizada:** ChatGPT e Claude.

### Prompt utilizado

Como as orientações ocorreram em diferentes mensagens, o texto abaixo representa uma síntese da solicitação realizada:

> Ajude-me a desenvolver a tela de listagem de viagens do projeto Beta Turismo em Jetpack Compose. A tela deve consumir os dados do ViagemDao por meio de um ViewModel e apresentar os quatro estados da interface: carregamento, sucesso, vazio e erro. Considere a estrutura e os arquivos já existentes no projeto.

### Resposta e sugestões da IA

A IA auxiliou na análise da estrutura existente e na compreensão da comunicação entre as camadas do aplicativo:

- `ViagemDao`: responsável pelas consultas ao banco de dados;
- `ViagemRepository`: responsável por encaminhar as operações do DAO;
- `ViagemViewModel`: responsável por consultar os dados e controlar os estados da interface;
- `UiState`: responsável por representar os estados de carregamento, sucesso, vazio e erro;
- `MainActivity`: responsável por observar os estados e apresentar as informações na interface.

Também foi utilizado `StateFlow` para disponibilizar os estados ao Compose.

### Alterações realizadas

As sugestões foram analisadas considerando os arquivos e métodos já existentes no projeto. Foram conferidos os nomes das propriedades, as consultas do DAO, a comunicação entre Repository e ViewModel e a utilização dos quatro estados.

As orientações foram adaptadas à estrutura existente, evitando duplicação de funcionalidades e criação de componentes desnecessários.

### Validação

A implementação ainda precisa passar pela compilação e pelos testes no Android Studio para que seu funcionamento seja confirmado.

---

 ## 8.2. Laryssa Domingos

**Funcionalidade desenvolvida:** Implementação e ajustes relacionados à tela de pagamentos e organização das strings do aplicativo.

**Ferramentas de IA utilizadas:** ChatGPT e Gemini.

### Prompt utilizado

Como as orientações ocorreram em diferentes mensagens, o texto abaixo representa uma síntese das solicitações realizadas:

> Ajude-me a compreender e desenvolver o arquivo Pagamentos.kt utilizando Kotlin e Jetpack Compose. Explique como organizar os componentes da tela de pagamentos e como utilizar as strings do aplicativo, respeitando a estrutura já existente no projeto.

### Resposta e sugestões da IA

As ferramentas de IA auxiliaram na compreensão e organização do código, oferecendo orientações sobre:

- Estruturação dos componentes da tela de pagamentos;
- Utilização de Kotlin e Jetpack Compose;
- Organização e utilização das strings do aplicativo;
- Identificação e correção de possíveis erros no código;
- Adaptação dos elementos da interface às necessidades do projeto.

### Alterações realizadas

As sugestões foram analisadas e utilizadas como apoio nos ajustes do arquivo `Pagamentos.kt` e na organização das strings. As orientações foram adaptadas de acordo com a estrutura e os requisitos do aplicativo Beta Turismo.

### Validação

O código foi analisado durante o desenvolvimento, considerando sua integração com os demais arquivos e funcionalidades do aplicativo.

## 8.3. Alexsandro Soares

### Funcionalidade desenvolvida: Gerenciamento de ônibus com integração ao banco de dados Room e organização em camadas.

### Ferramenta de IA: ChatGPT (OpenAI).

### Pastas e arquivos envolvidos

- model/ – Onibus.kt: define os dados do ônibus.
- dao/ – OnibusDao.kt: realiza cadastro, consulta, atualização e exclusão.
- repository/ – OnibusRepository.kt: conecta o DAO ao ViewModel.
- viewmodel/ – OnibusViewModel.kt: controla os dados, operações e estados da tela.
- data/ – AppDatabase.kt: disponibiliza o banco de dados e o DAO.

### Prompt utilizado

"Analise a estrutura do meu projeto Android em Kotlin e me ajude a implementar o gerenciamento de ônibus utilizando Room, verificando o que já existe e evitando duplicação de código."

### Resposta e sugestões da IA

A IA orientou a integração entre DAO, Repository e ViewModel, utilizando Room, corrotinas, StateFlow e UiState, além de indicar a conexão com a interface em Jetpack Compose.

### Alterações realizadas

Foram organizadas as operações de cadastro, consulta, atualização e exclusão de ônibus, integrando as camadas do sistema.

### Validação

Os arquivos foram analisados e apresentaram a estrutura esperada. A compilação, os testes no banco de dados e a validação da tela ainda precisam ser realizados no Android Studio.

---

## 8.4. Integrante 4

**Nome:** [Preencher]

**Funcionalidade ou atividade desenvolvida:** [Descrever]

**Ferramenta de IA utilizada:** [Informar]

### Prompt utilizado

[Colar o prompt enviado à ferramenta de IA.]

### Resposta e sugestões da IA

[Descrever brevemente as orientações ou soluções apresentadas pela ferramenta.]

### Alterações realizadas

[Explicar o que foi aproveitado, modificado ou descartado na resposta da IA.]

### Validação

[Informar se o código ou a solução foi testado e qual foi o resultado.]

---

## 8.5. Integrante 5

**Nome:** [Preencher]

**Funcionalidade ou atividade desenvolvida:** [Descrever]

**Ferramenta de IA utilizada:** [Informar]

### Prompt utilizado

[Colar o prompt enviado à ferramenta de IA.]

### Resposta e sugestões da IA

[Descrever brevemente as orientações ou soluções apresentadas pela ferramenta.]

### Alterações realizadas

[Explicar o que foi aproveitado, modificado ou descartado na resposta da IA.]

### Validação

[Informar se o código ou a solução foi testado e qual foi o resultado.]
