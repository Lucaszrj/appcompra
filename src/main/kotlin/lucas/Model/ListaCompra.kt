package lucas.Model

import jakarta.persistence.*

@Entity
data class ListaCompra(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    val usuario: Usuario,

    @Column(nullable = false)
    val nome: String,

    @Column
    val usado: Boolean = false,

    @OneToMany(
        mappedBy = "lista",      // campo na entidade ItemLista
        fetch = FetchType.LAZY,  // ou EAGER se quiser carregar junto
        cascade = [CascadeType.ALL]
    )
    val itens: List<ItemLista> = mutableListOf()
)
