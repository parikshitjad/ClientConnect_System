package com.ClientConnectSystem.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ClientConnectSystem.entity.Client;
import com.ClientConnectSystem.service.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {
	
	ClientService clientService;

	public ClientController(ClientService clientService) {
		super();
		this.clientService = clientService;
	}
	
	@PostMapping("/insert")
	public String insertclient(@RequestBody Client client) {
		
		String msg = clientService.insertClient(client);
		
		return msg;
	}
	
	@GetMapping("/get")
	public List<Client> getClientsList() {
		
		List<Client> list = clientService.getClientsList();
		return list;
		
	}
	
	@GetMapping("/{id}")
	public Client getClientById(@PathVariable int id) {
		
		return clientService.getClientById(id);
		
	}
	
	@PutMapping("/update")
	public String updateclient(@RequestBody Client client) {
		
		String msg = clientService.updateClient(client);
		
		return msg;
	}
	
	@DeleteMapping("/{id}")
	public String deleteclientbyid(@PathVariable int id) {
		
		String msg = clientService.deleteClientById(id);
		
		return msg;
	}
	
	@PostMapping
	public String insertmulticlients(@RequestBody List<Client> clients) {
		
		return clientService.insertMultiClients(clients);
	}
	
	@GetMapping("/byname/{firstName}")
	public List<Client> getClientByFirstName(@PathVariable String firstName) {
		
		return clientService.getClientByFirstName(firstName);
	}
	
	@GetMapping("/bylessthanage/{age}")
	public List<Client> getClientByLessThanAge(@PathVariable int age) {
		
		return clientService.getClientByLessThanAge(age);
	}
	
	@GetMapping("/byage/{age}")
	public List<Client> getClientByAge(@PathVariable int age){
		
		return clientService.getClientByAge(age);	
	}
	
	@GetMapping("/bylastname/{lastName}")
	public List<Client> getClientByLastName(@PathVariable String lastName) {
		
		return clientService.getClientByLastName(lastName);
	}
	
	@GetMapping("/byemail/{Email}")
	public List<Client> getClientByEmail(@PathVariable String Email) {
		
		return clientService.getClientByEmail(Email);
	}
	
	@PutMapping("/firstname/{id}")
	public String updateFirstName(@PathVariable int id, @RequestBody Map<String, String> request) {
		
		String firstName = request.get("firstname");
		
		return clientService.updateFirstName(id, firstName);
	}
	
	@PutMapping("/lastname/{id}")
	public String updateLastName(@PathVariable int id, @RequestBody Map<String, String> request) {
		
		String lastName = request.get("lastname");
		
		return clientService.updateLastName(id, lastName);
	}
	
	@PutMapping("/email/{id}")
	public String updateEmail(@PathVariable int id, @RequestBody Map<String, String> request) {
		
		String Email = request.get("email");
		
		return clientService.updateEmail(id, Email);
	}
	
	@PutMapping("/phonenumber/{id}")
	public String updatePhoneNumber(@PathVariable int id, @RequestBody Map<String, String> request) {
		
		String Phonenumber = request.get("phonenumber");
		
		return clientService.updatePhoneNumber(id, Phonenumber);
	}
	
	@PutMapping("/age/{id}")
	public String updateAge(@PathVariable int id, @RequestBody Map<String, Integer> request) {
		
		int Age = request.get("age");
		
		return clientService.updateAge(id, Age);
	}
	
	@GetMapping("/firstnames")
	public List<String> getClientFirstName() {
		
		return clientService.getClientFirstName();
	}
	
}
