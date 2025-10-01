class No {
    No[] filhos = new No[26];
    boolean fim;
}

class Trie {
    private No raiz = new No();


    private int pos(char c) {
        if (c >= 'a' && c <= 'z') return c - 'a';
        if (c >= 'A' && c <= 'Z') return c - 'A';
        return -1;
    }


    public void inserir(String palavra) {
        No p = raiz;
        for (int i = 0; i < palavra.length(); i++) {
            int k = pos(palavra.charAt(i));
            if (k < 0) continue;
            if (p.filhos[k] == null) p.filhos[k] = new No();
            p = p.filhos[k];
        }
        p.fim = true;
    }

    public boolean buscar(String palavra) {
        No p = raiz;
        for (int i = 0; i < palavra.length(); i++) {
            int k = pos(palavra.charAt(i));
            if (k < 0) continue;
            if (p.filhos[k] == null) return false;
            p = p.filhos[k];
        }
        return p.fim;
    }


    public boolean remover(String palavra) {
        return removerRec(raiz, palavra, 0);
    }

    private boolean removerRec(No no, String palavra, int i) {
        if (no == null) return false;

        if (i == palavra.length()) {
            boolean existia = no.fim;
            no.fim = false;
            return existia && vazio(no);
        }

        int k = pos(palavra.charAt(i));
        if (k < 0) return removerRec(no, palavra, i + 1);

        if (removerRec(no.filhos[k], palavra, i + 1)) {
            no.filhos[k] = null;
        }
        return !no.fim && vazio(no);
    }

    private boolean vazio(No no) {
        for (int i = 0; i < 26; i++) {
            if (no.filhos[i] != null) return false;
        }
        return true;
    }


    public void imprimir() {
        char[] buf = new char[32];
        imprimirRec(raiz, buf, 0);
        System.out.println();
    }

    private void imprimirRec(No no, char[] buf, int t) {
        if (no == null) return;
        if (no.fim) {
            for (int i = 0; i < t; i++) System.out.print(buf[i]);
            System.out.print(" ");
        }
        for (int i = 0; i < 26; i++) {
            if (no.filhos[i] != null) {
                buf[t] = (char)('a' + i);
                imprimirRec(no.filhos[i], buf, t + 1);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Trie t = new Trie();

        t.inserir("casa");
        t.inserir("casal");
        t.inserir("carro");
        t.inserir("caso");

        System.out.println("Palavras:");
        t.imprimir();

        System.out.println("buscar casa: " + t.buscar("casa"));
        System.out.println("buscar cas: " + t.buscar("cas"));

        System.out.println("Removendo 'caso'");
        t.remover("caso");

        t.imprimir();
    }
}