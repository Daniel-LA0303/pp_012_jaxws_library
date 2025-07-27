package com.la.jaxws.library.models.user;

import java.io.Serializable;
import java.util.Objects;

public class UserRoleId implements Serializable {

	private Integer userId;

	private Integer roleId;

	/**
	 * 
	 */
	public UserRoleId() {
	}

	/**
	 * @param userId
	 * @param roleId
	 */
	public UserRoleId(Integer userId, Integer roleId) {
		this.userId = userId;
		this.roleId = roleId;
	}

	// equals y hashCode
	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof UserRoleId)) {
			return false;
		}
		UserRoleId that = (UserRoleId) o;
		return Objects.equals(userId, that.userId) && Objects.equals(roleId, that.roleId);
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

	@Override
	public int hashCode() {
		return Objects.hash(userId, roleId);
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
