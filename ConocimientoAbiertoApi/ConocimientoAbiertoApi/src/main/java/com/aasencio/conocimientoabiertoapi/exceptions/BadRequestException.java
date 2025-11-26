package com.aasencio.conocimientoabiertoapi.exceptions;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String msg) { super(msg); }
}
