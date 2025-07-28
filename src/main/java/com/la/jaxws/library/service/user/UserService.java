package com.la.jaxws.library.service.user;

import com.la.jaxws.library.models.user.UserEntity;
import com.la.jaxws.library.utils.dto.user.UserCreateDTO;
import com.la.jaxws.library.utils.exceptions.EmailAlreadyExistsException;

public interface UserService {

	public UserEntity createUser(UserCreateDTO userCreateDTO) throws EmailAlreadyExistsException;
}
