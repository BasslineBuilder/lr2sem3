package com.example.lab2_rest_service.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class Request {

    @NotBlank(message = "UID не может быть пустым")
    @Size(max = 32, message = "UID не может быть длиннее 32 символов")
    private String uid;

    @NotBlank(message = "OperationUID не может быть пустым")
    @Size(max = 32, message = "OperationUID не может быть длиннее 32 символов")
    private String operationUid;

    private String systemName;

    @NotBlank(message = "SystemTime не может быть пустым")
    private String systemTime;

    private String source;

    @Min(value = 1, message = "CommunicationId должен быть не меньше 1")
    @Max(value = 100000, message = "CommunicationId должен быть не больше 100000")
    private Integer communicationId;

    private Integer templateId;
    private Integer productCode;
    private Integer smsCode;
}