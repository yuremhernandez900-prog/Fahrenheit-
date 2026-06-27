public class Farenheit extends Grado {

    public Farenheit(double valor) {
        super(valor, "°", "F");
    }

    public Farenheit parse (Celcius c3) {
        double fer = (c3.getValor() * 1.8) + 32;
        return  new Farenheit(fer);

    }
    public Farenheit parse (Kelvin k7){
        double fer = (k7.getValor()  - 273.15) * 9/5 + 32;
        return new  Farenheit(fer);
    }

}