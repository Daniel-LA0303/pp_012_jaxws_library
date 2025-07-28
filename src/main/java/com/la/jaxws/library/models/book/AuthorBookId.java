package com.la.jaxws.library.models.book;

import java.io.Serializable;
import java.util.Objects;

public class AuthorBookId implements Serializable {

	private Long authorId;
	private Long bookId;

	public AuthorBookId() {
	}

	public AuthorBookId(Long authorId, Long bookId) {
		this.authorId = authorId;
		this.bookId = bookId;
	}

	@Override
	public boolean equals(Object o) {
		if (this == o) {
			return true;
		}
		if (!(o instanceof AuthorBookId)) {
			return false;
		}
		AuthorBookId that = (AuthorBookId) o;
		return Objects.equals(authorId, that.authorId) && Objects.equals(bookId, that.bookId);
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

	@Override
	public int hashCode() {
		return Objects.hash(authorId, bookId);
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
