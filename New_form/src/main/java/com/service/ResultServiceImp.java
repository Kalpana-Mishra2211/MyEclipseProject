package com.service;

import org.springframework.stereotype.Service;

@Service
public class ResultServiceImp implements ResultService {

	@Override
	public String ResultCalculate(String userName, String secondName) {
		char ret;
		int Count=(userName+secondName).toCharArray().length;
		int Formula="FLAME".toCharArray().length;
		int rem=Count%Formula;
		
		if(rem==0) {
			ret='F';
		}
		else {
			ret="FLAME".charAt(rem);
		}
		
		String result=finalResult(ret);
		return result;
	}

	private String finalResult(char ret) {
	
	String value=null;
	
	if(ret=='F'){
		value="Friend";
	}
	else if(ret=='L'){
		value="Love";
	}
	else if(ret=='A'){
		value="Affection";
	}
	else if(ret=='M'){
		value="Marriage";
	}
	else if(ret=='E'){
		value="Enimy";
	}
		return value;
	}

}
