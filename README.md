# Sistema de Atendimento (Pilha e Fila com Lista Encadeada) — Java

Trabalho acadêmico que implementa **Pilha** (histórico de solicitações) e **Fila** (ordem de atendimento) usando **lista encadeada manual**.

---

## Integrantes

- Bernardo Schlottag Müller
- Enzo Wasko Amorim

---

## 🎯 Objetivo
Desenvolver um sistema simples de gerenciamento de atendimento ao cliente com duas estruturas de dados:
- **Pilha** — Armazena o histórico de solicitações (LIFO)
- **Fila** — Gerencia a ordem de atendimento dos clientes (FIFO)

---

## 🧩 Estrutura do Projeto
### Classes principais
- **Elemento** → representa tanto uma solicitação quanto um cliente (com dois construtores diferentes).
- **NoPilha** → representa um nó na lista encadeada da pilha.
- **Pilha** → implementação LIFO com métodos `push`, `pop`, `isEmpty`, `mostrar`.
- **NoFila** → representa um nó na lista encadeada da fila.
- **Fila** → implementação FIFO com métodos `enqueue`, `dequeue`, `isEmpty`, `mostrar`.
- **Main** → contém o menu interativo e a lógica principal do sistema.

---

## 🖥️ Execução
### Compilar e rodar o programa:
```bash
javac Main.java
java Main
```

### Menu de opções:
```
===== SISTEMA DE ATENDIMENTO =====
1) Adicionar SOLICITAÇÃO ao HISTÓRICO (Pilha)
2) Remover última SOLICITAÇÃO do HISTÓRICO (Pilha)
3) Mostrar HISTÓRICO (Pilha)
4) Adicionar CLIENTE à FILA (Fila)
5) Atender próximo CLIENTE da FILA (Fila)
6) Mostrar FILA de ATENDIMENTO (Fila)
0) Sair
```

---

## 📚 Funcionamento
### Pilha (Histórico de Solicitações)
- **Adiciona** solicitações com ID, descrição, data e hora.
- **Remove** sempre o último elemento inserido (LIFO).
- **Consulta** o histórico atual a qualquer momento.

### Fila (Ordem de Atendimento)
- **Adiciona** clientes ao final da fila (enqueue).
- **Atende** o cliente da frente (dequeue).
- **Consulta** a fila completa a qualquer momento.

---

## 🧠 Conceitos aplicados
| Estrutura | Tipo | Operações principais | Regra de acesso |
|------------|------|----------------------|-----------------|
| Pilha | Lista encadeada | `push`, `pop`, `isEmpty`, `mostrar` | LIFO (último entra, primeiro sai) |
| Fila | Lista encadeada | `enqueue`, `dequeue`, `isEmpty`, `mostrar` | FIFO (primeiro entra, primeiro sai) |

---

## ✅ Exemplo de uso
### Inserindo dados:
```
ID da solicitação: REQ001
Descrição: Instalação de software
Data e hora: 2025-10-19 10:30
```
```
ID do cliente: CLI001
Nome: Maria Silva
Motivo: Dúvida sobre produto
```

### Saída esperada:
```
--- HISTÓRICO (topo -> base) ---
1) REQ001 | Instalação de software | 2025-10-19 10:30
```
```
--- ORDEM DE ATENDIMENTO (frente -> trás) ---
1) CLI001 | Maria Silva | Dúvida sobre produto
```

---


---

## 📄 Estrutura do Repositório no GitHub
```
📁 sistema_fila_e_pilha
├── Main.java        → código completo do sistema
├── README.md        → este arquivo de explicação
```

---

