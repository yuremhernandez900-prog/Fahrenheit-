import java.util.Objects;

public class Grado {
    protected double valor;
    protected String  subindice;
    protected String simbolo;

    public Grado(double valor, String subindice, String simbolo) {
        this.valor = valor;
        this.subindice = subindice;
        this.simbolo = simbolo;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getSubindice() {
        return subindice;
    }

    public void setSubindice(String subindice) {
        this.subindice = subindice;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public void setSimbolo(String simbolo) {
        this.simbolo = simbolo;
    }

    @Override
    public String toString() {
        return valor + " " + subindice + simbolo;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Grado grado = (Grado) o;
        return Double.compare(valor, grado.valor) == 0 && subindice == grado.subindice && Objects.equals(simbolo, grado.simbolo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor, subindice, simbolo);
    }
}