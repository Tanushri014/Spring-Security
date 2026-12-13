package excelr.assignment._9.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
	
	@GetMapping("/admin")
	public String adminReq() {
		return "admin";
	}

}
