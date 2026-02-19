package br.com.security.exception;

import java.util.List;

public record ApiError(String message, List<String> errors) {
}
