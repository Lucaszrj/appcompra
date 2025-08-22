package lucas.Repository

import lucas.Dto.LoginRequest
import lucas.Model.*
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.Query
import org.springframework.data.repository.query.Param

interface UsuarioRepository : JpaRepository<Usuario, Long> {

    @Query("SELECT * FROM Usuario WHERE nome ILIKE :nome", nativeQuery = true)
    fun buscarLogin(@Param("nome") nome: String): Usuario?

}



interface ListaCompraRepository : JpaRepository<ListaCompra, Long>{

//    @Query("SELECT * FROM Usuario WHERE nome ILIKE :nome", nativeQuery = true)
//    fun buscarLogin(@Param("nome") nome: String): LoginRequest?
}
interface ItemListaRepository : JpaRepository<ItemLista, Long>
interface CompraRepository : JpaRepository<Compra, Long>
interface ItemCompraRepository : JpaRepository<ItemCompra, Long>