package devseniorproyectofinal.appjuegos.config;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import devseniorproyectofinal.appjuegos.exceptions.CategoryInUseException;
import devseniorproyectofinal.appjuegos.exceptions.ResourceNotFoundException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ProblemDetail handleIllegalArgumentException(IllegalArgumentException ex) {

        log.info("Se capturo la excepcion {}", ex.getClass().getName());

        var problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                "Errores en la validacion de los datos " + ex.getMessage());

        // Es un estandar cuando se tiene un link que redirige hacia
        // la vaidacion o informacion util para resover este error
        problemDetail.setType(URI.create("htpps://api.appHardSoftGames/errors/validation"));
        problemDetail.setTitle("Validacion de datos no validos");

        return problemDetail;
    }

    @ExceptionHandler(NullPointerException.class)
    public ProblemDetail handlerNullPointerException(NullPointerException ex) {

        log.info("Se capturo la excepcion {}", ex.getClass().getName());

        var problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Valor Null " + ex.getMessage());

        problemDetail.setType(URI.create("htpps://api.appHardSoftGames/errors/validation"));
        problemDetail.setTitle("Validacion de datos nulos");

        return problemDetail;
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ProblemDetail handlerNoResourceFoundException(NoResourceFoundException ex) {

        log.info("Se capturo la excepcion {}", ex.getClass().getName());

        var problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                "Valor nulo en la peticion o controller");

        problemDetail.setType(URI.create("htpps://api.appHardSoftGames/errors/validation"));
        problemDetail.setTitle("Validacion de datos nulos desde controller");

        return problemDetail;

    }

    @ExceptionHandler(RuntimeException.class)
    public ProblemDetail handlerRuntimeException(RuntimeException ex) {

        log.info("Se capturo la excepcion {}", ex.getClass().getName());

        var problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "Valor no encontrado " + ex.getMessage());

        problemDetail.setType(URI.create("htpps://api.appHardSoftGames/errors/validation"));
        problemDetail.setTitle("La validacion de datos no encontro el valor de referencia");

        return problemDetail;

    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ProblemDetail handlerResourceNotFoundException(ResourceNotFoundException ex) {

        log.info("Se capturo la excepcion {}", ex.getClass().getName());

        var problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.NOT_FOUND,
                "Valor no encontrado, " + ex.getMessage());

        problemDetail.setType(URI.create("htpps://api.appHardSoftGames/errors/validation"));
        problemDetail.setTitle("La validacion de datos no encontro el valor de referencia");
        problemDetail.setProperty("resourceName", ex.getResourceName());
        problemDetail.setProperty("fieldName", ex.getFieldName());
        problemDetail.setProperty("fieldValue", ex.getFieldValue());

        return problemDetail;
    }

    @ExceptionHandler(CategoryInUseException.class)
    public ResponseEntity<Map<String, String>> handleCategoryInUse(CategoryInUseException ex) {

        log.info("Se capturo la excepcion {}", ex.getClass().getName());

        Map<String, String> response = new HashMap<>();
        response.put("error", "Conflicto de integridad");
        response.put("message", ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(response);
    }

}
