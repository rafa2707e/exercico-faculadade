
class Carro {
    // Atributos
    private String modelo;
    private int velocidade;

    // Construtor
    public Carro(String modelo) {
        this.modelo = modelo;
        this.velocidade = 0;
    }

    // Métodos (Comportamentos)
    public void acelerar(int incremento) {
        this.velocidade += incremento;
        System.out.println(modelo + " acelerou para " + velocidade + " km/h.");
    }

    // Getter para acessar o atributo privado
    public int getVelocidade() {
        return velocidade;
    }
}

