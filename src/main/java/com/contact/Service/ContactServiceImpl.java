package com.contact.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import com.contact.Repository.ContactRepository;
import com.contact.model.Contact;
import com.contact.model.User;


@Service
public class ContactServiceImpl implements ContactService{

	@Autowired
	private ContactRepository contactRepository;
	
	@Override
	public Contact saveUserContact(Contact contact) {
		
		Contact c=contactRepository.save(contact);
		return c;
	}

	@Override
	public List<Contact> getAllContact() {
		return contactRepository.findAll();
	}

	@Override
	public Contact getByContactId(int cId) {
		return contactRepository.findById(cId).orElse(null);
	}

	@Override
	public Boolean deleteConatct(int cId) {
		Contact contact1=contactRepository.findById(cId).orElse(null);
		if(!ObjectUtils.isEmpty(contact1))
		{
			contactRepository.delete(contact1);
			return true;
		}
		return false;
	}

	@Override
	public void getContactWithPagination(int pageNo, int pageSize, String sortby, String sortDir) {
		Pageable pageable=PageRequest.of(pageNo, pageSize);
		Page<Contact> page1=contactRepository.findAll(pageable);
		
	}

}
