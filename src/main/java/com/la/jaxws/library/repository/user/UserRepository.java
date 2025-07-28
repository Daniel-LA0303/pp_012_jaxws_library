package com.la.jaxws.library.repository.user;

import java.util.Optional;

import com.la.jaxws.library.models.user.UserEntity;
import com.la.jaxws.library.repository.CrudRepository;
import com.la.jaxws.library.utils.dto.user.UserCreateDTO;

public interface UserRepository extends CrudRepository<UserEntity> {

	UserEntity createUser(UserCreateDTO userDTO);

	Optional<UserEntity> findUserByEmail(String email); // Ejemplo adicional
	// Métodos específicos para User

	Optional<UserEntity> findUserById(Long id); // Retorna Optional
}
