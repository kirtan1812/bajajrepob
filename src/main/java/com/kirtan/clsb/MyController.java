package com.kirtan.clsb;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
	
	@GetMapping("/apath")
	public List<String> retLi(){
		List<String> li = new ArrayList<>();
		for(int i = 0; i < 101; i++) {
			li.add("Square = "+Math.pow(i, 2));
		}
		return li;
	}
}
