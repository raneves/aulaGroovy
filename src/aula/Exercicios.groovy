package aula

import cliente.Cantor
import cliente.Cliente
import cliente.Comida
import cliente.Conexao
import cliente.Funcionario
import cliente.Funcionario2
import cliente.Nota
import cliente.Palco
import cliente.Pedido
import cliente.Produto
import cliente.Relatorio
import cliente.Somar
import cliente.Tela
import cliente.Torcida
import cliente.Venda
import org.junit.Test
import cliente.Cliente as Xu
import static javax.swing.JFrame.EXIT_ON_CLOSE as ex

class Exercicios {

    @Test
    void exercicio1ponto2() {
        int a = 10;
        println a.class
        println a.toString()

        println 12l

        println 11g.class.name

        BigDecimal valor = 200.50
        println valor
    }

    @Test
    void exercicio2() {
        Cliente c = new Cliente()
        c.setNome "Romulo"
        c.setData new Date()

        println( c.somar(10,10))
        println c.getNome() + " - " + c.getData()
    }

    @Test
    void exercicio3() {
        Cliente c = new Cliente()
        println c.getNome() + " - " + c.getData()

        Cliente c1 = new Cliente(nome:"Romulo")
        println c1.getNome() + " - " + c1.getData()

        Cliente c2 = new Cliente(data: new Date())
        println c2.getNome() + " - " + c2.getData()

        Cliente c3 = new Cliente(nome: "Romulo xx", data: new Date())
        println c3.getNome() + " - " + c3.getData()
    }

    @Test
    void exercicio4() {
        Cliente c3 = new Cliente(nome: "Romulo yy", data: new Date())
        println c3.getNome()
        println c3.getData()
        println c3["nome"]
        println c3["data"]

        c3["nome"] = "Andressa"

        println c3["nome"]
    }

    //direct filed acess
    @Test
    void exercicio5() {
        Produto p = new Produto("CD", 12.00)
        println p.nome
        p.valor = 15
        System.out.println(p.nome + " - " + p.valor)
    }

    //operador as
    @Test
    void exercicio6() {
        Xu c = new Xu(nome:"Maria Clara", data: new Date())
        println c.getNome() + " - " + c.getData()
    }

    //optional parameters
    @Test
    void exercicio7() {
        Venda v = new Venda()
        println(v.vender(100))
        println(v.vender(100, 15))
    }

    //array optional parameters
    @Test
    void exercicio8() {
        Somar soma = new Somar()
        println soma.somar(10)
        println soma.somar(10, 10)
        println soma.somar(10, 10, 10)
    }

    //sale navagator operator
    //operador? para evitar nullpointer execption
    @Test
    void exercicio9() {
        Cliente c = null;
        println c?.getNome()

        Cliente c2 = new Cliente()
        c2?.nome = "Meu nome"
        println c2?.nome
        println c2?.getNome()

    }

    //spread operator
    @Test
    void exercicio10() {
        List<String> colecao = new ArrayList<>()
        colecao.add("Romulo")
        colecao.add(null)
        colecao.add("Andressa")
        colecao.add("Maria Clara")
        colecao.add("Lucas")
        println colecao

        //no java
        List<String> colecaoMaiusculo = new ArrayList<>();
        for (String item : colecao) {
            if (item !=null) {
                colecaoMaiusculo.add item.toUpperCase()
            }
        }

        println colecaoMaiusculo

        //no groovy
        List<String> colecaoGroovy = new ArrayList<>();
        colecaoGroovy.add("Romulo")
        colecaoGroovy.add(null)
        colecaoGroovy.add("Andressa")
        colecaoGroovy.add("Maria Clara")
        colecaoGroovy.add("Lucas")

        colecaoGroovy = colecaoGroovy*.toUpperCase()
        println colecaoGroovy
    }

    //checked exeptions
    @Test
    void exercicio11() {
        URL url = null
        try {
            url = new URL("http://google.com.br")
        }catch (Exception e) {
            e.printStackTrace()
        }
        println url

        //utilizando dry
        URL url2 = new URL("http://google.com.br")
        println url2

    }

    //boolean avaluation
    @Test
    void exercicio12() {
        String nome = null
        //no java
        // if (nome != null) {
        //no groovy nao precisa digitar
        if (nome) {
            println true
        } else {
            println false
        }

        nome = "Romulo"
        if (nome) {
            println true
        } else {
            println false
        }

        int valor = 0;
        //no java
        //if (valor > 0)
        //no groovy
        if (valor) {
            println true
        } else {
            println false
        }

        List<String> colecao = new ArrayList<>()
        if (colecao) {
            println true
        } else {
            println false
        }

        List<String> colecao2 = new ArrayList<>()
        colecao2.add("Romulo")
        if (colecao) {
            println true
        } else {
            println false
        }
    }


    //operator overloading
    @Test
    void exercicio13() {
        //SINTAXE GROOBY
        // a[b] soma
        // <<
        //>>
        //++
        //--
        //+a
        //-a
        Nota n1 = new Nota(itens:2, valor: 20)
        Nota n2 = new Nota(itens:2, valor: 20)
        Nota n3 = n1.plus(n2)

        Nota n4 = n1 + n2

        println n3.getValor() + "- " + n3.itens

        n1++
        println n1.valor + " - " + n1.itens
    }


    @Test
    void exercicio13ponto2() {
        BigDecimal v = new BigDecimal(20) //no java
        BigDecimal v1 = 10; //no groovy

        println(v1)

        v1 = v1 + 1 //no groovy
        BigDecimal x = v1.add( new BigDecimal(1)) //no java

        println(v1)

        v1++

        println(v1)

        Date data  = new Date()
        println data

        data ++

        println data
        data --
        println data

    }

    //Trait
    @Test
    void exercicio13ponto3() {}

    //ATS transformations, ToString
    @Test
    void exercicio14() {
        Funcionario f = new Funcionario(nome: "Romulo", idade: 46, salario: 120 )
        println f.toString()
    }

    //ATS transformations, equals e HashCode
    @Test
    void exercicio15() {
        Funcionario2 f1 = new Funcionario2(nome: "Romulo", idade: 46, salario: 120 )
        Funcionario2 f2 = new Funcionario2(nome: "Romulo", idade: 46, salario: 120 )

        println f1.equals(f2)
        println f2.equals(f1)
    }

    //ATS transformations, Immutable
    @Test
    void exercicio16() {
        Pedido p = new Pedido(cliente: "Romulo", numero: 10)

        println p.cliente + " - " + p.numero
        println p
    }

    //ATS transformations, Singleton
    @Test
    void exercicio17() {
        Conexao.instance.valor = 10
        println Conexao.instance.valor

        Conexao con  = Conexao.instance;
        con.valor = 11
        println Conexao.instance.valor
    }

    //ATS transformations, Builder

    //Builder: nao tm construtor, nao tem get e set, usa um metodo estatico chamado builder para construir a classe
    @Test
    void exercicio18() {
        Comida comida = Comida.builder().fruta("marca").bebida("agua").doce("chocolate").build()
        println comida.bebida
        println comida.doce
        println comida.fruta
    }

    //def
    @Test
    void exercicio19() {
        def objeto = "meu nome" //vai transformar em uma String, eh o var
        println objeto.getClass()

        objeto = 10 //agora sera um inteiro
        println objeto.getClass()

        objeto = new Pedido(cliente: "romulo", numero: 10)
        println objeto.getClass()
    }

    //def
    @Test
    void exercicio20() {
        def teste = new cliente.Teste();
        def v1 = teste.metodoDef1(1,2)
        println v1
    }

    //for in
    @Test
    void exercicio21() {
        def colecao = new ArrayList<String>()
        colecao.add("romulo")
        colecao.add("Andressa")
        colecao.add("Maria Clara")
        colecao.add("Lucas")

        for (String item : colecao) {//no java
            println item
        }

        for (item in colecao) {//no groovy
            println item
        }
    }

    public int metodo(int v1, int v2) {
        v1 + v2 //nao precisa return eh groovy
    }

    //Closures
    @Test
    void exercicio22() {
        println metodo(10,10)

        //para criar uma clousers
        def metodo2 = {int v1, int v2 ->
            v1 + v2
        } //exatemente o que faz o metodo acima,soh que como closers

        println metodo2(20,20)
    }
    //programacao funcional
    //sintaxe {area de parametros -> "areaa do corpo"}
    //exemplo {int v1, int v2 -> v1 + v2 }

    @Test
    void exercicio23() {
        def imprimir = {String v ->
            String temp = v.trim().replace("a", "@")
            temp = temp.toUpperCase()
            temp
        }

        println imprimir(" Romulo ")
        println imprimir (" Teste ")
    }


    @Test
    void exercicio24() {
        def funcao = {v1, v2 ->
            v1 + v2
        }
        def r1 = funcao(5,5)
        println r1.class
        println r1

        def r2 = funcao("Romu","lo")
        println r2.class
        println r2
    }


    //repassar ponteiro
    @Test
    void exercicio25() {
        //Capitalize - no groovy coloca a primeira letra como maiusculo
        def limpeza ={texto -> texto.trim().replace("a", "@").replace(" ", "").capitalize()}
        def rel = new Relatorio()
        rel.emitir(" r o m u l o", limpeza)
    }

    //programacao funcional
    //o ultimo parametro eh dinamico
    @Test
    void exercicio26() {
        def rel = new Relatorio()
        rel.emitir("ROMULO") {
            v -> v + " neves"
        }
    }

    //it {def it >}
    @Test
    void exercicio27() {
        def rel = new Relatorio()
        rel.emitir("ROMULO") {
            it + " Neves"
        }

        rel.emitir("ROMULO") {
            it.reverse()
        }
    }

    //programacao funcional
    @Test
    void exercicio28() {
        Palco palco = new Palco()
        Cantor cantor =null

        def imp = {
            println "vou cantar"
        }
        cantor = imp
        cantor.cantar()
        palco.show(cantor)

        cantor = {println "agora vou cantar novamente"} //isso pq a interface tem apenas 1 metodo
        cantor.cantar()
    }

    //programacao funcional
    //implementacao de interfaces nao funcional
    //operador as
    @Test
    void exercicio29() {
        Torcida t = null;
        def vascaino = [ //quando tem 2 metodos tem que definir qual metodo
              pular : {println "vascaino pulando"},
              gritar : {p -> println "vascaino gritando"}
        ] as Torcida
        t = vascaino
        t.pular()
        t.gritar("vai.....")
    }

    //nao pode ser Test, pq vamos testar uma interface grafica
    @Test
    void exercicio30() {
        def tela = new Tela()
        tela.setVisible(true)
    }
}