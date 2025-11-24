class Circulo {

    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }
}

class Esfera {

    private double raio;

    public Esfera(double raio) {
        this.raio = raio;
    }
}

//O atributo raio é fundamental e único em ambas as classes, Circulo (2D) e Esfera (3D), porque ele é a medida primária
// que define completamente o tamanho e a forma geométrica desses objetos.  Para o Circulo, o raio é o único dado
// necessário para calcular sua área ou perímetro. De forma análoga, para a Esfera, o raio é
// essencial para determinar seu volume e sua área de superfície.
// Consequentemente, sem o raio, nenhuma operação geométrica de quantificação ou descrição seria possível para essas
// classes.