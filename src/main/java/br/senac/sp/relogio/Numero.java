package br.senac.sp.relogio;

public class Numero {
    private int valor;
    private int maximo;
    private int minimo;

    public Numero(int horas, int i, int j) {
        this.valor = horas;
        this.minimo = i;
        this.maximo = j;
    }

    public void numero(int horas, int i, int j) {
        this.valor = horas;
        this.minimo = i;
        this.maximo = j;
    }

    public void incrementar() {
        valor++;
        if (valor > maximo) {
            valor = minimo;
        }
    }

    public void decrementar() {
        valor--;
        if (valor < minimo) {
            valor = maximo;
        }
    }

    public int getValor() {
        return valor;
    }

    public void setValor(int valor) {
        if (valor >= minimo && valor <= maximo) {
            this.valor = valor;
        }
    }

    public String formatar() {
        return String.format("%02d", valor);
    }
}
