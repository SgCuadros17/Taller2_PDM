package com.sebastian.upbtec

data class Producto (
    val nombre: String,
    val categoria: String,
    val precio: Double,
    var stock: Int,
){

}

fun List<Producto>.imprimirResultado() {
    this.forEach {
        println("""
        Producto: ${it.nombre}
        Categoria: ${it.categoria}
        Precio: ${it.precio}
        Stock: ${it.stock}
        -------------------------------------------
        """.trimIndent())
    }
}

fun obtenerDisponibles(lista: List<Producto>): List<Producto> {
    return lista.filter { it.stock > 0 }
}

fun obtenerCostosos(lista: List<Producto>): List<Producto> {
    return lista.filter { it.precio > 100.000 }
}

fun buscarProductos(lista: List<Producto>, criterio: (Producto) -> Boolean): List<Producto> {
    return lista.filter(criterio)
}


fun main (){
    val inventario = listOf(
        Producto ("Camisa AC", "Ropa", 99.900, 20),
        Producto ("Tenis Velez", "Calzado", 420.000, 30),
        Producto ("Reloj Rolex", "Accesorios", 900.000, 1),
        Producto ("Camiseta NIKE", "Ropa", 100.000, 0),
        Producto ("Reloj Casio", "Accesorios", 240.000, 0),
        Producto ("Jean LEVIS", "Ropa", 99.900, 12),
        Producto ("Tenis NIKE", "Calzado", 300.000, 8),
    )

    println("Productos Tienda: ")
    inventario.forEach {producto ->
        println("""
        Producto: ${producto.nombre}
        Categoria: ${producto.categoria}
        Precio: ${producto.precio}
        Stock: ${producto.stock}
        -------------------------------------------
        """.trimIndent())
    }

    println("Productos disponibles:\n-------------------------------------------")
    obtenerDisponibles(inventario).imprimirResultado()



    println("Productos costosos:\n-------------------------------------------")
    obtenerCostosos(inventario).imprimirResultado()

    println(""")
    Buscar productos por categoría
    Ingrese la categoría a buscar:
    """.trimIndent())
    val disponible = readln()
    buscarProductos(inventario) { it.categoria.equals(disponible, ignoreCase = true) }.imprimirResultado()



}

