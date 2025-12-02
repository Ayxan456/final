package com.example.finalshop.exception;


import org.springframework.validation.BindingResult;

public class CustomException extends RuntimeException{
	
private BindingResult br;

public CustomException(String m) {
	
	super (m);
	
}

public CustomException(String m, BindingResult br) {
	
	super(m);
	this.br=br;
}

public BindingResult getBr() {
	
	return this.br;
}

}
