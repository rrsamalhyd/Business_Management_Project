package com.business.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import com.business.entities.Admin;
import com.business.repositories.AdminRepository;

@Component
public class AdminServices
{
	@Autowired
	private AdminRepository adminRepository;

	@Autowired
	private BCryptPasswordEncoder passwordEncoder;

	public List<Admin>getAll()
	{
		 List<Admin> admins = (List<Admin>)this.adminRepository.findAll();
		 return admins;
	}

	public Admin getAdmin(int id)
	{
		Optional<Admin> optional = this.adminRepository.findById(id);
		if(optional.isPresent())
		{
			return optional.get();
		}
		return null;
	}

	public void update(Admin admin ,int id)
	{
		Optional<Admin> optional = this.adminRepository.findById(id);
		if(optional.isPresent())
		{
			admin.setAdminId(id);
			if(admin.getAdminPassword() != null && !admin.getAdminPassword().isEmpty())
			{
				admin.setAdminPassword(passwordEncoder.encode(admin.getAdminPassword()));
			}
			else
			{
				admin.setAdminPassword(optional.get().getAdminPassword());
			}
			this.adminRepository.save(admin);
		}
	}

	public void delete(int id)
	{
		this.adminRepository.deleteById(id);
	}

	public void addAdmin(Admin admin)
	{
		if(admin.getAdminPassword() != null && !admin.getAdminPassword().isEmpty())
		{
			admin.setAdminPassword(passwordEncoder.encode(admin.getAdminPassword()));
		}
		this.adminRepository.save(admin);
	}

	public boolean validateAdminCredentials(String email,String password)
	{
		Admin admin=adminRepository.findByAdminEmail(email);
		if(admin != null && admin.getAdminPassword() != null)
		{
			if(passwordEncoder.matches(password, admin.getAdminPassword()))
			{
				return true;
			}
			if(admin.getAdminPassword().equals(password))
			{
				admin.setAdminPassword(passwordEncoder.encode(password));
				adminRepository.save(admin);
				return true;
			}
		}
		return false;
	}
}
