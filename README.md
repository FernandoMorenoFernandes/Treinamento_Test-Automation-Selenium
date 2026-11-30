# 🤖 Automação de Testes Web — Campo de Treinamento

Repositório dedicado ao desenvolvimento de testes automatizados utilizando **Java 25** e **Selenium WebDriver**, tendo como alvo a página local **Campo de Treinamento**, armazenada diretamente na pasta `resources` do projeto.

![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-4.x-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)

## 🎯 Objetivo do Projeto

Praticar e consolidar fundamentos de automação de testes web em um ambiente local e controlado (sem dependência de internet ou instabilidade de sites externos), cobrindo:
- Estratégias de localização de elementos (`id`, `name`, `xpath`, `cssSelector`).
- Interação com componentes web (campos de texto, radio buttons, checkboxes, combos simples e múltiplos).
- Manipulação de alertas, confirmações, prompts, iframes e janelas pop-up.
- Validação de regras de negócio e mensagens na tela.

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem:** Java 25 (JDK 25)
- **Automação Web:** Selenium WebDriver
- **Framework de Testes:** JUnit 5 *(ajuste se estiver usando JUnit 4 ou TestNG)*
- **Gerenciador de Dependências:** Maven

---

## 📋 Pré-requisitos

- [JDK 25](https://www.oracle.com/java/technologies/downloads/) configurado nas variáveis de ambiente (`JAVA_HOME`).
- [Apache Maven](https://maven.apache.org/) (versão 3.9+).
- Navegador atualizado (Google Chrome, Firefox ou Edge). *O Selenium Manager gerencia o driver automaticamente.*

---

## 📂 Estrutura do Projeto

```text
├── src
│   └── test
│       ├── java
│       │   └── CampoTreinamento.java   # Classe com os cenários de teste automatizados
│       └── resources
│           └── componentes.html        # Página local "Campo de Treinamento" (ajuste o nome do arquivo se necessário)
├── pom.xml                             # Dependências e configurações do Maven
└── README.md
```
🚀 Como Executar os Testes

    Clone o repositório:
    Bash

    git clone https://github.com/FernandoMorenoFernandes/Treinamento_Test-Automation-Selenium.git
    cd [Treinamento_Test-Automation-Selenium]

    Execute todos os testes:
    Bash

    mvn clean test

    Para executar diretamente a classe CampoTreinamento:
    Bash

    mvn test -Dtest=CampoTreinamento

    Nota: Como o arquivo HTML da aplicação está em src/test/resources, os testes carregam a página localmente a partir do próprio projeto, garantindo execução rápida e reproduzível em qualquer máquina.

✅ Cenários de Teste Mapeados

    [ ] Interação com campos de texto e textareas

    [ ] Seleção de Radio Buttons e Checkboxes

    [ ] Seleção em Combos (simples e múltiplos)

    [ ] Interação com botões e links

    [ ] Tratamento de Alertas, Confirms e Prompts

    [ ] Manipulação de Frames e Janelas Pop-up

    [ ] Validação de regras de negócio no cadastro completo

👤 Autor

Fernando Moreno Fernandes

GitHub