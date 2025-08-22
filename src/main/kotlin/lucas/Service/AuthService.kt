package lucas.Service


import lucas.Dto.*
import lucas.Model.Usuario
import lucas.Repository.UsuarioRepository
import lucas.Config.*
import org.springframework.http.HttpStatus
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.web.server.ResponseStatusException

@Service
class AuthService(
    private val usuarioRepository: UsuarioRepository,
    private val jwtUtil: JwtUtil
) {

    fun register(request: RegisterRequest): Usuario {
        // Armazena a senha em texto puro
        val usuario = Usuario(
            nome = request.nome,
            email = request.email,
            senha = request.senha
        )
        return usuarioRepository.save(usuario)
    }

    fun login(request: LoginRequest): String {
        val usuario = usuarioRepository.buscarLogin(request.nome)
            ?: throw ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado")

        // Verifica a senha em texto puro
        if (request.senha != usuario.senha) {
            throw ResponseStatusException(HttpStatus.UNAUTHORIZED, "Senha inválida")
        }

        return jwtUtil.generateToken(usuario.nome)
    }
}
