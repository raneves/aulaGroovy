package cliente

import groovy.transform.Immutable

@Immutable
class Pedido {
    String cliente
    Integer numero

    //Immutable, abstrai tosString, equals hashcode, gets sets
}
