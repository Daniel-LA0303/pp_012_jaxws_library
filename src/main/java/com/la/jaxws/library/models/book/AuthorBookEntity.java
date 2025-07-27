package com.la.jaxws.library.models.book;

import com.la.jaxws.library.models.autor.AuthorEntity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "authors_book")
public class AuthorBookEntity {

	/**
	 * ID del autor
	 */
	@Id
	@ManyToOne
	@JoinColumn(name = "id_author", referencedColumnName = "id_author")
	private AuthorEntity author;

	/**
	 * ID del libro
	 */
	@Id
	@ManyToOne
	@JoinColumn(name = "id_book", referencedColumnName = "id_book")
	private BookEntity book;

	/**
	 * 
	 */
	public AuthorBookEntity() {
	}

	/**
	 * @param author
	 * @param book
	 */
	public AuthorBookEntity(AuthorEntity author, BookEntity book) {
		this.author = author;
		this.book = book;
	}

	/**
	 * return the value of the propertie author
	 *
	 * @return the author
	 */
	public AuthorEntity getAuthor() {
		return author;
	}

	/**
	 * return the value of the propertie book
	 *
	 * @return the book
	 */
	public BookEntity getBook() {
		return book;
	}

	/**
	 * set the value of the proppertie author
	 *
	 * @param author the author to set
	 */
	public void setAuthor(AuthorEntity author) {
		this.author = author;
	}

	/**
	 * set the value of the proppertie book
	 *
	 * @param book the book to set
	 */
	public void setBook(BookEntity book) {
		this.book = book;
	}

}
