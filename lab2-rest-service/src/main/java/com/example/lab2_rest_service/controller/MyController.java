package com.example.lab2_rest_service.controller;

import com.example.lab2_rest_service.model.Request;
import com.example.lab2_rest_service.model.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import java.util.Date;
import java.util.stream.Collectors;

@RestController
public class MyController {

    @PostMapping("/feedback")
    public ResponseEntity<Response> feedback(@Valid @RequestBody Request request, BindingResult bindingResult) {

        System.out.println("=== ПОЛУЧЕН ЗАПРОС ===");
        System.out.println("UID: '" + request.getUid() + "'");
        System.out.println("Есть ошибки валидации: " + bindingResult.hasErrors());

        // Проверяем ошибки валидации
        if (bindingResult.hasErrors()) {
            System.out.println("ОШИБКИ ВАЛИДАЦИИ:");
            for (FieldError error : bindingResult.getFieldErrors()) {
                System.out.println(" - " + error.getField() + ": " + error.getDefaultMessage());
            }

            Response errorResponse = new Response();
            errorResponse.setUid(request.getUid() != null ? request.getUid() : "empty");
            errorResponse.setOperationUid(request.getOperationUid() != null ? request.getOperationUid() : "empty");
            errorResponse.setSystemTime(new Date().toString());
            errorResponse.setCode("failed");
            errorResponse.setErrorCode("ValidationException");

            // Собираем все ошибки в одно сообщение
            String errorMessage = bindingResult.getFieldErrors().stream()
                    .map(error -> error.getField() + ": " + error.getDefaultMessage())
                    .collect(Collectors.joining("; "));
            errorResponse.setErrorMessage("Ошибка валидации: " + errorMessage);

            return new ResponseEntity<>(errorResponse, HttpStatus.BAD_REQUEST);
        }

        // Если валидация прошла успешно
        System.out.println("=== ВАЛИДАЦИЯ ПРОЙДЕНА ===");

        Response response = new Response();
        response.setUid(request.getUid());
        response.setOperationUid(request.getOperationUid());
        response.setSystemTime(new Date().toString());
        response.setCode("success");
        response.setErrorCode("");
        response.setErrorMessage("");

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}