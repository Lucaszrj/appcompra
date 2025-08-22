package lucas.Model

import jakarta.persistence.*

@Entity
data class Compra(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    val usuario_id: Usuario,

    @ManyToOne
    @JoinColumn(name = "lista_id")
    val lista_id: ListaCompra? = null,

    @Column
    val total: Double = 0.0
)
