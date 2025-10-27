package com.example.demo.exception;

public class ScheduleGenerationException extends RuntimeException {

	public ScheduleGenerationException(String message) {
		super(message);
	}

	public ScheduleGenerationException(String message, Throwable cause) {
		super(message, cause);
	}

}
