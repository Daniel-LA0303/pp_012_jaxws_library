package com.la.jaxws.library.models.autor;

import java.io.Serializable;
import java.util.Objects;

public class AuthorCountryId implements Serializable {

	private Long authorId;
	private Long countryId;

	public AuthorCountryId() {
	}

	public AuthorCountryId(Long authorId, Long countryId) {
		this.authorId = authorId;
		this.countryId = countryId;
	}

	// equals y hashCode basados en ambos campos

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof AuthorCountryId)) {
			return false;
		}
		AuthorCountryId that = (AuthorCountryId) o;
		return Objects.equals(authorId, that.authorId) && Objects.equals(countryId, that.countryId);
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

	@Override
	public int hashCode() {
		return Objects.hash(authorId, countryId);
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