package com.ClientConnectSystem.service;

import java.util.List;

import com.ClientConnectSystem.entity.Client;

public interface ClientService {
	
	String insertClient(Client client);
	
	List<Client> getClientsList();
	
	Client getClientById(int id);
	
	String updateClient(Client client);
	
	String deleteClientById(int id);
	
	String insertMultiClients(List<Client> clients);
	
	List<Client> getClientByFirstName(String firstName);
	
	List<Client> getClientByLessThanAge(int age);
	
	List<Client> getClientByAge(int age);
	
	List<Client> getClientByLastName(String lastName);
	
	List<Client> getClientByEmail(String Email);
	
	String updateFirstName(int id, String firstname);
	
	String updateLastName(int id, String lastname);
	
	String updateEmail(int id, String email);
	
	String updatePhoneNumber(int id, String phoneenumber);
	
	String updateAge(int id, int age);
	
	List<String> getClientFirstName();
}
