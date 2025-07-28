package com.la.jaxws.library.service.user.impl;

import java.util.Optional;

import com.la.jaxws.library.models.user.UserEntity;
import com.la.jaxws.library.repository.user.UserRepository;
import com.la.jaxws.library.service.user.UserService;
import com.la.jaxws.library.utils.dto.user.UserCreateDTO;
import com.la.jaxws.library.utils.exceptions.EmailAlreadyExistsException;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class UserServiceImpl implements UserService {

	@Inject
	private UserRepository userRepository;

	@Override
	public UserEntity createUser(UserCreateDTO userCreateDTO) throws EmailAlreadyExistsException {
		// Verificar si el email ya existe
		Optional<UserEntity> existingUser = userRepository.findUserByEmail(userCreateDTO.getEmail());

		if (existingUser.isPresent()) {
			throw new EmailAlreadyExistsException("El correo ya está registrado", userCreateDTO.getEmail());
		}

		return userRepository.createUser(userCreateDTO);
	}
}
