package com.contact.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.contact.model.Contact;
@Repository
public interface ContactRepository extends JpaRepository<Contact, Integer>{

		//Pagination...
	
	@Query("from Contact as c where c.user.Id =:userId")
	public List<Contact> findByContactsByUser(@Param("userId") int userId);
		

}
