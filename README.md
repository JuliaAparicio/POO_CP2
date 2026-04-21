# POO_CP2

## Descrição

Este projeto consiste na refatoração de um sistema legado de logística chamado **FiapDelivery**, com o objetivo de aplicar boas práticas de **Programação Orientada a Objetos (POO)** e **Clean Code**.

O código original apresentava diversos problemas estruturais e de qualidade, que foram corrigidos nesta versão.

---

## Problemas encontrados no código original

* Uso excessivo de atributos públicos (`public`)
* Nomes de variáveis sem significado
* Duplicação de código
* Falta de validação de dados
* Associação rígida (Rota só aceitava Caminhão)

---

## Soluções implementadas

### Encapsulamento

* Atributos alterados para `private`
* Uso de métodos `get` para acesso controlado

### Herança

* Criação da classe abstrata `Veiculo`
* Reutilização de código nas classes `Caminhao` e `Moto`

### Associação

* A classe `Rota` agora trabalha com `Veiculo`
* Permite o uso de diferentes tipos de veículos


---


##  Diagrama Astah

<img width="1146" height="669" alt="Class Diagram0" src="https://github.com/user-attachments/assets/a474963a-1253-40ca-bddb-d67bb764aee5" />


---

## Execução do Projeto

1. Abrir o projeto em uma IDE Java (Eclipse recomendado)
2. Executar a classe:

```
SistemaPrincipal.java
```

---

## Exemplo de Saída

```
Levando pacote BR999 no veículo ABC1234
```

---

## Conceitos aplicados

* Programação Orientada a Objetos (POO)
* Clean Code
* Modelagem UML

---

## Autora

Julia Aparicio
RM: 563623 
