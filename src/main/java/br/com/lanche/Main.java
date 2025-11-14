package br.com.lanche;

public class Main {
    public static void main(String[] args) {

        Quadrado q = new Quadrado(10);

        System.out.println("Área original do quadrado: " + q.calcularArea());

        FormaGeometrica adaptado = new QuadradoParaCirculo(q);

        System.out.println("Área do círculo adaptado a partir do quadrado: " + adaptado.calcularArea());
    }
}
