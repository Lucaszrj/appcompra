package lucas.Dto

data class ItemListaDTO(
    val id: Int,
    val nome: String,
    val quantidade: Double,
    val comprado: Boolean
)

data class ListaCompraDTO(
    val nome: String,
    val itens: List<ItemListaDTO>
)
