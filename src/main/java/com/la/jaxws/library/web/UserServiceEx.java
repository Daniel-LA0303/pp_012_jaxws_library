package com.la.jaxws.library.web;

import java.time.Instant;
import java.time.ZoneId;
import java.util.GregorianCalendar;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;

import com.la.jaxws.library.models.user.UserEntity;
import com.la.jaxws.library.service.user.UserService;
import com.la.jaxws.library.stubs.ApiResponse;
import com.la.jaxws.library.stubs.EmailAlreadyExistsFault;
import com.la.jaxws.library.stubs.EmailAlreadyExistsFault_Exception;
import com.la.jaxws.library.stubs.RegisterUserRequest;
import com.la.jaxws.library.stubs.RegisterUserResponse;
import com.la.jaxws.library.stubs.UserInfo;
import com.la.jaxws.library.utils.dto.user.UserCreateDTO;
import com.la.jaxws.library.utils.exceptions.EmailAlreadyExistsException;

import jakarta.inject.Inject;
import jakarta.jws.WebService;

@WebService(endpointInterface = "com.la.jaxws.library.stubs.UserService", // interfaz generada por wsimport
		serviceName = "UserService", portName = "UserServicePort")
public class UserServiceEx implements com.la.jaxws.library.stubs.UserService {

	@Inject
	private UserService userService; // lógica de negocio

	@Override
	public RegisterUserResponse registerUser(RegisterUserRequest request) throws EmailAlreadyExistsFault_Exception {
		RegisterUserResponse response = new RegisterUserResponse();

// Construimos ApiResponse común
		ApiResponse apiResponse = new ApiResponse();
		apiResponse.setStatus(201);
		apiResponse.setMessage("User created successfully");
		apiResponse.setError(false);
		apiResponse.setTimestamp(currentXMLGregorianCalendar());

		try {
			UserCreateDTO dto = new UserCreateDTO();
			dto.setUsername(request.getUsername());
			dto.setEmail(request.getEmail());
			dto.setPassword(request.getPassword());

			UserEntity created = userService.createUser(dto);

			// Construimos UserInfo (datos específicos)
			UserInfo userInfo = new UserInfo();
			userInfo.setUserId(created.getId());
			userInfo.setUsername(created.getUsername());
			userInfo.setEmail(created.getEmail());

			// Seteamos en la respuesta
			response.setApiResponse(apiResponse);
			response.setUserInfo(userInfo);

			return response;

		} catch (EmailAlreadyExistsException e) {
			EmailAlreadyExistsFault fault = new EmailAlreadyExistsFault();
			fault.setMessage(e.getMessage());
			fault.setEmail(request.getEmail());
			throw new EmailAlreadyExistsFault_Exception(e.getMessage(), fault);
		}
	}

// Método utilitario para fecha/hora actual en XMLGregorianCalendar
	private XMLGregorianCalendar currentXMLGregorianCalendar() {
		try {
			GregorianCalendar gcal = GregorianCalendar.from(Instant.now().atZone(ZoneId.systemDefault()));
			return DatatypeFactory.newInstance().newXMLGregorianCalendar(gcal);
		} catch (Exception ex) {
			return null;
		}
	}
}