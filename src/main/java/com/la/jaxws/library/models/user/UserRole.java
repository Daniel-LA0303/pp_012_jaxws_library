package com.la.jaxws.library.models.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "users_role")
@IdClass(UserRoleId.class)
public class UserRole {

	@Id
	@Column(name = "id_user")
	private Integer userId;

	@Id
	@Column(name = "id_role")
	private Integer roleId;

	/**
	 * 
	 */
	public UserRole() {
	}

	/**
	 * @param userId
	 * @param roleId
	 */
	public UserRole(Integer userId, Integer roleId) {
		this.userId = userId;
		this.roleId = roleId;
	}

	/**
	 * return the value of the propertie roleId
	 *
	 * @return the roleId
	 */
	public Integer getRoleId() {
		return roleId;
	}

	/**
	 * return the value of the propertie userId
	 *
	 * @return the userId
	 */
	public Integer getUserId() {
		return userId;
	}

	/**
	 * set the value of the proppertie roleId
	 *
	 * @param roleId the roleId to set
	 */
	public void setRoleId(Integer roleId) {
		this.roleId = roleId;
	}

	/**
	 * set the value of the proppertie userId
	 *
	 * @param userId the userId to set
	 */
	public void setUserId(Integer userId) {
		this.userId = userId;
	}

}
