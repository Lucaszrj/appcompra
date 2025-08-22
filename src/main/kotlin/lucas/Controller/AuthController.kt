package lucas.Controller



import lucas.Dto.*
import lucas.Service.AuthService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/auth")
class AuthController(
    private val authService: AuthService
) {

    @PostMapping("/register")
    fun register(@RequestBody request: RegisterRequest): String {
        val user = authService.register(request)
        return "Usuário ${user.nome} registrado com sucesso!"
    }

    @PostMapping("/login")
    fun login(@RequestBody request: LoginRequest): AuthResponse {
        val token = authService.login(request)
        return AuthResponse(token)
    }
}
