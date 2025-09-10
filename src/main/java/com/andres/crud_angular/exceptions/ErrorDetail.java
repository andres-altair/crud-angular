package com.andres.crud_angular.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ErrorDetail {
    LocalDateTime timestamp;
    String message;
    String path;
    String errorCode;

}
