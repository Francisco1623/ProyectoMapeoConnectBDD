package com.jacaranda.accesoDatos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.jacaranda.accesoDatos.model.Person;
import com.jacaranda.accesoDatos.service.ContactService;
import com.jacaranda.accesoDatos.service.PersonService;

@Controller
public class ContactController {

	private final ContactService contactService;
	private final PersonService personService;

	public ContactController(ContactService contactService, PersonService personService) {
		super();
		this.contactService = contactService;
		this.personService = personService;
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
	
	
	@GetMapping("/getContactList")
	public String getlistContact(Model model, @RequestParam Integer id) {
		try {
			Person p = personService.findById(id);
			if(p!=null) {
				model.addAttribute("listContacts", p.getListContacts());
			}
		}catch(Exception e) {
			model.addAttribute("error", e.getMessage());
		}
		return "contact/listContact";
	}
	
	
	
}
