import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

// ==========================
// DADOS DE DOMÍNIO
// ==========================
class Elemento {
    String idSolicitacao;     
    String descricao;         
    String dataHora;         

    String idCliente;         
    String nomeCliente;       
    String motivoAtendimento; 


    public Elemento(String idSolicitacao, String descricao, String dataHora) {
        this.idSolicitacao = idSolicitacao;
        this.descricao = descricao;
        this.dataHora = dataHora;
    }

    
    public Elemento(String idCliente, String nomeCliente, String motivoAtendimento, boolean cliente) {
        this.idCliente = idCliente;
        this.nomeCliente = nomeCliente;
        this.motivoAtendimento = motivoAtendimento;
    }
}

// ==========================
// LISTA ENCADEADA — PILHA
// ==========================
class NoPilha {
    Elemento dado;
    NoPilha prox;

    NoPilha(Elemento e) { this.dado = e; }
}

class Pilha {
    private NoPilha topo; 

    public boolean isEmpty() {
        return topo == null;
    }

    public void push(Elemento e) {
        NoPilha novo = new NoPilha(e);
        novo.prox = topo;
        topo = novo;
    }

    public Elemento pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("Pilha vazia");
        }
        Elemento removido = topo.dado;
        topo = topo.prox;
        return removido;
    }

    public void mostrar() {
        System.out.println("--- HISTÓRICO (topo -> base) ---");
        NoPilha p = topo;
        int pos = 1;
        while (p != null) {
            System.out.println(pos + ") "
                + p.dado.idSolicitacao + " | "
                + p.dado.descricao + " | "
                + p.dado.dataHora);
            p = p.prox;
            pos = pos + 1;
        }
        if (pos == 1) {
            System.out.println("(vazio)");
        }
    }
}

// ==========================
// LISTA ENCADEADA — FILA
// ==========================
class NoFila {
    Elemento dado;
    NoFila prox;

    NoFila(Elemento e) { this.dado = e; }
}

class Fila {
    private NoFila frente; 
    private NoFila tras;

    public boolean isEmpty() {
        return frente == null; 
    }

    public void enqueue(Elemento e) {
        NoFila novo = new NoFila(e);
        if (isEmpty()) {
            frente = novo;
            tras = novo;
        } else {
            tras.prox = novo;
            tras = novo;
        }
    }

    public Elemento dequeue() throws Exception {
        if (isEmpty()) {
            throw new Exception("Fila vazia");
        }
        Elemento removido = frente.dado;
        frente = frente.prox; 
        if (frente == null) {
            tras = null;
        }
        return removido;
    }

    public void mostrar() {
        System.out.println("--- ORDEM DE ATENDIMENTO (frente -> trás) ---");
        NoFila p = frente;
        int pos = 1;
        while (p != null) {
            System.out.println(pos + ") "
                + p.dado.idCliente + " | "
                + p.dado.nomeCliente + " | "
                + p.dado.motivoAtendimento);
            p = p.prox;
            pos = pos + 1;
        }
        if (pos == 1) {
            System.out.println("(vazia)");
        }
    }
}

// ==========================
// PROGRAMA PRINCIPAL — MENU
// ==========================
public class Main {
    private static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

    private static Pilha historico = new Pilha();
    private static Fila atendimento = new Fila();

    public static void main(String[] args) throws IOException {
        while (true) {
            System.out.println();
            System.out.println("===== SISTEMA DE ATENDIMENTO =====");
            System.out.println("1) Adicionar SOLICITAÇÃO ao HISTÓRICO (Pilha)");
            System.out.println("2) Remover última SOLICITAÇÃO do HISTÓRICO (Pilha)");
            System.out.println("3) Mostrar HISTÓRICO (Pilha)");
            System.out.println("4) Adicionar CLIENTE à FILA (Fila)");
            System.out.println("5) Atender próximo CLIENTE da FILA (Fila)");
            System.out.println("6) Mostrar FILA de ATENDIMENTO (Fila)");
            System.out.println("0) Sair");
            System.out.print("Escolha: ");

            String opc = in.readLine();
            if (opc == null) return; 

            if (iguais(opc, "1")) {
                adicionarSolicitacao();
            } else if (iguais(opc, "2")) {
                removerSolicitacao();
            } else if (iguais(opc, "3")) {
                historico.mostrar();
            } else if (iguais(opc, "4")) {
                adicionarCliente();
            } else if (iguais(opc, "5")) {
                atenderCliente();
            } else if (iguais(opc, "6")) {
                atendimento.mostrar();
            } else if (iguais(opc, "0")) {
                System.out.println("Encerrando...");
                break;
            } else {
                System.out.println("Opção inválida");
            }
        }
    }

    // ==========================
    // UTILITÁRIA: comparar strings sem usar libs
    // ==========================
    private static boolean iguais(String a, String b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        if (a.length() != b.length()) return false;
        int i = 0;
        while (i < a.length()) {
            if (a.charAt(i) != b.charAt(i)) return false;
            i = i + 1;
        }
        return true;
    }

    // ==========================
    // ENTRADA DE DADOS
    // ==========================
    private static void adicionarSolicitacao() throws IOException {
        System.out.println("== Nova Solicitação (HISTÓRICO/Pilha) ==");
        System.out.print("ID da solicitação (ex: REQ001): ");
        String id = in.readLine();
        System.out.print("Descrição: ");
        String desc = in.readLine();
        System.out.print("Data e hora (ex: 2024-08-20 10:30): ");
        String dh = in.readLine();

        Elemento e = new Elemento(id, desc, dh);
        historico.push(e);
        System.out.println("Adicionado ao histórico.");
    }

    private static void removerSolicitacao() {
        try {
            Elemento e = historico.pop();
            System.out.println("Removido: " + e.idSolicitacao + " | " + e.descricao + " | " + e.dataHora);
        } catch (Exception ex) {
            System.out.println("Não foi possível remover: " + ex.getMessage());
        }
    }

    private static void adicionarCliente() throws IOException {
        System.out.println("== Novo Cliente (FILA) ==");
        System.out.print("ID do cliente (ex: CLI001): ");
        String idc = in.readLine();
        System.out.print("Nome do cliente: ");
        String nome = in.readLine();
        System.out.print("Motivo do atendimento: ");
        String motivo = in.readLine();

        Elemento e = new Elemento(idc, nome, motivo, true);
        atendimento.enqueue(e);
        System.out.println("Cliente adicionado à fila.");
    }

    private static void atenderCliente() {
        try {
            Elemento e = atendimento.dequeue();
            System.out.println("Atendido: " + e.idCliente + " | " + e.nomeCliente + " | " + e.motivoAtendimento);
        } catch (Exception ex) {
            System.out.println("Não foi possível atender: " + ex.getMessage());
        }
    }
}

