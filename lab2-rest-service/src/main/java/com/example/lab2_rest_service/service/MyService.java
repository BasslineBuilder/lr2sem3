package com.example.lab2_rest_service.service;

import com.example.lab2_rest_service.exception.UnsupportedCodeException;
import com.example.lab2_rest_service.exception.ValidationFailedException;
import com.example.lab2_rest_service.model.Request;
import com.example.lab2_rest_service.model.Response;

public interface MyService {
    Response processRequest(Request request) throws ValidationFailedException, UnsupportedCodeException;
}