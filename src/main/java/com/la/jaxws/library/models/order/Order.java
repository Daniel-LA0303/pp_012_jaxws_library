package com.la.jaxws.library.models.order;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "order_tbl")
public class Order {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_order")
	private Integer id;

	private String state;

	@Column(name = "total_amount")
	private BigDecimal totalAmount;

	@Column(name = "name_customer")
	private String nameCustomer;

	@Column(name = "created_at")
	private LocalDateTime createdAt;

	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	// Referencias planas
	@Column(name = "id_employee")
	private Integer idEmployee;

	@Column(name = "id_payment_type")
	private Integer idPaymentType;

	@Column(name = "id_user")
	private Integer idUser;

	// Relación unidireccional con OrderItem
	@OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<OrderItem> items = new ArrayList<>();

	/**
	 * 
	 */
	public Order() {
	}

	/**
	 * @param id
	 * @param state
	 * @param totalAmount
	 * @param nameCustomer
	 * @param createdAt
	 * @param updatedAt
	 * @param idEmployee
	 * @param idPaymentType
	 * @param idUser
	 * @param items
	 */
	public Order(Integer id, String state, BigDecimal totalAmount, String nameCustomer, LocalDateTime createdAt,
			LocalDateTime updatedAt, Integer idEmployee, Integer idPaymentType, Integer idUser, List<OrderItem> items) {
		this.id = id;
		this.state = state;
		this.totalAmount = totalAmount;
		this.nameCustomer = nameCustomer;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
		this.idEmployee = idEmployee;
		this.idPaymentType = idPaymentType;
		this.idUser = idUser;
		this.items = items;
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
	public Integer getId() {
		return id;
	}

	/**
	 * return the value of the propertie idEmployee
	 *
	 * @return the idEmployee
	 */
	public Integer getIdEmployee() {
		return idEmployee;
	}

	/**
	 * return the value of the propertie idPaymentType
	 *
	 * @return the idPaymentType
	 */
	public Integer getIdPaymentType() {
		return idPaymentType;
	}

	/**
	 * return the value of the propertie idUser
	 *
	 * @return the idUser
	 */
	public Integer getIdUser() {
		return idUser;
	}

	/**
	 * return the value of the propertie items
	 *
	 * @return the items
	 */
	public List<OrderItem> getItems() {
		return items;
	}

	/**
	 * return the value of the propertie nameCustomer
	 *
	 * @return the nameCustomer
	 */
	public String getNameCustomer() {
		return nameCustomer;
	}

	/**
	 * return the value of the propertie state
	 *
	 * @return the state
	 */
	public String getState() {
		return state;
	}

	/**
	 * return the value of the propertie totalAmount
	 *
	 * @return the totalAmount
	 */
	public BigDecimal getTotalAmount() {
		return totalAmount;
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
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * set the value of the proppertie idEmployee
	 *
	 * @param idEmployee the idEmployee to set
	 */
	public void setIdEmployee(Integer idEmployee) {
		this.idEmployee = idEmployee;
	}

	/**
	 * set the value of the proppertie idPaymentType
	 *
	 * @param idPaymentType the idPaymentType to set
	 */
	public void setIdPaymentType(Integer idPaymentType) {
		this.idPaymentType = idPaymentType;
	}

	/**
	 * set the value of the proppertie idUser
	 *
	 * @param idUser the idUser to set
	 */
	public void setIdUser(Integer idUser) {
		this.idUser = idUser;
	}

	/**
	 * set the value of the proppertie items
	 *
	 * @param items the items to set
	 */
	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

	/**
	 * set the value of the proppertie nameCustomer
	 *
	 * @param nameCustomer the nameCustomer to set
	 */
	public void setNameCustomer(String nameCustomer) {
		this.nameCustomer = nameCustomer;
	}

	/**
	 * set the value of the proppertie state
	 *
	 * @param state the state to set
	 */
	public void setState(String state) {
		this.state = state;
	}

	/**
	 * set the value of the proppertie totalAmount
	 *
	 * @param totalAmount the totalAmount to set
	 */
	public void setTotalAmount(BigDecimal totalAmount) {
		this.totalAmount = totalAmount;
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
