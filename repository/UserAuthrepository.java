package com.TaskmanagementToolB_7.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.TaskmanagementToolB_7.entity.UserAuth;


@Repository
public interface UserAuthrepository extends JpaRepository<UserAuth, Long>{

	Optional<UserAuth> findByUserOfficialEmail(String userofficialemail);
	Optional<UserAuth> findByResetToken(String resetToken);
}
