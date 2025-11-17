package com.mycomp.firstapp.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.mycomp.firstapp.pojo.NumReq;

@RequestMapping("/myctrl")
@RestController
public class MyController {
	
	private Logger logger=LoggerFactory.getLogger(MyController.class);
	
	@GetMapping 
	public String getMethod() {
		return "Hello from Get method ";
	}


	@PostMapping("/postm/{path1}")
	@ResponseStatus(HttpStatus.CREATED)
	public ResponseEntity<String> method2(@RequestParam("v1") int v1 ,
			@RequestParam("v2") int v2,
			@RequestHeader("MyHeader") String MyHeader,
			@PathVariable("path1") String path1,
			@RequestBody NumReq NumReq) {
		String ResponseEntity = "Post MEthod Hello From Postmethod|"
				+"\n|Val1:" +v1+ 
				"\n|val2: "+v2+
				"\n|path1: "+path1+
				"\n|MyHeader: "+MyHeader+
				"\n||reqBody: "+NumReq;

		ResponseEntity<String>  responseEntity=
				new  ResponseEntity<>(ResponseEntity, HttpStatus.CREATED);


		return null; //ResponseEntity;
	}

}
