public class Kelvin extends Grado {

    public Kelvin(double valor) {
        super(valor, "", "K");
    }

    public Kelvin parse (Celcius c1){
        double kel = c1.getValor() + 273.15;
        return new Kelvin(kel);
    }
    public Kelvin parse (Farenheit F1){
        double kel = (F1.getValor() - 32) * 5/9 + 273.15;
        return new  Kelvin(kel);
    }
}
