package com.SK.exception;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;


@ControllerAdvice
public class GlobalExceptionHandler {

	public List<String> addMapValue(List<String> list ,String newField) {
		list.add(newField); 
		return list; 
	}
	
	@ExceptionHandler(value = MethodArgumentNotValidException.class)
	public ResponseEntity<ApiError> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
     
		Map <String , List<String>> errorsMap = new HashMap<>();  //Key value mantığı ile (Değişken ismi : Hatalar) tutuluyor 

	    for (FieldError fieldError : ex.getBindingResult().getFieldErrors()) {   //Tüm hataları yakalayıp bu hatalar içinde dönüyoruz böylece her birini teker teker işleyebileceğiz

	        String fieldName = fieldError.getField(); //Error Mesajının Alındığı Değişkenin Adını Döner
		if(errorsMap.containsKey(fieldName)) {
			errorsMap.put(fieldName, addMapValue(errorsMap.get(fieldName),fieldError.getDefaultMessage()));  //fieldError.getDefaultMessage() : Tanımladığınız Hataları Döner
			}
		else {
			errorsMap.put(fieldName,addMapValue(new ArrayList<>(), fieldError.getDefaultMessage())); //Önceden hata alınmamışsa önce hata tanımla
		}
		}
	    return ResponseEntity.badRequest().body(createApıError(errorsMap)); 
	}
	public <T> ApiError<T> createApıError(T errors){
		ApiError<T> apiError = new ApiError<>(); 
		apiError.setId(UUID.randomUUID().toString());
		apiError.setErrorDate(new java.util.Date());
		apiError.setErrorMessages(errors);
		return apiError; 
	}
	
	
}

