package com.business.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

import com.business.entities.User;
import com.business.repositories.UserRepository;

@Component
public class UserServices 
{
	@Autowired
	private UserRepository userRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	public List<User> getAllUser()
	{
		List<User> users = (List<User>) this.userRepository.findAll();
		return users;
	}

	public User getUser(int id)
	{
		Optional<User> optional = this.userRepository.findById(id);
		if(optional.isPresent())
		{
			return optional.get();
		}
		return null;
	}

	public User getUserByEmail(String email)
	{
		return this.userRepository.findUserByUemail(email);
	}

	public void updateUser(User user,int id)
	{
		Optional<User> optional = this.userRepository.findById(id);
		if(optional.isPresent())
		{
			user.setU_id(id);
			if(user.getUpassword() != null && !user.getUpassword().isEmpty())
			{
				user.setUpassword(passwordEncoder.encode(user.getUpassword()));
			}
			else
			{
				user.setUpassword(optional.get().getUpassword());
			}
			this.userRepository.save(user);
		}
	}

	public void deleteUser(int id)
	{
		this.userRepository.deleteById(id);
	}

	public void addUser(User user)
	{
		if(user.getUpassword() != null && !user.getUpassword().isEmpty())
		{
			user.setUpassword(passwordEncoder.encode(user.getUpassword()));
		}
		this.userRepository.save(user);
	}

	public boolean validateLoginCredentials(String email,String password)
	{
		User user = this.userRepository.findUserByUemail(email);
		if(user != null && user.getUpassword() != null)
		{
			if(passwordEncoder.matches(password, user.getUpassword()))
			{
				return true;
			}
			if(user.getUpassword().equals(password))
			{
				user.setUpassword(passwordEncoder.encode(password));
				userRepository.save(user);
				return true;
			}
		}
		return false;
	}
}
