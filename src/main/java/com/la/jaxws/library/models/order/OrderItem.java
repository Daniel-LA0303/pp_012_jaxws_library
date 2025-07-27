package com.la.jaxws.library.models.order;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_items_tbl")
public class OrderItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_order_item")
	private Integer id;

	@Column(name = "quantity")
	private Integer quantity;

	@Column(name = "unit_price")
	private BigDecimal unitPrice;

	@Column(name = "id_book")
	private Integer idBook;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id_order")
	private Order order;

	/**
	 * 
	 */
	public OrderItem() {
	}

	/**
	 * @param id
	 * @param quantity
	 * @param unitPrice
	 * @param idBook
	 * @param order
	 */
	public OrderItem(Integer id, Integer quantity, BigDecimal unitPrice, Integer idBook, Order order) {
		this.id = id;
		this.quantity = quantity;
		this.unitPrice = unitPrice;
		this.idBook = idBook;
		this.order = order;
	}

	/**
	 * return the value of the propertie id
	 *
	 * @return the id
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * return the value of the propertie idBook
	 *
	 * @return the idBook
	 */
	public Integer getIdBook() {
		return idBook;
	}

	/**
	 * return the value of the propertie order
	 *
	 * @return the order
	 */
	public Order getOrder() {
		return order;
	}

	/**
	 * return the value of the propertie quantity
	 *
	 * @return the quantity
	 */
	public Integer getQuantity() {
		return quantity;
	}

	/**
	 * return the value of the propertie unitPrice
	 *
	 * @return the unitPrice
	 */
	public BigDecimal getUnitPrice() {
		return unitPrice;
	}

	/**
	 * set the value of the proppertie id
	 *
	 * @param id the id to set
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * set the value of the proppertie idBook
	 *
	 * @param idBook the idBook to set
	 */
	public void setIdBook(Integer idBook) {
		this.idBook = idBook;
	}

	/**
	 * set the value of the proppertie order
	 *
	 * @param order the order to set
	 */
	public void setOrder(Order order) {
		this.order = order;
	}

	/**
	 * set the value of the proppertie quantity
	 *
	 * @param quantity the quantity to set
	 */
	public void setQuantity(Integer quantity) {
		this.quantity = quantity;
	}

	/**
	 * set the value of the proppertie unitPrice
	 *
	 * @param unitPrice the unitPrice to set
	 */
	public void setUnitPrice(BigDecimal unitPrice) {
		this.unitPrice = unitPrice;
	}

}
