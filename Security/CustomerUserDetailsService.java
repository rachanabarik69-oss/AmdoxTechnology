package com.TaskmanagementToolB_7.Security;

import java.util.Collections;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;

import org.springframework.stereotype.Service;

import com.TaskmanagementToolB_7.Enum.Permission;
import com.TaskmanagementToolB_7.entity.UserAuth;
import com.TaskmanagementToolB_7.repository.UserAuthrepository;




@Service
public abstract  class  CustomerUserDetailsService implements UserDetailsService{
	
	@Autowired
	 private UserAuthrepository authRepository;
	
	
	public UserDetails loadUserByEmail(String userOfficialEmail) {
		UserAuth userAuth=authRepository.findByUserOfficialEmail(userOfficialEmail).
				orElseThrow(()-> new RuntimeException("User not found"));
		
		Set<Permission>perms= RolePermissionConfig.getRoleBasedPermission().get(userAuth.getRole());
//		return new User(userAuth.getUserOfficialEmail(),userAuth.getPassword(), null);
		
		return new User(
		        userAuth.getUserOfficialEmail(),
		        userAuth.getPassword(),
		        Collections.emptyList()
		);
	}

}
