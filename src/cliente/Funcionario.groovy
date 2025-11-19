package cliente

import groovy.transform.ToString

@ToString(includeNames = true, excludes = "idade")
class Funcionario {
    String nome
    Integer idade
    Double salario
}
