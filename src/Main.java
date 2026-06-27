import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("=== Menu de Conversion De Grados ===");
            System.out.println("1. Convertir Celcius A Kelvin");
            System.out.println("2. Convertir Celcius A Farenheit");
            System.out.println("3. Convertir Kelvin A Celcius");
            System.out.println("4. Convertir Kelvin A Farenheit");
            System.out.println("5. Convertir Farenheit    A   Celcius");
            System.out.println("6. Convertir Farenheit A   Kelvin");
            System.out.println("0. Salir");
            System.out.print("Elige una opcion: ");
            opcion = teclado.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Escribe el valor de celicus");
                    double valor = teclado.nextDouble();
                    Celcius celcius = new Celcius(valor);
                    Kelvin kelvin = new Kelvin(0).parse(celcius);
                    System.out.println(celcius + " = " + kelvin );



                    break;
                case 2:
                    System.out.println("Escribe el valor de celicus");
                    double valor2 = teclado.nextDouble();
                    Celcius celcius3 = new Celcius(valor2);
                    Farenheit fer2= new Farenheit(0).parse(celcius3);
                    System.out.println(celcius3 + " = " + fer2);
                    break;
                    case 3:
                        System.out.println("Escribe los grados Kelvin: ");
                        double k1 = teclado.nextDouble();
                        Kelvin kelvin1 =new Kelvin(k1);
                        Celcius celcius1=new Celcius(0).parse(kelvin1);
                        System.out.println(kelvin1 + " = " + celcius1 );


                        break;
                        case 4:
                            System.out.println("Escriba el grado kelvin" );
                            double k7 = teclado.nextDouble();
                            Kelvin  kelvin7 =new Kelvin(k7);
                            Farenheit fer7= new Farenheit(0).parse(kelvin7);
                            System.out.println(kelvin7 + " = " + fer7);
                            break;
                            case 5:
                                System.out.println("Escribe los grados Farenheit: ");
                                double f1 = teclado.nextDouble();
                                Farenheit farenheit1 = new Farenheit(f1);
                                Celcius celcius2= new Celcius (0).parse(farenheit1);
                                System.out.println(farenheit1+ "=" + celcius2 );
                                break;
                case 6:
                    System.out.println("Escribe los grados Farenheit: ");
                    double f2 = teclado.nextDouble();
                    Farenheit farenheit2 = new Farenheit(f2);
                    Kelvin kelvin2 = new Kelvin(0).parse(farenheit2);
                    System.out.println(farenheit2 + " = " + kelvin2 );
                    break;





                default:
                    System.out.println("Opcion incorrecta");
                    break;
            }



        } while (opcion != 0);


    }
}
  /*case 1:
                    System.out.print("Escribe los grados Celcius: ");
                    double c1 = teclado.nextDouble();

                    Kelvin k14 = new Kelvin(c1);
                    double resultadoK1 = k1.Celcius();

                    System.out.println(celcius1 + " = " + resultadoK1 + " °K");

                    break;

                case 2:
                    System.out.print("Escribe los grados Celcius: ");
                    double c2 = teclado.nextDouble();

                    Celcius celcius2 = new Celcius(c2, 'C', "°");
                    double resultadoF1 = celcius2.convertirAFarenheit();

                    System.out.println(celcius2 + " = " + resultadoF1 + " °F");
                    break;

                case 3:
                    System.out.print("Escribe los grados Kelvin: ");
                    double k1 = teclado.nextDouble();

                    Kelvin kelvin1 = new Kelvin(k1);


                    System.out.println(kelvin1 + " = " + resultadoC1 + " °C");
                    break;

                case 4:
                    System.out.print("Escribe los grados Kelvin: ");
                    double k2 = teclado.nextDouble();

                    Kelvin kelvin2 = new Kelvin(k2, 'K', "°");
                    double resultadoF2 = kelvin2.convertirAFarenheit();

                    System.out.println(kelvin2 + " = " + resultadoF2 + " °F");
                    break;

                case 5:
                    System.out.print("Escribe los grados Farenheit: ");
                    double f1 = teclado.nextDouble();

                    Farenheit farenheit1 = new Farenheit(f1, 'F', "°");
                    double resultadoC2 = farenheit1.convertirACelcius();

                    System.out.println(farenheit1 + " = " + resultadoC2 + " °C");
                    break;

                case 6:
                    System.out.print("Escribe los grados Farenheit: ");
                    double f2 = teclado.nextDouble();

                    Farenheit farenheit2 = new Farenheit(f2, 'F', "°");
                    double resultadoK2 = farenheit2.convertirAKelvin();

                    System.out.println(farenheit2 + " = " + resultadoK2 + " K");
                    break;

                case 0:
                    System.out.println("Saliendo del programa...");
                    break;*/