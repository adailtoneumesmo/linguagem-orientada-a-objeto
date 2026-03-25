public class Cachorro extends Animal implements Treinavel {

    @Override
    public void falar() {
        System.out.println("O cachorro late");
    }

    @Override
    public void execultarComando(String comando) {
       System.out.println("O Cachorro execulta o comando:" + comando);
    }
    
}
