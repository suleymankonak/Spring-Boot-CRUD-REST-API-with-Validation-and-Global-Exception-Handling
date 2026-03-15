package com.SK.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Getter
public class DtoEmployeeIU {

	@NotNull(message =  "Bir Değer Verin Lütfen")
	@NotEmpty(message = "Bir Değer Vermelisiniz Efendim")
	@NotBlank(message = "Bir Değer Verin Lütfen")

	String userName; 
	
	@NotNull(message =  "Bir Değer Verin Lütfen")
	@NotEmpty(message = "Bir Değer Vermelisiniz Efendim")
	@NotBlank(message = "Bir Değer Verin Lütfen")
	@Size(min = 3 , max = 20)
	String userLastName;
	
	@NotNull(message =  "Bir Değer Verin Lütfen") //Not Empty ve Blank kullanma
	@Min(value =  3 ,message = "En Az Üç Karakter") //Min Max String için kullanma
	@Max(value =  20)
	Integer userAge; 
	
//	@Email(message = "Email Formatında Yazınız")
}
