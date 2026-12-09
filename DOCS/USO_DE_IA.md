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

## 8.4. Julia Allana

**Funcionalidades e atividades desenvolvidas:** Organização da estrutura do projeto, implementação e ajustes relacionados às entidades do banco de dados, integração das camadas DAO, Repository e Data, correção de erros, configuração visual e identidade do aplicativo Beta.

**Ferramenta de IA utilizada:** ChatGPT (OpenAI).

### Prompts utilizados

Durante o desenvolvimento, foram realizadas consultas em diferentes etapas. Abaixo estão os principais prompts, organizados de acordo com as atividades realizadas:

**1. Análise e organização do projeto**

> Analise a estrutura do meu projeto Beta em Kotlin no Android Studio e me ajude a entender o que precisa ser feito de acordo com o PRD. Verifique os arquivos existentes, as entidades e a organização das pastas, sem modificar partes que já estão corretas.

**2. Modelagem das entidades e relacionamentos**

> Me ajude a organizar as entidades do projeto Beta, considerando Passageiro, Viagem, Ônibus, Reserva e Pagamento. Explique como essas entidades devem se relacionar e como representar essas relações utilizando Room no Kotlin.

**3. Correção da entidade Reserva**

> Analise o arquivo reserva.kt e faça os ajustes necessários para que a entidade Reserva tenha os relacionamentos corretos com Passageiro, Viagem e Ônibus, utilizando @Entity, chaves estrangeiras e índices. Verifique também se o childColumns da chave estrangeira de Viagem está apontando para viagemId.

**4. Implementação das camadas do banco de dados**

> Me ajude a organizar os arquivos DAO, Repository e Data do projeto Beta utilizando Room. Quero que as operações do banco de dados estejam integradas corretamente e que o código respeite a estrutura que já existe no projeto.

**5. Implementação dos estados da interface**

> Me ajude a implementar e compreender os estados da tela do aplicativo utilizando Kotlin. Preciso trabalhar com os estados Carregando, Vazio, Erro e Sucesso, considerando a comunicação entre ViewModel, Repository e DAO.

**6. Correção de erros no Android Studio**

> Analise o erro que apareceu no Android Studio e me explique como corrigir. Quero que você considere as versões e configurações que já estão no meu projeto, sem adicionar dependências desnecessárias ou modificar arquivos que não precisam ser alterados.

**7. Configuração do Gradle e Kotlin**

> Me ajude a corrigir os erros de configuração do Gradle no projeto Beta. Verifique os plugins, o KSP, a versão do Java e o jvmTarget, mantendo a compatibilidade com as versões utilizadas no projeto.

**8. Organização das strings**

> Analise o arquivo strings.xml e me ajude a corrigir sua estrutura, garantindo que todas as strings estejam dentro da tag resources e que o XML esteja organizado corretamente.

**9. Identidade visual e cores**

> Me ajude a configurar as cores do aplicativo Beta no arquivo Color.kt e a ajustar o Theme.kt para utilizar as cores da identidade visual do projeto, mantendo a possibilidade de tema claro e escuro.

**10. Criação e configuração do ícone**

> Me ajude a criar um ícone para o aplicativo Beta nas dimensões 512x512 e a configurar os arquivos ic_launcher.xml e ic_launcher_round.xml para utilizar a nova imagem, sem prejudicar a estrutura original do projeto.

**11. Organização dos arquivos e pastas**

> Me oriente a organizar os arquivos do projeto no Android Studio, incluindo a criação da pasta loja na raiz do projeto e a inclusão do arquivo icone-512.png no local correto.

### Respostas e sugestões da IA

A IA auxiliou na compreensão da arquitetura do aplicativo e na identificação dos ajustes necessários para integrar as diferentes partes do sistema.

Entre as principais orientações recebidas, destacam-se:

- Utilização do Room para persistência local dos dados;
- Organização das entidades e de seus relacionamentos por meio de chaves estrangeiras e índices;
- Separação das responsabilidades entre DAO, Repository, Data e ViewModel;
- Organização dos estados da interface;
- Correção de configurações do Gradle, Kotlin e KSP;
- Ajustes na estrutura do arquivo strings.xml;
- Configuração das cores e do tema do aplicativo;
- Orientações para criação e configuração do ícone do Beta.

### Alterações realizadas

Com base nas orientações, foram realizadas análises, correções e modificações em diferentes arquivos do projeto, principalmente:

- Organização e ajustes nas entidades do pacote `model`;
- Correções relacionadas à entidade `Reserva`;
- Ajustes nos arquivos DAO;
- Organização do Repository e da camada Data;
- Alterações no arquivo `strings.xml`;
- Configuração das cores em `Color.kt`;
- Ajustes no `Theme.kt`;
- Criação e inclusão do ícone do aplicativo na pasta `loja`;
- Correções e verificações nas configurações do projeto Android.

As sugestões foram adaptadas à estrutura existente e às orientações do professor. As partes que estavam sendo desenvolvidas por outros integrantes foram preservadas para evitar conflitos entre as alterações e os commits da equipe.

### Validação

Durante o desenvolvimento, foram realizadas verificações no Android Studio e uma compilação apresentou o resultado **BUILD SUCCESSFUL**. Posteriormente, surgiram novos problemas relacionados à configuração da JVM do Gradle e à propriedade `jvmTarget`, que precisaram de ajustes.

Por isso, a validação final depende da conclusão dessas correções, de uma nova compilação e dos testes de funcionamento do aplicativo.
## 8.5. Cauane Victória

**Funcionalidades e atividades desenvolvidas:** Análise das funcionalidades pendentes do aplicativo, organização e correção das configurações Gradle, integração do tema visual `BETATheme` à `MainActivity` e documentação das intervenções técnicas realizadas durante o desenvolvimento.

**Ferramentas de IA utilizadas:** Assistente de IA integrado ao VS Code, ChatGPT (OpenAI) e Claude (Anthropic).

### Prompts utilizados

Durante o desenvolvimento, foram realizadas consultas em diferentes etapas. Abaixo estão as principais solicitações, organizadas de acordo com as atividades realizadas:

**1. Análise das funcionalidades pendentes**

> Analise a estrutura atual do aplicativo Beta e compare os arquivos existentes com os requisitos definidos para o projeto. Identifique funcionalidades que ainda precisam ser implementadas, possíveis integrações pendentes e inconsistências entre os arquivos, indicando os pontos que precisam de atenção.

**2. Organização e correção das configurações Gradle**

> Analise os arquivos Gradle do projeto Android e me ajude a organizar suas configurações para permitir a compilação e execução do aplicativo no Android Studio. Verifique os plugins, as versões das dependências, o catálogo de versões, as configurações do Kotlin e do ambiente de compilação. Identifique possíveis duplicações e incompatibilidades, preservando as configurações que já estão corretas.

**3. Integração do tema visual na MainActivity**

> Analise a MainActivity do projeto Beta e me ajude a integrar o tema visual `BETATheme`, que já foi configurado pela equipe. Substitua a utilização direta de `MaterialTheme` pela chamada correta do tema do aplicativo, realizando os imports necessários e preservando as demais funcionalidades e implementações existentes.

**4. Documentação das intervenções realizadas**

> Organize o registro das atividades realizadas com o auxílio da Inteligência Artificial durante o desenvolvimento do aplicativo. Descreva as orientações recebidas sobre análise do projeto, configuração do Gradle, integração do tema visual e correção de erros, utilizando uma linguagem formal e deixando claro que as decisões e a validação final permaneceram sob responsabilidade da equipe.

**5. Correção das funções de estado da MainActivity**

> Analise o arquivo MainActivity.kt e identifique o motivo de um erro relacionado à inferência de tipos nas funções EstadoCarregando, EstadoVazio e EstadoErro. Remova apenas os parâmetros genéricos <T> dessas funções, mantendo o conteúdo visual e as demais partes do arquivo sem alterações. Após a correção, verifique se o arquivo compila sem erros.

### Respostas e sugestões da IA

As ferramentas de Inteligência Artificial auxiliaram na análise da estrutura do projeto e na compreensão de problemas encontrados durante o desenvolvimento.

Entre as principais orientações recebidas, destacam-se:

- Verificação dos requisitos do aplicativo em comparação com os arquivos já implementados;
- Identificação de funcionalidades e integrações que ainda precisavam ser verificadas;
- Organização dos arquivos Gradle e análise das configurações dos plugins e das dependências;
- Verificação de possíveis incompatibilidades entre as versões do Gradle, Kotlin e Java;
- Orientações para integrar o `BETATheme` à `MainActivity`, respeitando a estrutura visual definida pela equipe;
- Análise de erros apresentados pelo Android Studio e sugestões para sua correção;
- Auxílio na organização da documentação sobre o uso da Inteligência Artificial no projeto;
- Identificação de parâmetros genéricos desnecessários nas funções auxiliares de estado da `MainActivity`;
- Orientação para corrigir `EstadoCarregando`, `EstadoVazio` e `EstadoErro`, removendo apenas o tipo `<T>` que não era utilizado.

### Alterações realizadas

Com base nas orientações recebidas, foram realizadas análises e ajustes na configuração do projeto, principalmente nos arquivos relacionados ao Gradle e à integração do tema visual.

Também foram revisadas as configurações necessárias para o ambiente Android, buscando manter a compatibilidade entre os plugins, as dependências e as versões utilizadas. Na `MainActivity`, foi trabalhada a integração do `BETATheme`, substituindo a configuração direta de `MaterialTheme` e preservando as demais funcionalidades existentes.

Além disso, as solicitações e intervenções realizadas com o auxílio das ferramentas de IA foram organizadas para compor a documentação do projeto. As sugestões foram avaliadas de acordo com a estrutura existente, evitando alterações desnecessárias em arquivos desenvolvidos por outros integrantes.

Na `MainActivity`, foram verificadas as funções auxiliares `EstadoCarregando`, `EstadoVazio` e `EstadoErro`. Essas funções foram confirmadas sem os parâmetros genéricos desnecessários, mantendo a implementação visual original.

### Validação

Durante o desenvolvimento, as alterações foram revisadas no Android Studio e os problemas apresentados durante a configuração do ambiente foram analisados. Algumas configurações precisaram de ajustes adicionais, especialmente em relação à compatibilidade entre o Gradle, o Kotlin e a JVM.

A integração do tema e as demais modificações também foram consideradas em relação à estrutura já existente no aplicativo.

As funções auxiliares da `MainActivity` foram verificadas no próprio arquivo e não apresentaram erros no editor. A compilação do projeto por meio da tarefa `assembleDebug` também foi executada sem mensagens de erro após a correção dos parâmetros genéricos. A validação final do funcionamento completo ainda depende da execução e dos testes no dispositivo ou emulador.
