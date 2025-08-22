package lucas.Dto

data class ItemListaInput(
    val id: Long? = null,
    val nome: String,
    val quantidade: Double = 1.0,
    val comprado: Boolean = false
)

data class ListaCompraInput(
    val nome: String,
    val itens: List<ItemListaInput>
)
