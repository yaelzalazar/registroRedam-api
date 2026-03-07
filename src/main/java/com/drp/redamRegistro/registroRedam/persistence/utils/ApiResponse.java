package com.drp.redamRegistro.registroRedam.persistence.utils;
import lombok.Data;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiResponse<T> {

    private boolean flag;
    private int status;
    private String message;
    private T data;
}
