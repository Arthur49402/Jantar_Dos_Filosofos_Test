# 🍽️ Jantar dos Filósofos — Teste de Unidade com JUnit

Este projeto foi desenvolvido por **Arthur Araújo de Oliveira**, estudante de **Análise e Desenvolvimento de Sistemas (ADS)** no **IFSP – Campus Jacareí**, atualmente no 3º semestre.

O objetivo deste repositório é demonstrar a **criação e execução de um teste de unidade em Java com JUnit 5**, simulando a configuração inicial do clássico problema de **Programação Paralela e Distribuída** conhecido como **"O Jantar dos Filósofos"**.

---

## 🧩 Sobre o problema

O **Jantar dos Filósofos** é um exercício clássico de **sincronização de threads** e **recursos compartilhados**.

- Existem 5 filósofos sentados ao redor de uma mesa circular.
- Cada filósofo alterna entre **pensar** e **comer**.
- Para comer, um filósofo precisa de **dois garfos** (um à esquerda e outro à direita).
- Cada garfo é compartilhado entre dois filósofos vizinhos.

Este problema serve para estudar **deadlocks**, **concorrência** e **coordenação de acesso a recursos** em sistemas paralelos.

---

## 🧪 O que foi feito neste projeto

O foco aqui é o **teste de unidade**, não a implementação completa da concorrência.  
Foram criadas três classes principais e um teste JUnit:

| Classe | Função |
|--------|--------|
| `Garfo` | Representa o recurso compartilhado entre filósofos. |
| `Filosofo` | Modela o comportamento e os recursos de cada filósofo. |
| `Jantar` | Cria e inicializa o ambiente do jantar (filósofos e garfos). |
| `JantarTest` | Testa se a configuração inicial do jantar está correta. |

---

## ⚙️ Estrutura do projeto

JantarFilosofos/
├── src/
│ ├── main/
│ │ └── java/
│ │ ├── Garfo.java
│ │ ├── Filosofo.java
│ │ └── Jantar.java
│ └── test/
│ └── java/
│ └── JantarTest.java
└── README.md

