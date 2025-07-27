package com.la.jaxws.library.models.book;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "book_tlb")
public class BookEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_book")
	private Long id;

	@Column(name = "title_book", length = 300)
	private String title;

	@Column(name = "subtitle", length = 300)
	private String subtitle;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	@OneToOne
	@JoinColumn(name = "id_book_info", referencedColumnName = "id_book_info")
	private BookInfoEntity bookInfo;

	/**
	 * 
	 */
	public BookEntity() {
	}

	/**
	 * @param id
	 * @param title
	 * @param subtitle
	 * @param createdAt
	 * @param updatedAt
	 * @param bookInfo
	 */
	public BookEntity(Long id, String title, String subtitle, LocalDateTime createdAt, LocalDateTime updatedAt,
			BookInfoEntity bookInfo) {
		this.id = id;
		this.title = title;
		this.subtitle = subtitle;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.bookInfo = bookInfo;
	}

	/**
	 * return the value of the propertie bookInfo
	 *
	 * @return the bookInfo
	 */
	public BookInfoEntity getBookInfo() {
		return bookInfo;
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
	 * return the value of the propertie id
	 *
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * return the value of the propertie subtitle
	 *
	 * @return the subtitle
	 */
	public String getSubtitle() {
		return subtitle;
	}

	/**
	 * return the value of the propertie title
	 *
	 * @return the title
	 */
	public String getTitle() {
		return title;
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
	 * set the value of the proppertie bookInfo
	 *
	 * @param bookInfo the bookInfo to set
	 */
	public void setBookInfo(BookInfoEntity bookInfo) {
		this.bookInfo = bookInfo;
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
	 * set the value of the proppertie id
	 *
	 * @param id the id to set
	 */
	public void setId(Long id) {
		this.id = id;
	}

	/**
	 * set the value of the proppertie subtitle
	 *
	 * @param subtitle the subtitle to set
	 */
	public void setSubtitle(String subtitle) {
		this.subtitle = subtitle;
	}

	/**
	 * set the value of the proppertie title
	 *
	 * @param title the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * set the value of the proppertie updatedAt
	 *
	 * @param updatedAt the updatedAt to set
	 */
	public void setUpdatedAt(LocalDateTime updatedAt) {
		this.updatedAt = updatedAt;
	}

}
