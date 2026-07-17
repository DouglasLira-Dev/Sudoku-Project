# 🎯 Sudoku Game - Java Edition

![Java Version](https://img.shields.io/badge/Java-11+-orange.svg)
![Maven](https://img.shields.io/badge/Maven-3.6+-blue.svg)
![JUnit](https://img.shields.io/badge/JUnit-5.10.0-green.svg)
![License](https://img.shields.io/badge/License-MIT-yellow.svg)

Um jogo de Sudoku interativo desenvolvido em Java com interface no terminal, implementando conceitos avançados de Programação Orientada a Objetos (POO), algoritmos de backtracking e boas práticas de desenvolvimento.

## 📋 Sumário

- [Sobre o Projeto](#sobre-o-projeto)
- [Funcionalidades](#funcionalidades)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Estrutura do Projeto](#estrutura-do-projeto)
- [Como Executar](#como-executar)
- [Como Jogar](#como-jogar)
- [Regras do Sudoku](#regras-do-sudoku)
- [Diagrama de Classes](#diagrama-de-classes)
- [Testes](#testes)
- [Contribuição](#contribuição)
- [Licença](#licença)
- [Autor](#autor)

---

## 🎮 Sobre o Projeto

Este projeto é uma implementação completa do clássico jogo de Sudoku, desenvolvido em Java como parte de um desafio do bootcamp da DIO. O jogo oferece uma experiência interativa no terminal, com recursos como:

- Geração automática de tabuleiros
- Validação em tempo real de movimentos
- Sistema de dicas
- Visualização da solução
- Persistência de dados (salvar/carregar)
- Interface amigável e colorida

O projeto foi desenvolvido seguindo o padrão MVC (Model-View-Controller), garantindo uma arquitetura limpa e de fácil manutenção.

---

## ✨ Funcionalidades

### 🎯 Principais Recursos
```
| Funcionalidade | Descrição |
|----------------|-----------|
| **Gerar Tabuleiro** | Cria tabuleiros aleatórios com níveis de dificuldade |
| **Validação em Tempo Real** | Verifica movimentos conforme as regras do Sudoku |
| **Células Fixas** | Impede alteração de números iniciais do tabuleiro |
| **Solver Automático** | Resolve qualquer Sudoku usando backtracking |
| **Sistema de Dicas** | Sugere números corretos para células vazias |
| **Visualizar Solução** | Mostra a solução completa do tabuleiro atual |
| **Salvar Progresso** | Persiste o estado do jogo em arquivo |
| **Carregar Progresso** | Recupera partidas salvas anteriormente |
| **Interface Colorida** | Display formatado com cores no terminal |
```

### 🎮 Comandos do Jogo

```bash
Menu Principal:
1. Novo Jogo - Inicia uma nova partida
2. Continuar Jogo - Retorna ao jogo atual
3. Ver Solução - Mostra a solução completa
4. Dica - Obtém ajuda para uma célula
5. Sair - Encerra o jogo

Durante o Jogo:
- Digite: linha coluna valor (ex: 3 5 7)
- Use 0 para limpar uma célula
- Células em negrito = fixas (não podem ser alteradas)
```
---

## 🛠️ Tecnologias Utilizadas

### Linguagem e Ferramentas
```
Tecnologia | Versão | Finalidade
Java | 11+ | Linguagem de programação principal
Maven | 3.6+ | Gerenciamento de dependências e build
Junit | 5.10.0 | Testes unitários
Git. | 2.30+ | Controle de versão 
```
---

## 📁 Estrutura do Projeto
```
sudoku-project/
├── .gitignore                          # Arquivos ignorados pelo Git
├── README.md                           # Documentação do projeto
├── pom.xml                             # Configuração Maven
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── sudoku/
│   │               ├── SudokuGame.java          # Classe principal (Controller)
│   │               ├── controller/
│   │               │   └── SudokuSolver.java    # Algoritmo de solução
│   │               ├── model/
│   │               │   └── SudokuBoard.java     # Lógica do tabuleiro
│   │               ├── utils/
│   │               │   └── SaveManager.java     # Persistência de dados
│   │               └── view/
│   │                   └── SudokuView.java      # Interface do usuário
│   └── test/
│       └── java/
│           └── com/
│               └── sudoku/
│                   └── model/
│                       ├── QuickTest.java       # Teste de configuração
└── target/                             # Diretório de build (gerado)
```
---

## 🚀 Como Executar

### Pré-requisitos
```bash
# Verificar instalações
java -version          # Java 11 ou superior
mvn -version          # Maven 3.6 ou superior
git --version         # Git 2.30 ou superior
```

### Clonar o Repositório
```bash
# Clonar o projeto
git clone https://github.com/seu-usuario/sudoku-project.git
cd sudoku-project
```

### Executar com Maven (Recomendado)
```bash
# Compilar o projeto
mvn clean compile

# Executar o jogo
mvn exec:java

# Executar com profile específico
mvn exec:java -Dexec.mainClass="com.sudoku.SudokuGame"

# Gerar JAR executável
mvn clean package
java -jar target/sudoku-game-1.0.0.jar
```

### Executar sem Maven
```bash
# Compilar
javac -d out src/main/java/com/sudoku/**/*.java

# Executar
java -cp out com.sudoku.SudokuGame
```

---

## 🧪 Testes
```bash
# Executar todos os testes
mvn test

# Executar teste de integração
mvn -Dtest=QuickTest test

# Ver relatório de testes
mvn surefire-report:report
```
---

## 🤝 Contribuição
Contribuições são bem-vindas! Siga estes passos:

- Fork o repositório

- Crie uma branch para sua feature:
```bash
git checkout -b feature/nova-funcionalidade
```
- Commit suas mudanças:
```bash
git commit -m "feat: adiciona nova funcionalidade"
```

- Push para a branch:
```bash
git push origin feature/nova-funcionalidade
```
- Abra um Pull Request
---

## 📄 Licença
Este projeto está sob a licença MIT. Veja o arquivo LICENSE para mais detalhes.
---

## 👨‍💻 Autor

Douglas Lira
- GitHub: DouglasLira-Dev
- Linkedin: www.linkedin.com/in/dev-douglas-lira
---

## 🙏 Agradecimentos

- DIO (Digital Innovation One) - Pelo desafio e aprendizado

- Comunidade Java - Pelas referências e suporte

- Bootcamp - Pela oportunidade de aprendizado

---

## 🔮 Roadmap Futuro

- Interface gráfica (Swing/JavaFX)

- Modo multiplayer online

- Ranking de jogadores

- Mais níveis de dificuldade

- Modo contra o tempo

- Estatísticas detalhadas

- Temas e personalização

- Exportar para PDF

- Versão mobile
---

## 📞 Contato
Para dúvidas, sugestões ou feedback:

Email: douglasliradafonseca.ds@gmail.com