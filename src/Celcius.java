
    public class Celcius extends Grado {

        public Celcius(double valor) {
            super(valor, "°","C");
        }





        public Celcius parse(Kelvin k1) {
            double cel = k1.getValor() - 273.15;
            return new Celcius(cel);
        }


        public Celcius parse(Farenheit f1) {
            double cel = (f1.getValor() - 32) * 5 / 9;
            return new Celcius(cel);
        }
    }

