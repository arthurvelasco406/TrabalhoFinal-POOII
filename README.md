# ChurchERP-Beta

## Descrição
Sistema de gerenciamento de dados de membros e ministério para igrejas. O objetivo é proporcionar uma rápida captação de dados sem a necessidade de consultar pessoalmente cada membro quando dados pessoais forem necessários, como, por exemplo, em eventos e retiros. Além disso, pode ser usado como agenda de anotações sobre cada membro, como acompanhamentos e descrição de habilidades úteis na congregação. Também permite o uso para organizar ministérios e os respectivos participantes e lideres O sistema é no formato de aplicativo desktop com armazenamento local com banco de dados SQLite.

## Requisitos
JDK `27.0.1.0.3` ou superior.

## Como usar
- Abra o arquivo `pom.xml` para a IDE carregar as dependências (ou faça um Clean and Build).
- Execute o método `main(args)` do arquivo `Laucher`. Obs: precisa executar diretamente o arquivo (Shift+F6) no NetBeans, pois ele não está reconhecendo que essa é a classe main do projeto.

## Desingn Patterns usados

### Builder (criacional)
- **Encontra em:** *model e dto*
- **Uso:** Permitir a criacao de objetos com parâmetros variados e sem precisar de contrutores extensos, garantindo que o objeto é criado com os dados necessários (no caso dos DTOs) ou obrigatórios (para entidades).

### Silgleton (criacional)
- **Encontra em:** *dao e ConfigBean.class*
- **Uso:** Garantir que o sistema use a mesma instancia das classes DAO. Como o Spring gerência automaticamente as instâncias, o arquivo ConfigBean existe para garantir que o Spring irá usar e instanciar as classes DAO seguindo esse pattern com o método getInstance() de cada uma.

### Template Method (comportamental)
- **Encontra em:** *controller/templateMethods*
- **Uso:** Padronizar cadastro/edição de objetos com processos semelhantes, modificando apenas o necessário. Dessa forma, se evita repetição de código nos controllers de cadastro e edição, como na validação e criação de objeto para ser enviado para o service. Assim, modifico apenas as etapas que têm comportamentos diferentes em cada situação e mantenho a mesma lógica para todos.

### Facade (estrutural)
- **Encontra em:** *service*
- **Uso:** Conectar a interface com os serviços do sistema de forma simplificada. Não está explicitamente nomeado como Facade, mas a função da camada service no sistema é a mesma da camada Facade adicionado de regras de negócio e validações.


## Uso de Streams
Está presente em vário locais do projeto. Um deles foi em `controller/MembroController` para filtrar membros por faixa etária.

