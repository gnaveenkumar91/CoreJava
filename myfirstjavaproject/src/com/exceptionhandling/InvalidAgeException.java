package com.exceptionhandling;

public class InvalidAgeException extends Throwable {
//	public class InvalidAgeException extends Exception
//public class InvalidAgeException extends Runtimeexception
	InvalidAgeException(String s) {
		super(s);
	}
}
