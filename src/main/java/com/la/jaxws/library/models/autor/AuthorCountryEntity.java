package com.la.jaxws.library.models.autor;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "author_country")
public class AuthorCountryEntity {

	/**
	 * id_author
	 */
	@Id
	@ManyToOne
	@JoinColumn(name = "id_author", referencedColumnName = "id_author")
	private AuthorEntity author;

	/**
	 * id_country
	 */
	@Id
	@ManyToOne
	@JoinColumn(name = "id_country", referencedColumnName = "id_country")
	private AuthorCountryEntity country;

}
