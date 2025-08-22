package lucas.Dto


data class RegisterRequest(
    val nome: String,
    val email: String,
    val senha: String
)

data class LoginRequest(
    val nome: String,
    //val email: String?,
    val senha: String
)

data class AuthResponse(
    val token: String
)
