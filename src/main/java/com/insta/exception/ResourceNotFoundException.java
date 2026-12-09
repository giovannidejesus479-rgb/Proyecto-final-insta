package com.insta.exception;

public class ResourceNotFoundException extends RuntimeException {
    private final String codigo;

    public ResourceNotFoundException(String codigo, String mensaje) {
        super(mensaje);
        this.codigo = codigo;
    }

    public String getCodigo() {
        return codigo;
    }
}
