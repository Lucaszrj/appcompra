package lucas.Controller


import lucas.Dto.ListaCompraDTO
import lucas.Dto.ListaCompraInput
import lucas.Model.ItemLista
import lucas.Model.ListaCompra
import lucas.Service.ListaCompraService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/listas")
class ListaCompraController(
    private val listaCompraService: ListaCompraService
) {

//    @PostMapping
//    fun criar(@RequestBody lista: ListaCompra): ListaCompra {
//        return listaCompraService.criar(lista)
//    }

    @PostMapping
    fun criarListas(@RequestBody listasInput: List<ListaCompraInput>): List<ListaCompra> {
        return listasInput.map { input ->
            listaCompraService.criar(
                ListaCompra(
                    usuario = 5/* aqui você define o usuário logado ou um fixo */,
                    nome = input.nome,
                    itens = input.itens.map { itemInput ->
                        ItemLista(
                            lista = /* será setado pelo JPA no cascade */,
                            nome = itemInput.nome,
                            quantidade = itemInput.quantidade,
                            comprado = itemInput.comprado
                        )
                    }
                )
            )
        }
    }


    @GetMapping
    fun listarTodas(): List<ListaCompraDTO> {
        return listaCompraService.listarTodas()
    }
}

