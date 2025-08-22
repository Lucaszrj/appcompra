package lucas.Model

import jakarta.persistence.*

@Entity
data class ItemCompra(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "compra_id", nullable = false)
    val compra_id: Compra,

    @ManyToOne
    @JoinColumn(name = "item_lista_id")
    val item_lista_id: ItemLista? = null,

    @Column(nullable = false)
    val nome: String,

    @Column
    val quantidade: Double = 0.0,
    @Column
    val precoUnitario: Double = 0.0
){ val subtotal: Double get() = quantidade * precoUnitario }
