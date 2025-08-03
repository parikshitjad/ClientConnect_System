package com.ClientConnectSystem.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.ClientConnectSystem.entity.Client;

@Repository
public class ClientDao {
	
	//@Autowired
	SessionFactory sf;

	public ClientDao(SessionFactory sf) {
		super();
		this.sf = sf;
	}

	public String insertClient(Client client) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		ss.save(client);
		tr.commit();
		ss.close();
		
		return "Client insert Successfully";
	}
	
	public List<Client> getClientsList() {
		
		Session ss = sf.openSession();
		return ss.createQuery("from Client").list();
		
	}
	
	public Client getClientById(int id) {
		
		Session ss = sf.openSession();
		Client client = ss.get(Client.class, id);
		
		return client;
	}
	
	public String updateClient(Client client) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		ss.update(client);
		tr.commit();
		ss.close();
		
		return "Client Updated Successfully";
	}
	
	public String deleteClientById(int id) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Client client = ss.get(Client.class, id);
		ss.delete(client);
		tr.commit();
		ss.close();
		
		return "Client Deleted Successfully";
	}
	
	public String insertMultiClients(List<Client> clients) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		for(Client client: clients) {
			ss.save(client);
		}
		tr.commit();
		ss.close();

		return "Clients are inserted successfully";
	}
	
	public List<Client> getClientsByFirstName(String firstName) {
		
		Session ss = sf.openSession();
		//Query<Client> clients = ss.createQuery("from Client c where c.firstName=:firstName", Client.class);
		Query<Client> clients = ss.createQuery("from Client c where c.firstname = :firstname", Client.class);
		clients.setParameter("firstname", firstName);
		List<Client> list = clients.list();
		
		return list;
	}
	
	public List<Client> getClientByLessThanAge(int age) {
		
		Session ss = sf.openSession();
		Query<Client> clients =  ss.createQuery("from Client c where c.age<:age", Client.class);
		clients.setParameter("age", age);
		List<Client> list = clients.list();
		
		return list;
	}
	
	public List<Client> getClientByAge(int age) {
		
		String hql = "from Client c where c.age=:age";
		Session ss = sf.openSession();
		Query<Client> clients = ss.createQuery(hql, Client.class);
		clients.setParameter("age", age);
		List<Client> list = clients.list();
		
		return list;
	}
	
	public List<Client> getClientsByLastName(String lastName) {
		
		String hql = "from Client c where c.lastname = :lastname";
		Session ss = sf.openSession();
		Query<Client> clients = ss.createQuery(hql, Client.class);
		clients.setParameter("lastname", lastName);
		List<Client> list = clients.list();
		
		return list;
	}
	
	public List<Client> getClientByEmail(String Email) {
		
		String hql = "from Client c where c.email = :email";
		Session ss = sf.openSession();
		Query<Client> clients = ss.createQuery(hql, Client.class);
		clients.setParameter("email", Email);
		List<Client> list = clients.list();
		
		return list;
	}
	
	public String updateFirstName(int id, String firstname) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Client client = ss.get(Client.class, id);
		client.setFirstname(firstname);
		tr.commit();
		ss.close();
		
		return "Firstname updated successfully";
	}
	
	public String updateLastName(int id, String lastname) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Client client = ss.get(Client.class, id);
		client.setLastname(lastname);
		tr.commit();
		ss.close();
		
		return "Lastname updated successfully";
	}
	
	public String updateEmail(int id, String email) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Client client = ss.get(Client.class, id);
		client.setEmail(email);
		tr.commit();
		ss.close();
		
		return "Email updated successfully";
	}
	
	public String updatePhoneNumber(int id, String phonenumber) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Client client = ss.get(Client.class, id);
		client.setPhonenumber(phonenumber);
		tr.commit();
		ss.close();
		
		return "PhoneNumber updated successfully";
	}
	
	public String updateAge(int id, int age) {
		
		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Client client = ss.get(Client.class, id);
		client.setAge(age);
		tr.commit();
		ss.close();
		
		return "Age updated successfully";
	}
	
	public List<String> getClientFirstNames() {
		
		Session ss = sf.openSession();
		return ss.createQuery("select c.firstname from Client c").list();
		
	}
}
