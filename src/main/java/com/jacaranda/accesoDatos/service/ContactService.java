package com.jacaranda.accesoDatos.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.jacaranda.accesoDatos.model.Contact;
import com.jacaranda.accesoDatos.repository.ContactRepository;

@Service
public class ContactService {
	
	private final ContactRepository contactRepository;

	public ContactService(ContactRepository contactRepository) {
		super();
		this.contactRepository = contactRepository;
	}
	
	
	public List<Contact> listContacts() throws Exception{
		try {
			return contactRepository.findAll();
		}catch(Exception e) {
			throw new Exception("Error al cargar los contactos");
		}
	}

}
