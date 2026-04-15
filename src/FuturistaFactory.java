public class FuturistaFactory implements TemaFactory {

    public Personagem criarPersonagem() {
        return new Androide();
    }

    public Arma criarArma() {
        return new Laser();
    }
}
