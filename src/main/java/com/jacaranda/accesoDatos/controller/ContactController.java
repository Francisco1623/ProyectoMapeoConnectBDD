package com.jacaranda.accesoDatos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.jacaranda.accesoDatos.service.ContactService;

@Controller
public class ContactController {

	private final ContactService contactService;

	public ContactController(ContactService contactService) {
		super();
		this.contactService = contactService;
	}
	
	
	@GetMapping("/contact/list")
	public String listContact(Model model) {
		try {
			model.addAttribute("listContacts", contactService.listContacts());
		}catch(Exception e) {
			model.addAttribute("error", e.getMessage());
		}
		return "contact/listContact";
	}
	
	
	
}
