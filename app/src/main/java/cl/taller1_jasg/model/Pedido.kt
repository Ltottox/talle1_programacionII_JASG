package cl.taller1_jasg.model
    //la clase representa un pedido en el restaurante
class Pedido {
    //lista mutable que almacena pares de platillo y cantidad
    private val platillos = mutableListOf<Pair<Platillo, Int>>()

    //Agrega un platillo al pedido con su cantidad correspondiente.
    fun agregarPlatillo(platillo: Platillo, cantidad: Int) {
        platillos.add(Pair(platillo, cantidad))
    }
    // Calcula el subtotal sumando todos los items del pedido actual
    fun calcularSubtotal(): Int {
        return platillos.sumOf { it.first.precio * it.second }
    }
    //Calcula la propina (10%) sobre el subtotal del pedido.
    fun calcularPropina(): Int {
        return (calcularSubtotal() * 0.1).toInt()
    }
    // Si conPropina es true, suma el subtotal más la propina calculada.
    fun calcularTotal(conPropina: Boolean): Int {
        val subtotal = calcularSubtotal()
        return if (conPropina) {
            subtotal + calcularPropina()
        } else {
            subtotal
        }
    }
    //para limpiar los items del pedido
    fun limpiar() {
        platillos.clear()
    }
    //metodo para agregar pastel de choclo directamente y cantidad de platos solicitados
    fun agregarPastelDeChoclo(cantidad: Int) {
        agregarPlatillo(Platillo("Pastel de Choclo", 12000), cantidad)
    }
    // los mismo que el metodo anterior
    fun agregarCazuela(cantidad: Int) {
        agregarPlatillo(Platillo("Cazuela", 10000), cantidad)
    }
}