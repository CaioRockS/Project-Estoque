package com.github.CaioRockS.estoque_api.infra.handlers;

import com.github.CaioRockS.estoque_api.common.exceptions.RegistroNaoEncontradoException;
import com.github.CaioRockS.estoque_api.common.exceptions.ValidationException;
import com.github.CaioRockS.estoque_api.common.validation.CampoInvalido;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import java.time.LocalDateTime;
import java.util.Map;

// Trata exceções dos controllers e transforma cada uma em uma resposta HTTP.
@RestControllerAdvice
public class GlobalExceptionHandlers {

    // Trata erros de validação lançados manualmente pelo serviço.
    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<?> handleValidationException(ValidationException e) {
        var status = HttpStatus.UNPROCESSABLE_CONTENT;

        // Monta o corpo JSON da resposta com horário, status e erros.
        var body = Map.of(
                "timestamp", LocalDateTime.now(),
                "status", status.value(),
                "error", e.getMessage(),
                "camposInvalidos", e.getCamposInvalidos()
        );

        return ResponseEntity.status(status).body(body);
    }

    // Trata erros gerados pelas anotações de validação, como @NotBlank.
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleMethodArgumentNotValidException(
            MethodArgumentNotValidException e) {

        // Converte cada erro do Spring para o formato CampoInvalido.
        var camposInvalidos = e.getFieldErrors()
                .stream()
                .map(fe -> new CampoInvalido(
                        fe.getField(),
                        fe.getDefaultMessage()
                ))
                .toList();

        var status = HttpStatus.UNPROCESSABLE_CONTENT;

        // Monta o corpo JSON com a lista de erros encontrados.
        var body = Map.of(
                "timestamp", LocalDateTime.now(),
                "status", status.value(),
                "error", e.getMessage(),
                "camposInvalidos", camposInvalidos
        );

        return ResponseEntity.status(status).body(body);
    }

    // Trata a exceção de registro inexistente e responde com HTTP 404.
    @ExceptionHandler(RegistroNaoEncontradoException.class)
    public ResponseEntity<?> handleRegistroNaoEncontradoException(
            RegistroNaoEncontradoException e) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(Map.of(
                        "timestamp", LocalDateTime.now(),
                        "status", HttpStatus.NOT_FOUND.value(),
                        "error", e.getMessage(),
                        "camposInvalidos", e.getMessage()
                ));
    }
}