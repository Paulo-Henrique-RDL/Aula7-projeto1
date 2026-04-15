public class Main {

    public static void jogar(TemaFactory factory, String nomeTema) {
        System.out.println("=== Tema " + nomeTema + " ===");

        Personagem personagem = factory.criarPersonagem();
        Arma arma = factory.criarArma();

        personagem.exibirInfo();
        arma.exibirInfo();

        personagem.atacar();
        arma.usar();
        arma.guardar();

        System.out.println();
    }

    public static void main(String[] args) {
        jogar(new MedievalFactory(), "Medieval");
        jogar(new FuturistaFactory(), "Futurista");
    }
}
