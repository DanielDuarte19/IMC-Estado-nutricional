import org.w3c.dom.ls.LSOutput;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        /*Dsarollar un algoritmo que permita determinar el estado nutricinal
         de una persona de acuerdo con su indice de masa corporal:
         ( indice corporal= peso (kg) / estatura (m)^2 )
         de acuerdo al indice de masa corporal, establesca la clasificacion.*/

        Scanner teclado=new Scanner(System.in);

        double peso;
        double altura;
        double IMC;

        System.out.println("Digite su peso");
        peso=teclado.nextDouble();

        System.out.println("Digite su altura");
        altura=teclado.nextDouble();

        IMC=peso/(altura*altura);

        if (IMC<18.5){
            System.out.println("Peso bajo");
        } else if (IMC >= 18.5 && IMC <= 24.9) {
            System.out.println("Peso normal");
        }else if (IMC >= 25 && IMC <= 26.9) {
            System.out.println("Situacion peso grado 1");
        }else if (IMC >= 27 && IMC <= 29.9) {
            System.out.println("Situacion peso grado 2");
        }else if (IMC >= 30 && IMC <= 34.9) {
            System.out.println("Obesidad tipo 1");
        }else if (IMC >= 35 && IMC <= 39.9) {
            System.out.println("Obesidad tipo 2");
        }else if (IMC >= 40 && IMC <= 49.9) {
            System.out.println("Obesidad moderada");
        }else if (IMC >= 50) {
            System.out.println("Obesidad extrema");
        }
        System.out.println(IMC);


    }
}