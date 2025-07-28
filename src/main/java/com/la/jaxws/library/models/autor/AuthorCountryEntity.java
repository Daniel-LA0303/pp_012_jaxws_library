package com.la.jaxws.library.models.autor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "author_country")
@IdClass(AuthorCountryId.class) // si usas IdClass o @EmbeddedId para la PK compuesta
public class AuthorCountryEntity {

	@Id
	@Column(name = "id_author")
	private Long authorId;

	@Id
	@Column(name = "id_country")
	private Long countryId;

	/**
	 * 
	 */
	public AuthorCountryEntity() {
	}

	/**
	 * @param authorId
	 * @param countryId
	 */
	public AuthorCountryEntity(Long authorId, Long countryId) {
		this.authorId = authorId;
		this.countryId = countryId;
	}

	/**
	 * return the value of the propertie authorId
	 *
	 * @return the authorId
	 */
	public Long getAuthorId() {
		return authorId;
	}

	/**
	 * return the value of the propertie countryId
	 *
	 * @return the countryId
	 */
	public Long getCountryId() {
		return countryId;
	}

	/**
	 * set the value of the proppertie authorId
	 *
	 * @param authorId the authorId to set
	 */
	public void setAuthorId(Long authorId) {
		this.authorId = authorId;
	}

	/**
	 * set the value of the proppertie countryId
	 *
	 * @param countryId the countryId to set
	 */
	public void setCountryId(Long countryId) {
		this.countryId = countryId;
	}

}
