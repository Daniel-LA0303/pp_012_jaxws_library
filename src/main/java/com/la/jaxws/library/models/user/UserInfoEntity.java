package com.la.jaxws.library.models.user;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "user_info_tbl")
public class UserInfoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_user_info")
	private Long id;

	@Column(columnDefinition = "text")
	private String bio;

	@Column(columnDefinition = "text")
	private String website;

	@Column(length = 100)
	private String gender;

	@Column(name = "first_name", length = 150)
	private String firstName;

	@Column(name = "last_name", length = 150)
	private String lastName;

	@Column(name = "id_country")
	private Integer idCountry;

	/**
	 * 
	 */
	public UserInfoEntity() {
	}

	/**
	 * @param id
	 * @param bio
	 * @param website
	 * @param gender
	 * @param firstName
	 * @param lastName
	 * @param idCountry
	 */
	public UserInfoEntity(Long id, String bio, String website, String gender, String firstName, String lastName,
			Integer idCountry) {
		this.id = id;
		this.bio = bio;
		this.website = website;
		this.gender = gender;
		this.firstName = firstName;
		this.lastName = lastName;
		this.idCountry = idCountry;
	}

	/**
	 * return the value of the propertie bio
	 *
	 * @return the bio
	 */
	public String getBio() {
		return bio;
	}

	/**
	 * return the value of the propertie firstName
	 *
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * return the value of the propertie gender
	 *
	 * @return the gender
	 */
	public String getGender() {
		return gender;
	}

	/**
	 * return the value of the propertie id
	 *
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * return the value of the propertie idCountry
	 *
	 * @return the idCountry
	 */
	public Integer getIdCountry() {
		return idCountry;
	}

	/**
	 * return the value of the propertie lastName
	 *
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * return the value of the propertie website
	 *
	 * @return the website
	 */
	public String getWebsite() {
		return website;
	}

	/**
	 * set the value of the proppertie bio
	 *
	 * @param bio the bio to set
	 */
	public void setBio(String bio) {
		this.bio = bio;
	}

	/**
	 * set the value of the proppertie firstName
	 *
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * set the value of the proppertie gender
	 *
	 * @param gender the gender to set
	 */
	public void setGender(String gender) {
		this.gender = gender;
	}

	/**
	 * set the value of the proppertie id
	 *
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * set the value of the proppertie idCountry
	 *
	 * @param idCountry the idCountry to set
	 */
	public void setIdCountry(Integer idCountry) {
		this.idCountry = idCountry;
	}

	/**
	 * set the value of the proppertie lastName
	 *
	 * @param lastName the lastName to set
	 */
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	/**
	 * set the value of the proppertie website
	 *
	 * @param website the website to set
	 */
	public void setWebsite(String website) {
		this.website = website;
	}

}
