# Agendamento de Transferências

Sistema para criação e consulta de agendamentos de transferências financeiras.

A solução é composta por uma API REST desenvolvida com Spring Boot e uma aplicação web desenvolvida com Vue.js e TypeScript.

Este documento considera a seguinte estrutura na raiz do repositório:

```text
.
├── agendamentos-api/
└── agendamentos-web/
```

## Escopo funcional

A aplicação permite:

- criar um agendamento informando conta de origem, conta de destino, valor e data da transferência;
- calcular a tarifa conforme a antecedência da transferência;
- impedir agendamentos sem regra de tarifa aplicável;
- consultar o extrato de agendamentos;
- filtrar o extrato por contas e períodos;
- navegar pelo extrato de forma paginada;
- consultar as regras de tarifa por meio da API.

## Tecnologias

### Backend

- Java 11;
- Spring Boot 2.7.18;
- Spring Web;
- Spring Data JPA e Hibernate;
- H2 em memória;
- Bean Validation;
- MapStruct;
- Lombok;
- Springdoc OpenAPI;
- JUnit 5, Mockito e Spring Boot Test.

### Frontend

- Vue 3.5;
- Composition API;
- TypeScript;
- Vite 8;
- PrimeVue 5;
- Axios;
- ESLint e `vue-tsc`.

## Decisões arquiteturais

### Utilização do PrimeVue
A biblioteca de componentes PrimeVue oferece facilidade e simplicidade no desenvolvimento, permitindo utilizar componentes prontos e reaproveitáveis e aplicar temas de forma dinamica a aplicação, a escolha de utilização da biblioteca foi feita em consideração aos ganhos de qualidade e produtivade oferecidos.

### Backend organizado em camadas

O backend utiliza uma arquitetura em camadas, suficiente para o escopo da aplicação e mantendo responsabilidades bem definidas:

- `controller`: entrada HTTP, binding dos parâmetros e retorno das respostas;
- `controller/dto`: contratos de entrada e saída da API;
- `service`: regras de negócio e coordenação dos casos de uso;
- `repository`: acesso aos dados por meio do Spring Data JPA;
- `repository/entity`: representação das tabelas persistidas;
- `mapper`: conversão entre DTOs, entidades e objetos de serviço;
- `exception`: exceções específicas do domínio;
- `ApiExceptionHandler`: padronização das respostas de erro.

Essa separação evita que regras de negócio fiquem nos controllers ou dependam diretamente dos detalhes da persistência.

### Regras de tarifa parametrizadas

As faixas de tarifa ficam na tabela `transfer_fee_rule` e são carregadas inicialmente pelo `data.sql`. A aplicação não depende de condicionais fixos para cada faixa de dias.

No momento do agendamento, o backend:

1. calcula a quantidade de dias entre a data atual e a data da transferência;
2. busca a regra correspondente;
3. calcula `tarifa fixa + valor da transferência * percentual`;
4. arredonda o resultado para duas casas com `HALF_UP`;
5. persiste a tarifa junto ao agendamento.

O backend permanece como fonte de verdade do cálculo. O frontend consulta as regras apenas para apresentar a prévia e melhorar a experiência de preenchimento.

Esta escolha foi feita considerando ambientes onde realizar uma alteração no sistema pode não ser tão simples, caso as parametrizações fossem feitas via arquivo de configuração, isso poderia exigir uma mudança via GMUD, defender um deploy dentro de um comitê e realizar um deploy de madrugada, manter as regras no banco que podem ser alteradas via um script (ou até mesmo parametrizadas via tela), permite mudanças mais ágeis e deixa os dados disponíveis para rotinas como Stored Procedures que rodam direto no banco de dados, sem a necessidade de reiniciar a aplicação.

### Validação em duas camadas

O frontend valida os campos antes do envio e bloqueia o agendamento quando não há regra aplicável e o backend repete as validações por segurança, incluindo:

- contas com exatamente 10 dígitos;
- valor maior que zero;
- no máximo duas casas decimais;
- data atual ou futura;
- existência das contas;
- contas de origem e destino diferentes;
- existência de uma regra de tarifa.

### Frontend baseado em componentes e composables

Os componentes são responsáveis pela apresentação e interação da tela:

- `TransferDashboard`: página principal;
- `TransferScheduleDialog`: modal de criação;
- `TransferFilters`: filtros do extrato;
- `TransferTable`: tabela paginada.

As regras de estado e negócio ficam em composables:

- `useTransferSchedule`: formulário, validações, prévia da tarifa e criação do agendamento;
- `useTransferStatement`: consulta, filtros e paginação do extrato.

O acesso HTTP é centralizado em `transferService`. Após a criação de um agendamento, o extrato é consultado novamente sem recarregar a página.

### Paginação no backend

O extrato utiliza paginação no endpoint e no componente de tabela. Assim, a aplicação não precisa carregar todos os registros de uma vez, mesmo que o volume de agendamentos cresça.

### Persistência em H2

O schema e os dados iniciais ficam em:

- `agendamentos-api/src/main/resources/schema.sql`;
- `agendamentos-api/src/main/resources/data.sql`.

Como o banco é em memória, os dados são recriados quando a aplicação é reiniciada.

## Pré-requisitos

- Java 11;
- Node.js e npm;
- acesso à internet na primeira execução para baixar as dependências.

O backend utiliza Maven Wrapper, portanto não é necessário instalar o Maven globalmente.

## Configuração local

Na pasta `agendamentos-web`, crie um arquivo `.env`:

```env
VITE_API_BASE_URL=http://localhost:8080
```

O backend está configurado para aceitar requisições do frontend em `http://localhost:5173` durante o desenvolvimento.

## Executando o backend

Na raiz do projeto:

```bash
cd agendamentos-api
./mvnw spring-boot:run
```

No Windows:

```powershell
cd agendamentos-api
.\mvnw.cmd spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

## Executando o frontend

Em outro terminal:

```bash
cd agendamentos-web
npm install
npm run dev
```

A aplicação ficará disponível em:

```text
http://localhost:5173
```

## Swagger e H2 Console

Com o backend em execução:

- Swagger UI: [http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html);
- especificação OpenAPI: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs);
- H2 Console: [http://localhost:8080/h2-console](http://localhost:8080/h2-console).

Para conectar ao H2 Console:

```text
JDBC URL: jdbc:h2:mem:transferdb
Usuário: sa
Senha: deixar em branco
```

## Endpoints principais

### Criar agendamento

```http
POST /transfers
Content-Type: application/json
```

```json
{
  "sourceAccount": "0123456789",
  "destinationAccount": "1111111111",
  "amount": 1.00,
  "transferDate": "2026-12-29"
}
```

### Consultar extrato

```http
GET /transfers?page=0&size=10
```

Parâmetros de filtro disponíveis:

- `sourceAccount`;
- `destinationAccount`;
- `startSchedulingDate`;
- `endSchedulingDate`;
- `startTransferDate`;
- `endTransferDate`;
- `page`;
- `size`.

### Consultar regras de tarifa

```http
GET /fee-rules
```

## Testes e validações

### Testes do backend

```bash
cd agendamentos-api
./mvnw test
```

Os testes cobrem o carregamento do contexto Spring, os serviços de agendamento e extrato e o cálculo das tarifas.

### Build do frontend

```bash
cd agendamentos-web
npm run build
```

Esse comando executa a checagem TypeScript e gera o build de produção.

### ESLint do frontend

```bash
cd agendamentos-web
npx eslint src
```

Não há uma suíte automatizada de testes de componentes frontend configurada atualmente. O frontend é validado por TypeScript, ESLint e build de produção.

## Scripts do frontend

| Comando | Descrição |
| --- | --- |
| `npm run dev` | inicia o servidor de desenvolvimento |
| `npm run build` | valida o TypeScript e gera o build de produção |
| `npm run preview` | executa uma prévia do build de produção |
| `npx eslint src` | verifica o código-fonte com ESLint |

## Uso de LLMs

### Workflow Utilizado
Foram utilizadas LLMs para auxiliar na codificação do projeto de forma executiva e consultiva, para automatizar tarefas repetitivas, consultar dúvidas e elaborar documentação.

O Workflow de atividade com LLM foi o seguinte:
- Primeira Etapa: Criar um documento de especificação, e um protótipo da tela a ser criada, neste documento de especificação foram delineadas quais escolhas arquiteturais e técnicas seriam feitas, como por exemplo, estrutura do banco de dados, parametrização das taxas, stack de tecnologia, etc.
- Segunda Etapa: Implementação do Backend: A Implementação do Backend foi feita majoritariamente a mão, com LLMs sendo utilizados de forma pontual para paralelização de atividades ou eliminação de tarefas repetitivas (como por exemplo, criar DTOs, Interfaces de Services, etc).
- Terceira Etapa: Implementaçao do Frontend, nesta etapa o desenvolvimento foi feito majoritariamente de forma agentica, utilizando os documentos de especificação e protótipos elaborados préviamente, cada feature foi implementada de forma sequencial, onde foi realizado um code review da atividade automatizada e um refinamento da qualidade do código, após o ciclo de desenvolvimento, cada feature foi testada e validada manualmente para garantir o seu funcionamento, aderência aos requisitos e sua adequação as diretrizes arquiteturais definidas préviamente.
- Quarta Etapa: Testes de Integração e Aceitação e elaboração do Readme, após a implementação, todos os requisitos foram validados individualmente de acordo com os requisitos exigidos, após isso, o documento de ReadMe foi elaborado, consolidando os resultados do desenvolvimento e a documentação arquitetural levantada.

### O Que não foi feito
A ponto de preservar o cárater do desafio, não foram utilizadas técnicas como Spec Driven Development, ou utilizadas ferramentas como AI-DLC ou BMAD, pois permitem que a implementação do software seja feita de forma que abstraia o desenvolvedor do processo técnico, focando apenas no arquitetural e requisitos, também não foi realizado Vibe Coding da Solução, cada feature foi cautelosamente implementada, utilizando a IA como um Consultor e uma ferramenta de Intelisense e Pair Programming.
