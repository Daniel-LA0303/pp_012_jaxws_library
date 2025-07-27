package com.la.jaxws.library.models.book;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "book_info_tbl")
public class BookInfoEntity {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_book_info")
	private Long id;

	@Column(name = "num_pages")
	private Integer numPages;

	@Column(name = "price", nullable = false, precision = 10, scale = 2)
	private BigDecimal price;

	@Column(name = "currency_code", length = 3, nullable = false)
	private String currencyCode;

	/**
	 * 
	 */
	public BookInfoEntity() {
	}

	/**
	 * @param id
	 * @param numPages
	 * @param price
	 * @param currencyCode
	 */
	public BookInfoEntity(Long id, Integer numPages, BigDecimal price, String currencyCode) {
		this.id = id;
		this.numPages = numPages;
		this.price = price;
		this.currencyCode = currencyCode;
	}

	/**
	 * return the value of the propertie currencyCode
	 *
	 * @return the currencyCode
	 */
	public String getCurrencyCode() {
		return currencyCode;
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
	 * return the value of the propertie numPages
	 *
	 * @return the numPages
	 */
	public Integer getNumPages() {
		return numPages;
	}

	/**
	 * return the value of the propertie price
	 *
	 * @return the price
	 */
	public BigDecimal getPrice() {
		return price;
	}

	/**
	 * set the value of the proppertie currencyCode
	 *
	 * @param currencyCode the currencyCode to set
	 */
	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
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
	 * set the value of the proppertie numPages
	 *
	 * @param numPages the numPages to set
	 */
	public void setNumPages(Integer numPages) {
		this.numPages = numPages;
	}

	/**
	 * set the value of the proppertie price
	 *
	 * @param price the price to set
	 */
	public void setPrice(BigDecimal price) {
		this.price = price;
	}

}
