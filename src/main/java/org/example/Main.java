package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Figura f1 = new Cuadrado(4);
        Figura f2 = new Circulo(3);

        System.out.println("El área del cuadrado es: " + f1.calcularArea());
        System.out.println("El Perímetro del cuadrado es: " + f1.calcularPerimetro());
        System.out.println("================================");
        System.out.println("El área del círculo es: " + f2.calcularArea());
        System.out.println("El Perímetro del círculo es: " + f2.calcularPerimetro());
    }
}