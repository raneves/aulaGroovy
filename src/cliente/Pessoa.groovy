package cliente

class Pessoa implements  Animal, Lutador {

    @Override
    void pular() {
        println "pessoa "+ nome + " pulando..."
        falar()
    }

    @Override
    void correr() {
        println "pessoa "+ nome + " correndo..."
        lutar()
    }
}
