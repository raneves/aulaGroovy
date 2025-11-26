package cliente

class Relatorio {
    //void emitir (def clinete, def cabecalho) {
   //
    //}

    void emitir (cliente, cabecalho) {
        def rel = cabecalho(cliente)
        println  "Relatorio de vendas: "+rel + "********"
    }
}
