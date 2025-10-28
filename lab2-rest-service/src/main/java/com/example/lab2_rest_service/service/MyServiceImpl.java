package com.example.lab2_rest_service.service;

import com.example.lab2_rest_service.model.Request;
import com.example.lab2_rest_service.model.Response;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class MyServiceImpl implements MyService {

    @Override
    public Response processRequest(Request request) { // УБРАЛ throws Exception
        // Простая версия - сначала сделаем базовую работу
        Response response = new Response();

        // Заполняем ответ данными из запроса
        response.setUid(request.getUid());
        response.setOperationUid(request.getOperationUid());
        response.setSystemTime(new Date().toString());

        // Всегда успех для тестирования
        response.setCode("success");
        response.setErrorCode("");
        response.setErrorMessage("");

        System.out.println("✅ Запрос обработан успешно!");
        System.out.println("   UID: " + request.getUid());
        System.out.println("   OperationUID: " + request.getOperationUid());

        return response;
    }
}