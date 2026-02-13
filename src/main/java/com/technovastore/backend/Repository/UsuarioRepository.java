package com.technovastore.backend.Repository;

import com.technovastore.backend.Entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * ═══════════════════════════════════════════════════════════
 *  REPOSITORIO DE USUARIOS
 * ═══════════════════════════════════════════════════════════
 *
 * Esta interfaz proporciona acceso a la tabla Usuario en MySQL
 *
 * Al extender JpaRepository, obtienes GRATIS estos métodos:
 * - findAll() → SELECT * FROM Usuario
 * - findById(id) → SELECT * FROM Usuario WHERE id_usuario = ?
 * - save(usuario) → INSERT o UPDATE
 * - deleteById(id) → DELETE FROM Usuario WHERE id_usuario = ?
 * - count() → SELECT COUNT(*) FROM Usuario
 *
 * Además, aquí definimos métodos personalizados
 */
@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // ════════════════════════════════════════════════════════════
    // MÉTODO 1: Buscar por email
    // ════════════════════════════════════════════════════════════

    /**
     * Busca un usuario por su email
     *
     * Spring Data JPA genera automáticamente la consulta:
     * SELECT * FROM Usuario WHERE email = ?
     *
     * @param email Email del usuario
     * @return Optional<Usuario> (puede estar vacío si no existe)
     *
     * EJEMPLO DE USO:
     * Optional<Usuario> usuario = usuarioRepository.findByEmail("admin@technova.com");
     * if (usuario.isPresent()) {
     *     Usuario u = usuario.get();
     *     System.out.println(u.getNombre());
     * }
     */
    Optional<Usuario> findByEmail(String email);

    // EXPLICACIÓN DEL NOMBRE DEL MÉTODO:
    // findBy + Email
    //   ↑       ↑
    //   |       └─ Nombre del campo en la clase Usuario
    //   └─ Operación (buscar)
    //
    // Spring Data JPA lee este nombre y genera el SQL automáticamente


    // ════════════════════════════════════════════════════════════
    // MÉTODO 2: Verificar si existe un email
    // ════════════════════════════════════════════════════════════

    /**
     * Verifica si existe un usuario con ese email
     *
     * Spring Data JPA genera:
     * SELECT COUNT(*) > 0 FROM Usuario WHERE email = ?
     *
     * @param email Email a verificar
     * @return true si existe, false si no
     *
     * EJEMPLO DE USO:
     * if (usuarioRepository.existsByEmail("nuevo@ejemplo.com")) {
     *     System.out.println("Este email ya está registrado");
     * } else {
     *     // Puede registrarse
     * }
     */
    boolean existsByEmail(String email);

    // EXPLICACIÓN DEL NOMBRE:
    // existsBy + Email
    //    ↑        ↑
    //    |        └─ Campo a verificar
    //    └─ Operación (existe)


    // ════════════════════════════════════════════════════════════
    // MÉTODO 3: Login con contraseña hasheada (SHA2)
    // ════════════════════════════════════════════════════════════

    /**
     * Busca usuario por email y contraseña hasheada con SHA2
     *
     * IMPORTANTE:
     * Tu base de datos guarda las contraseñas con SHA2(password, 256)
     * Por eso necesitamos una consulta SQL nativa que use SHA2
     *
     * @param email Email del usuario
     * @param password Contraseña en texto plano (se hasheará con SHA2 en la query)
     * @return Optional<Usuario> con el usuario si las credenciales son correctas
     *
     * EJEMPLO DE USO:
     * Optional<Usuario> usuario = usuarioRepository.findByEmailAndPasswordHashed(
     *     "admin@technova.com",
     *     "adc"
     * );
     *
     * if (usuario.isPresent()) {
     *     // Login exitoso
     *     String rol = usuario.get().getRol();
     * } else {
     *     // Credenciales incorrectas
     * }
     */
    @Query(value = "SELECT * FROM Usuario WHERE email = :email AND password = SHA2(:password, 256)", nativeQuery = true)
    Optional<Usuario> findByEmailAndPasswordHashed(
            @Param("email") String email,
            @Param("password") String password
    );

    // EXPLICACIÓN DETALLADA:
    //
    // @Query(value = "...", nativeQuery = true)
    // ↑
    // └─ Indica que vamos a escribir SQL nativo (de MySQL)
    //    en lugar de dejar que Spring Data JPA lo genere
    //
    // ¿Por qué SQL nativo?
    // Porque necesitamos usar SHA2(), que es una función de MySQL
    // Spring Data JPA no puede generar esto automáticamente
    //
    // SELECT * FROM Usuario
    // WHERE email = :email AND password = SHA2(:password, 256)
    //                ↑                           ↑
    //                |                           └─ Hashea la contraseña con SHA2
    //                └─ Parámetros nombrados
    //
    // @Param("email") String email
    //         ↑              ↑
    //         |              └─ Parámetro del método Java
    //         └─ Vincula con :email en la consulta SQL
    //
    // FLUJO COMPLETO:
    // 1. Usuario envía email="admin@..." y password="adc"
    // 2. Este método ejecuta:
    //    SELECT * FROM Usuario
    //    WHERE email = 'admin@...'
    //    AND password = SHA2('adc', 256)
    // 3. MySQL calcula SHA2('adc', 256) y lo compara con la BD
    // 4. Si coincide, devuelve el usuario
    // 5. Si no, devuelve vacío (Optional.empty())
}