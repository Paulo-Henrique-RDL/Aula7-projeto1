public class MedievalFactory implements TemaFactory {

    public Personagem criarPersonagem() {
        return new Cavaleiro();
    }

    public Arma criarArma() {
        return new Espada();
    }
}
