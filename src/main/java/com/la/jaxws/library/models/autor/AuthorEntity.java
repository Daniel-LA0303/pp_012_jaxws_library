package com.la.jaxws.library.models.autor;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "author_tbl")
public class AuthorEntity {

	/**
	 * id
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_author", updatable = false)
	private Long idAuthor;

	/**
	 * first name
	 */
	@Column(name = "first_name")
	private String firstName;

	/**
	 * last name
	 */
	@Column(name = "last_name")
	private String lastName;

	/**
	 * biography
	 */
	@Column(name = "biography", columnDefinition = "TEXT")
	private String biography;

	/**
	 * website
	 */
	@Column(name = "website")
	private String website;

	/**
	 * created at
	 */
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	/**
	 * updated at
	 */
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	/**
	 * 
	 */
	public AuthorEntity() {
	}

	/**
	 * @param idAuthor
	 * @param firstName
	 * @param lastName
	 * @param biography
	 * @param website
	 * @param createdAt
	 * @param updatedAt
	 */
	public AuthorEntity(Long idAuthor, String firstName, String lastName, String biography, String website,
			LocalDateTime createdAt, LocalDateTime updatedAt) {
		this.idAuthor = idAuthor;
		this.firstName = firstName;
		this.lastName = lastName;
		this.biography = biography;
		this.website = website;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
	}

	/**
	 * return the value of the propertie biography
	 *
	 * @return the biography
	 */
	public String getBiography() {
		return biography;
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
	 * return the value of the propertie firstName
	 *
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * return the value of the propertie idAuthor
	 *
	 * @return the idAuthor
	 */
	public Long getIdAuthor() {
		return idAuthor;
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
	 * return the value of the propertie updatedAt
	 *
	 * @return the updatedAt
	 */
	public LocalDateTime getUpdatedAt() {
		return updatedAt;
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
	 * set the value of the proppertie biography
	 *
	 * @param biography the biography to set
	 */
	public void setBiography(String biography) {
		this.biography = biography;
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
	 * set the value of the proppertie firstName
	 *
	 * @param firstName the firstName to set
	 */
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	/**
	 * set the value of the proppertie idAuthor
	 *
	 * @param idAuthor the idAuthor to set
	 */
	public void setIdAuthor(Long idAuthor) {
		this.idAuthor = idAuthor;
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
	 * set the value of the proppertie updatedAt
	 *
	 * @param updatedAt the updatedAt to set
	 */
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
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
