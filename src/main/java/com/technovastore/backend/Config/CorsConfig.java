package com.technovastore.backend.Config;


// IMPORTS
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * ═══════════════════════════════════════════════════════════
 *  CONFIGURACIÓN CORS (Cross-Origin Resource Sharing)
 * ═══════════════════════════════════════════════════════════
 *
 * Esta clase configura CORS globalmente para toda la aplicación.
 *
 * ¿QUÉ HACE?
 * Permite que tu frontend (que estará en otro puerto o dominio)
 * pueda hacer peticiones HTTP a esta API sin que el navegador
 * las bloquee por seguridad.
 *
 * EJEMPLO DE BLOQUEO SIN CORS:
 * - Frontend en: http://localhost:3000
 * - API en: http://localhost:7000
 * - Navegador: "❌ Bloqueado por política CORS"
 *
 * CON ESTA CONFIGURACIÓN:
 * - Navegador: "✅ Permitido, CORS configurado correctamente"
 */
@Configuration  // ← Marca esta clase como una configuración de Spring
public class CorsConfig implements WebMvcConfigurer {

    // EXPLICACIÓN DE @Configuration:
    // - Le dice a Spring: "Esta clase contiene configuración"
    // - Spring la procesará al arrancar la aplicación
    // - Los métodos anotados con @Bean crean objetos que Spring gestiona

    // EXPLICACIÓN DE implements WebMvcConfigurer:
    // - Es una interfaz de Spring MVC
    // - Permite personalizar la configuración de Spring Web
    // - Tiene muchos métodos, pero solo necesitamos sobrescribir uno: addCorsMappings


    /**
     * Configura las reglas CORS
     *
     * Este método se ejecuta automáticamente cuando Spring Boot arranca
     */
    @Override
    public void addCorsMappings(CorsRegistry registry) {

        registry
                .addMapping("/api/**")  // ← 1. Aplica CORS a todas las rutas que empiecen con /api/
                .allowedOrigins("*")    // ← 2. Permite peticiones desde CUALQUIER origen
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")  // ← 3. Métodos HTTP permitidos
                .allowedHeaders("*")    // ← 4. Permite cualquier cabecera HTTP
                .allowCredentials(false);  // ← 5. No permite envío de cookies/credenciales

        // ════════════════════════════════════════════════════════════
        // EXPLICACIÓN LÍNEA POR LÍNEA:
        // ════════════════════════════════════════════════════════════

        // 1. addMapping("/api/**")
        //    - /** significa "cualquier ruta que empiece con /api/"
        //    - Ejemplos que SÍ aplican:
        //      * /api/productos
        //      * /api/usuarios/login
        //      * /api/pedidos/5
        //    - Ejemplos que NO aplican:
        //      * /hola
        //      * /test

        // 2. allowedOrigins("*")
        //    - "*" significa "desde cualquier origen"
        //    - Permite:
        //      * http://localhost:3000 (tu frontend en desarrollo)
        //      * http://localhost:4200 (si usas Angular)
        //      * https://miweb.com (en producción)
        //    - ⚠️ EN PRODUCCIÓN, deberías especificar dominios concretos:
        //      .allowedOrigins("https://miweb.com", "https://www.miweb.com")
        //      Usar "*" en producción es un riesgo de seguridad

        // 3. allowedMethods(...)
        //    - Especifica qué verbos HTTP están permitidos
        //    - GET: Leer datos
        //    - POST: Crear datos
        //    - PUT: Actualizar datos
        //    - DELETE: Eliminar datos
        //    - OPTIONS: Petición previa que hace el navegador para verificar CORS
        //
        //    ¿Qué es OPTIONS?
        //    Antes de enviar una petición POST o PUT, el navegador envía
        //    automáticamente una petición OPTIONS para preguntar:
        //    "¿Está permitido hacer POST desde mi origen?"
        //    Si la respuesta es sí, entonces envía la petición real.

        // 4. allowedHeaders("*")
        //    - Permite cualquier cabecera HTTP en la petición
        //    - Cabeceras comunes:
        //      * Content-Type: application/json (para enviar JSON)
        //      * Authorization: Bearer token123 (para autenticación)
        //      * Custom-Header: valor (cabeceras personalizadas)

        // 5. allowCredentials(false)
        //    - false: No permite enviar cookies ni credenciales de autenticación
        //    - true: Permitiría cookies (pero entonces NO puedes usar allowedOrigins("*"))
        //    - Para este proyecto básico, dejamos false
    }
}

