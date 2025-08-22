package lucas

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class LucasappApplication

fun main(args: Array<String>) {
	runApplication<LucasappApplication>(*args)
}
