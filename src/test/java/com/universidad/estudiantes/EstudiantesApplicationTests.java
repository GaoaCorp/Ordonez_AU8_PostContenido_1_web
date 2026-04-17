package com.universidad.estudiantes;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Verifica que el contexto de Spring Boot se carga correctamente.
 * Usa el perfil 'dev' para levantar H2 en memoria en lugar de MySQL,
 * asi los tests no requieren una base de datos instalada.
 */
@SpringBootTest
@ActiveProfiles("dev")
class EstudiantesApplicationTests {

    @Test
    void contextLoads() {
        // Si algun bean falla en construirse el test falla.
    }
}
