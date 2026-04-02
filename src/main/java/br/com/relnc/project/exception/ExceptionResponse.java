package br.com.relnc.project.exception;

import java.util.Date;

public record ExceptionResponse(Date timestamp, String message, String details) {}
