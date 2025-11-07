package com.contact.Service;

import java.util.List;

import com.contact.model.Contact;
import com.contact.model.User;

public interface ContactService {
	
	public Contact saveUserContact(Contact contact);
	
	public List<Contact> getAllContact();
	
	public Contact getByContactId(int cId);
	
	public Boolean deleteConatct(int cId);
	
	public void getContactWithPagination(int pageNo,int pageSize,String sortby,String sortDir);

}
