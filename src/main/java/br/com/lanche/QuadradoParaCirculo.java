package br.com.lanche;

public class QuadradoParaCirculo implements FormaGeometrica {

    private Quadrado quadrado;

    public QuadradoParaCirculo(Quadrado quadrado) {
        this.quadrado = quadrado;
    }

    @Override
    public double calcularArea() {
        double raio = quadrado.getLado() / 2;
        return Math.PI * raio * raio;
    }
}
