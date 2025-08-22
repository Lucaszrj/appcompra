package lucas.Service


import lucas.Dto.*
import lucas.Model.ListaCompra
import lucas.Repository.ListaCompraRepository
import org.springframework.stereotype.Service

@Service
class ListaCompraService(
    private val listaCompraRepository: ListaCompraRepository
) {
    fun criar(lista: ListaCompra): ListaCompra = listaCompraRepository.save(lista)

   // fun listarTodas(): List<ListaCompra> = listaCompraRepository.findAll()
    fun listarTodas(): List<ListaCompraDTO> {
        val listas = listaCompraRepository.findAll() // busca todas as listas
        return listas.map { lista ->
            ListaCompraDTO(
                nome = lista.nome,
                itens = lista.itens.map { item ->
                    ItemListaDTO(
                        id = item.id,
                        nome = item.nome,
                        quantidade = item.quantidade,
                        comprado = item.comprado
                    )
                }
            )
        }
    }

}
