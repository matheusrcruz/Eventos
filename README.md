# City Events Manager

## Objetivo

O **City Events Manager** é um sistema de gerenciamento de eventos urbanos desenvolvido em Java. Ele permite aos usuários cadastrar eventos, listar eventos próximos e passados, confirmar ou cancelar participação em eventos, visualizar sua agenda pessoal e receber notificações sobre eventos ocorrendo no momento. O sistema é ideal para organizar e acompanhar eventos locais como shows, esportes e festas.

## Requisitos

- **Java JDK**: Versão 8 ou superior (recomendado JDK 11 ou superior para suporte completo às APIs de data e hora).
- **Sistema Operacional**: Compatível com Windows, Linux ou macOS (desenvolvido e testado no Windows).

## Funcionalidades

O sistema oferece as seguintes funcionalidades através de um menu interativo no console:

1. **Cadastrar Evento**: Permite adicionar novos eventos informando nome, endereço, categoria (Shows/Esportes/Festas), data e hora, e descrição.
2. **Listar Próximos Eventos**: Exibe todos os eventos futuros ordenados por data e hora.
3. **Ver Histórico**: Mostra eventos que já ocorreram.
4. **Verificar Eventos Agora**: Notifica sobre eventos que estão acontecendo no momento (considerando uma duração de 3 horas por evento).
5. **Confirmar Minha Presença**: Permite ao usuário confirmar participação em um evento específico.
6. **Cancelar Minha Presença**: Remove a participação do usuário em um evento.
7. **Ver Minha Agenda**: Lista os eventos nos quais o usuário confirmou presença.

O sistema salva automaticamente os dados em um arquivo local (`events.data`) para persistência entre execuções.

## Como Executar o Projeto

### Passo 1: Compilar o Projeto

Abra um terminal na raiz do projeto (pasta `Eventos`) e execute o comando para compilar todos os arquivos Java:

```bash
javac -d . src/*.java src/*/*.java
```

Este comando compilará os arquivos `Main.java`, `Evento.java`, `EventoService.java` e `FileRepository.java`, gerando os arquivos `.class` na estrutura de pacotes correspondente.

### Passo 2: Executar o Programa

Após a compilação, execute o programa principal:

```bash
java Main
```

O menu interativo será exibido no console, permitindo interagir com o sistema.

### Notas sobre Execução

- O programa utiliza um usuário fixo (ID 1) para simplicidade. Em uma versão futura, poderia ser implementado um sistema de login.
- Os dados são salvos automaticamente no arquivo `events.data` na raiz do projeto.
- Para sair do programa, selecione a opção 0 no menu principal.

## Estrutura do Projeto

```
Eventos/
├── src/
│   ├── Main.java                 # Classe principal com o menu e lógica de interação
│   ├── model/
│   │   └── Evento.java           # Modelo de dados para eventos
│   ├── service/
│   │   └── EventoService.java    # Lógica de negócio para gerenciamento de eventos
│   └── repository/
│       └── FileRepository.java   # Persistência de dados em arquivo
├── events.data                   # Arquivo de dados (gerado automaticamente)
└── README.md                     # Este arquivo
```

## Exemplo de Uso

1. Execute o programa.
2. Escolha a opção 1 para cadastrar um evento (ex.: "Show de Rock", "Teatro Municipal", "Shows", "25/12/2023 20:00", "Descrição do evento").
3. Liste eventos próximos com a opção 2.
4. Confirme presença em um evento com a opção 5, informando o ID do evento.
5. Visualize sua agenda com a opção 7.

## Contribuição

Para contribuir com o projeto, faça um fork do repositório, implemente suas melhorias e envie um pull request. Sugestões de melhorias incluem interface gráfica, sistema de usuários múltiplos ou integração com bancos de dados.</content>
<parameter name="filePath">c:\Users\User\workspace\Eventos\README.md