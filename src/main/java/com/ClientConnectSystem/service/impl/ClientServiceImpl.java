package com.ClientConnectSystem.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ClientConnectSystem.dao.ClientDao;
import com.ClientConnectSystem.entity.Client;
import com.ClientConnectSystem.service.ClientService;

@Service
public class ClientServiceImpl implements ClientService {

	ClientDao clientDao;
	
	public ClientServiceImpl(ClientDao clientDao) {
		super();
		this.clientDao = clientDao;
	}

	@Override
	public String insertClient(Client client) {
		
		String msg = clientDao.insertClient(client);
		
		return msg;
	}

	@Override
	public List<Client> getClientsList() {
		
		List<Client> list =  clientDao.getClientsList();
		
		return list;
	}

	@Override
	public Client getClientById(int id) {
		
		Client client = clientDao.getClientById(id);
		
		return client;
	}

	@Override
	public String updateClient(Client client) {
		
		String msg = clientDao.updateClient(client);
		
		return msg;
	}

	@Override
	public String deleteClientById(int id) {
		
		String msg =  clientDao.deleteClientById(id);
		
		return msg;
	}

	@Override
	public String insertMultiClients(List<Client> clients) {
		
		return clientDao.insertMultiClients(clients);
	}

	@Override
	public List<Client> getClientByFirstName(String firstName) {
		
		return clientDao.getClientsByFirstName(firstName);
	}

	@Override
	public List<Client> getClientByLessThanAge(int age) {
		
		return clientDao.getClientByLessThanAge(age);
	}

	@Override
	public List<Client> getClientByAge(int age) {
		
		return clientDao.getClientByAge(age);
	}

	@Override
	public List<Client> getClientByLastName(String lastName) {
		
		return clientDao.getClientsByLastName(lastName);
	}

	@Override
	public List<Client> getClientByEmail(String Email) {
		
		return clientDao.getClientByEmail(Email);
	}

	@Override
	public String updateFirstName(int id, String firstname) {
		
		return clientDao.updateFirstName(id, firstname);
	}

	@Override
	public String updateLastName(int id, String lastname) {
		
		return clientDao.updateLastName(id, lastname);
	}

	@Override
	public String updateEmail(int id, String email) {
		
		return clientDao.updateEmail(id, email);
	}

	@Override
	public String updatePhoneNumber(int id, String phoneenumber) {
		
		return clientDao.updatePhoneNumber(id, phoneenumber);
	}

	@Override
	public String updateAge(int id, int age) {
		
		return clientDao.updateAge(id, age);
	}

	@Override
	public List<String> getClientFirstName() {
		
		return clientDao.getClientFirstNames();
	}
	
}
