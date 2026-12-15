# Interfaces gráficas com JavaFX

[![CI](https://github.com/lipelixoxs/javafx-labs/actions/workflows/ci.yml/badge.svg)](https://github.com/lipelixoxs/javafx-labs/actions/workflows/ci.yml)

Exercícios independentes de JavaFX, FXML e Maven, selecionados das atividades acadêmicas do IFMS.

| Projeto | Conceitos |
| --- | --- |
| [Calculadora de gorjetas](calculadora-gorjetas) | Eventos e cálculo de 10%, 15% e 20% |
| [GridPane](gridpane) | Formulários e organização de componentes |
| [CheckBox](checkbox) | Eventos e manipulação de texto |

## Organização

Cada pasta contém um pom.xml, código Java em src/main/java e arquivos FXML em src/main/resources.

~~~mermaid
flowchart LR
    APP[Application / Stage] --> FXML[FXMLLoader]
    FXML --> UI[Scene / controles]
    UI --> CTRL[Controller / eventos]
~~~

## Executar

Abra uma subpasta na IDE ou execute mvn clean javafx:run no diretório do respectivo pom.xml. As versões originais de Java e JavaFX estão declaradas em cada POM.

A CI compila os três projetos com Maven. Não substitui a validação interativa das interfaces.

## English summary

Three independent JavaFX exercises focusing on layout, FXML and event-driven programming. Maven builds are checked by CI.
