# Quase7_N2AT2POO
Sistema de registro e acompanhamento de notas acadêmicas desenvolvido em Java, aplicando conceitos de Orientação a Objetos. Permite ao aluno cadastrar disciplinas, lançar notas e acompanhar quanto falta para atingir a média 7.

## Sobre o sistema

O Quase7 permite que o aluno cadastre suas disciplinas, lance as notas recebidas ao longo do semestre e acompanhe em tempo real quanto falta para atingir a média 7 em cada matéria.

> Até porque 6.9 não é 7, né? ;)

## Funcionalidades

- Cadastro e login por matrícula
- CRUD completo de disciplinas
- CRUD completo de notas por disciplina
- Cálculo automático do total de pontos
- Indicação de quanto falta para a média 7
- Situação por disciplina: Aprovado ou Reprovado
- Persistência de dados em arquivo JSON

## Tecnologias

- Java 11
- Maven
- Gson

## Como executar

1. Clone o repositório
2. Abra na IDE de sua preferência
3. Execute a classe `App.java`

## Conceitos de OO aplicados

- Herança: `Aluno extends Pessoa`
- Classe abstrata: `Pessoa`
- Interface: `Exibivel`
- Polimorfismo: `exibirInfo()` implementado por `Aluno`
- Coleções: `List<Disciplina>` e `List<Nota>`
- Encapsulamento: atributos privados com getters/setters
- Exceções: tratamento com try/catch