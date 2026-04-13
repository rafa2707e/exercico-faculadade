public class Main {
    public static void main(String[] args) {
        // Criando Objetos (Instanciação)
        Carro meuCarro = new Carro("Nissan GTR");
        Carro outroCarro = new Carro("Civic");

        meuCarro.acelerar(50);
        outroCarro.acelerar(30);
    }
}