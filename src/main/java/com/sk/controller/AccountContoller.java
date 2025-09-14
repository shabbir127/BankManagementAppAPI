package com.sk.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sk.entity.Account;

@RestController
@RequestMapping("/account")
public class AccountContoller {

	
	@PostMapping("/create")
	public Account createAccount(@RequestBody Account account) 
	{
		
		return null;
	}
	 
	
}
