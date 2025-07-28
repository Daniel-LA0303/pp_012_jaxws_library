package com.la.jaxws.library.models.book;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "authors_book")
@IdClass(AuthorBookId.class)
public class AuthorBookEntity {

	@Id
	@Column(name = "id_author")
	private Long authorId;

	@Id
	@Column(name = "id_book")
	private Long bookId;

	/**
	 * 
	 */
	public AuthorBookEntity() {
	}

	/**
	 * @param authorId
	 * @param bookId
	 */
	public AuthorBookEntity(Long authorId, Long bookId) {
		this.authorId = authorId;
		this.bookId = bookId;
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
	 * return the value of the propertie bookId
	 *
	 * @return the bookId
	 */
	public Long getBookId() {
		return bookId;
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
	 * set the value of the proppertie bookId
	 *
	 * @param bookId the bookId to set
	 */
	public void setBookId(Long bookId) {
		this.bookId = bookId;
	}

}
