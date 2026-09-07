//um record para padronizar a resposta de erro em JSON.
package br.com.c4rola.exception;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String message, String details) {}