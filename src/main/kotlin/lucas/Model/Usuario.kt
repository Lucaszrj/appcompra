package lucas.Model

import jakarta.persistence.*

@Entity
data class Usuario(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    @Column(nullable = false)
    val nome: String,

    @Column(unique = true)
    val email: String?,

    @Column(nullable = false)
    val senha: String
)
