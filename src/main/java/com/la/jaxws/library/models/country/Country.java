package com.la.jaxws.library.models.country;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "country_tbl")
public class Country {

	/**
	 * id_country
	 */
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id_country", updatable = false)
	private Integer idCountry;

	/**
	 * iso_code_2
	 */
	@Column(name = "iso_code_2", length = 500)
	private String isoCode2;

	/**
	 * name
	 */
	@Column(name = "name", length = 150)
	private String name;

	/**
	 * native_name
	 */
	@Column(name = "native_name", length = 150)
	private String nativeName;

	/**
	 * created_at
	 */
	@Column(name = "created_at")
	private LocalDateTime createdAt;

	/**
	 * updated_at
	 */
	@Column(name = "updated_at")
	private LocalDateTime updatedAt;

	/**
	 * 
	 */
	public Country() {
	}

	/**
	 * @param idCountry
	 * @param isoCode2
	 * @param name
	 * @param nativeName
	 * @param createdAt
	 * @param updatedAt
	 */
	public Country(Integer idCountry, String isoCode2, String name, String nativeName, LocalDateTime createdAt,
			LocalDateTime updatedAt) {
		this.idCountry = idCountry;
		this.isoCode2 = isoCode2;
		this.name = name;
		this.nativeName = nativeName;
		this.createdAt = createdAt;
		this.updatedAt = updatedAt;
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
	 * return the value of the propertie idCountry
	 *
	 * @return the idCountry
	 */
	public Integer getIdCountry() {
		return idCountry;
	}

	/**
	 * return the value of the propertie isoCode2
	 *
	 * @return the isoCode2
	 */
	public String getIsoCode2() {
		return isoCode2;
	}

	/**
	 * return the value of the propertie name
	 *
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	/**
	 * return the value of the propertie nativeName
	 *
	 * @return the nativeName
	 */
	public String getNativeName() {
		return nativeName;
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
	 * set the value of the proppertie idCountry
	 *
	 * @param idCountry the idCountry to set
	 */
	public void setIdCountry(Integer idCountry) {
		this.idCountry = idCountry;
	}

	/**
	 * set the value of the proppertie isoCode2
	 *
	 * @param isoCode2 the isoCode2 to set
	 */
	public void setIsoCode2(String isoCode2) {
		this.isoCode2 = isoCode2;
	}

	/**
	 * set the value of the proppertie name
	 *
	 * @param name the name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * set the value of the proppertie nativeName
	 *
	 * @param nativeName the nativeName to set
	 */
	public void setNativeName(String nativeName) {
		this.nativeName = nativeName;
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
