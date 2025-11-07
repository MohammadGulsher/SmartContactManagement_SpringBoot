package com.contact.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.contact.Repository.UserRepository;
import com.contact.model.User;
@Service
public class UserServiceImpl implements UserService{


	@Autowired
	private UserRepository userRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;
	@Override
	public User saveUser(User user) {
		// TODO Auto-generated method stub
		String pass=passwordEncoder.encode(user.getPassword());
		user.setPassword(pass);
		user.setRole("ROLE_USER");
		user.setEnable(true);
		user.setImageUrl("Default.jpg");
		return userRepository.save(user);
	}

}
