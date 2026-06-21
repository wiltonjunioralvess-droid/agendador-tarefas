package com.wilton.agendador.tarefas.Infrastructute.Exceptions;

import javax.security.sasl.AuthenticationException;

public class UnauthorizedException extends AuthenticationException {


    public UnauthorizedException(String mensagem) {
        super(mensagem);
    }

    public UnauthorizedException(String mensagem, Throwable throwable) {

        super(mensagem, throwable);
    }
}

