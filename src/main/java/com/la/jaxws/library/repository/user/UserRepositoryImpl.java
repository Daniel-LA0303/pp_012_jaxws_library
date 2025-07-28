package com.la.jaxws.library.repository.user;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import com.la.jaxws.library.models.user.UserEntity;
import com.la.jaxws.library.models.user.UserInfoEntity;
import com.la.jaxws.library.utils.dto.user.UserCreateDTO;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UserRepositoryImpl implements UserRepository {

	@Inject
	private EntityManager em;

	@Override
	@Transactional
	public UserEntity createUser(UserCreateDTO userDTO) {

		// 1. Crear UserInfo vacío
		UserInfoEntity userInfo = new UserInfoEntity();
		userInfo.setBio(null);
		userInfo.setWebsite(null);
		userInfo.setGender(null);
		userInfo.setFirstName(null);
		userInfo.setLastName(null);
		userInfo.setIdCountry(null);

		em.persist(userInfo); // se genera id_user_info

		// 2. Crear UserEntity
		UserEntity userEntity = new UserEntity();
		userEntity.setUsername(userDTO.getUsername());
		userEntity.setEmail(userDTO.getEmail());
		userEntity.setPasswordHash(userDTO.getPassword()); // recuerda encriptar si es real
		userEntity.setActive(true);
		userEntity.setCreatedAt(LocalDateTime.now());
		userEntity.setUpdatedAt(LocalDateTime.now());
		userEntity.setIdUserInfo(userInfo.getId());

		em.persist(userEntity);

		return userEntity;
	}

	@Override
	public void delete(Long id) {
		// TODO Auto-generated method stub

	}

	@Override
	public Optional<UserEntity> findUserByEmail(String email) {
		try {
			UserEntity user = em.createQuery("SELECT u FROM UserEntity u WHERE u.email = :email", UserEntity.class)
					.setParameter("email", email).getSingleResult();

			return Optional.of(user);
		} catch (NoResultException e) {
			return Optional.empty();
		}
	}

	@Override
	public Optional<UserEntity> findUserById(Long id) {
		// TODO Auto-generated method stub
		return Optional.empty();
	}

	@Override
	public List<UserEntity> getAll() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public UserEntity getById(Long id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void save(UserEntity t) {
		// TODO Auto-generated method stub

	}

}
