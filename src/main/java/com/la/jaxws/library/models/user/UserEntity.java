package com.la.jaxws.library.models.user;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_tbl")
public class UserEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_user")
	private Integer id;

	@Column(length = 200)
	private String username;

	@Column(length = 200)
	private String email;

	@Column(name = "password_hash", columnDefinition = "text")
	private String passwordHash;

	@Column(name = "active")
	private Boolean active;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@Column(name = "id_user_info")
	private Integer idUserInfo;

	/**
	 * 
	 */
	public UserEntity() {
	}

	/**
	 * @param id
	 * @param username
	 * @param email
	 * @param passwordHash
	 * @param active
	 * @param createdAt
	 * @param updatedAt
	 * @param idUserInfo
	 */
	public UserEntity(Integer id, String username, String email, String passwordHash, Boolean active,
			LocalDateTime createdAt, LocalDateTime updatedAt, Integer idUserInfo) {
		this.id = id;
		this.username = username;
		this.email = email;
		this.passwordHash = passwordHash;
		this.active = active;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.idUserInfo = idUserInfo;
	}

	/**
	 * return the value of the propertie active
	 *
	 * @return the active
	 */
	public Boolean getActive() {
		return active;
	}

	/**
	 * return the value of the propertie createdAt
	 *
	 * @return the createdAt
	 */
	public LocalDateTime getCreatedAt() {
		return createdAt;
	}

	/**
	 * return the value of the propertie email
	 *
	 * @return the email
	 */
	public String getEmail() {
		return email;
	}

	/**
	 * return the value of the propertie id
	 *
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * return the value of the propertie idUserInfo
	 *
	 * @return the idUserInfo
	 */
	public Integer getIdUserInfo() {
		return idUserInfo;
	}

	/**
	 * return the value of the propertie passwordHash
	 *
	 * @return the passwordHash
	 */
	public String getPasswordHash() {
		return passwordHash;
	}

	/**
	 * return the value of the propertie updatedAt
	 *
	 * @return the updatedAt
	 */
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
	}

	/**
	 * return the value of the propertie username
	 *
	 * @return the username
	 */
	public String getUsername() {
		return username;
	}

	/**
	 * set the value of the proppertie active
	 *
	 * @param active the active to set
	 */
	public void setActive(Boolean active) {
		this.active = active;
	}

	/**
	 * set the value of the proppertie createdAt
	 *
	 * @param createdAt the createdAt to set
	 */
	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

	/**
	 * set the value of the proppertie email
	 *
	 * @param email the email to set
	 */
	public void setEmail(String email) {
		this.email = email;
	}

	/**
	 * set the value of the proppertie id
	 *
	 * @param id the id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * set the value of the proppertie idUserInfo
	 *
	 * @param idUserInfo the idUserInfo to set
	 */
	public void setIdUserInfo(Integer idUserInfo) {
		this.idUserInfo = idUserInfo;
	}

	/**
	 * set the value of the proppertie passwordHash
	 *
	 * @param passwordHash the passwordHash to set
	 */
	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	/**
	 * set the value of the proppertie updatedAt
	 *
	 * @param updatedAt the updatedAt to set
	 */
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

	/**
	 * set the value of the proppertie username
	 *
	 * @param username the username to set
	 */
	public void setUsername(String username) {
		this.username = username;
	}

}
