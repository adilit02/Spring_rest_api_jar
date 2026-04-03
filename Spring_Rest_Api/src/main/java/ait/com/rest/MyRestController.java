package ait.com.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyRestController {

	@GetMapping("/one")
	public String getOne() {
		return "Hello Friends, How are you";
	}
}
