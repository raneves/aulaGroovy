package cliente

//uma trait eh uma interfaces e uma classe abstrata
trait Animal {
    String nome
    abstract void pular()
    void falar () {
        println "Animal" + nome + " Falando...."
    }
}
