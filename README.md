# 🥷 Sistema de Bolsa Ninja (Java + Generics)

Projeto criado para praticar Programação Orientada a Objetos (POO) e Generics em Java, com foco em tipagem segura e restrição de tipos usando `extends`.

---

## 📚 Conceitos Aplicados

- Herança
- Polimorfismo
- Classe Abstrata
- Enum
- Generics com bounded types (`<T extends Equipamento>`)
- Type Safety em tempo de compilação

---

## 🏗️ Estrutura Principal

### 🔹 Classe Base Abstrata

A hierarquia começa com uma classe abstrata:

`abstract class Equipamento`

Ela define a base comum para todos os equipamentos e obriga a implementação do método:

`public abstract void usar();`

---

### 🔹 Subclasses

- `Shuriken`
- `Pergaminho`

Ambas herdam de:

`extends Equipamento`

E implementam seu próprio comportamento no método `usar()`.

---

### 🎒 Classe Genérica

A bolsa foi implementada com restrição de tipo:

`class BolsaNinja<T extends Equipamento>`

Essa linha é o ponto principal do projeto.

Ela garante que apenas classes que herdam de `Equipamento` possam ser armazenadas.

Métodos principais:

- `addEquipamento(T equipamento)`
- `listarEquipamentos()`

---

## 🎯 Objetivo do Projeto

Demonstrar na prática como:

- Restringir tipos em Generics usando `extends`
- Garantir segurança de tipos
- Criar uma estrutura escalável
- Aplicar corretamente herança e polimorfismo

---

## 🛠️ Tecnologias

- Java 21+
- POO
- Generics

---

## 👨‍💻 Autor

Kauã Gomes  
Estudante de Sistemas de Informação e Desenvolvedor Java

---

Projeto educacional focado em consolidar fundamentos essenciais de Java.
