package com.SK.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiError<T> {
	
	private	String id; 
	
	private	java.util.Date errorDate; 
	
	private	T ErrorMessages; 
	
}
