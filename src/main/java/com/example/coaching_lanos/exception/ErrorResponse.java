package com.example.coaching_lanos.exception;

public record ErrorResponse(
		String timeesam,
		int status,
		String error,
		String message,
		String path
		)
{}
