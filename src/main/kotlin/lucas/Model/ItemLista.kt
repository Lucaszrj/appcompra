package lucas.Model

import jakarta.persistence.*

@Entity
data class ItemLista(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Int = 0,

    @ManyToOne
    @JoinColumn(name = "lista_id", nullable = false)
    val lista: ListaCompra,

    @Column(nullable = false)
    val nome: String,

    val quantidade: Double = 1.0,

    val comprado: Boolean = false
)
