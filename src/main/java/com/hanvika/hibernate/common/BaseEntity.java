package com.hanvika.hibernate.common;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.persistence.Column;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.MappedSuperclass;

import org.codehaus.jackson.annotate.JsonIgnoreProperties;

@MappedSuperclass
@JsonIgnoreProperties(ignoreUnknown = true)
@SuppressWarnings("serial")
public abstract class BaseEntity implements Serializable {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID", columnDefinition = "bigint")
	protected Long id;

	public Long getId() {
		return id;
	}

	public void setId(Long databaseId) {
		this.id = databaseId;
	}

	/**
	 * The current implementation makes a loose check for class equivalence. We
	 * cannot make a simple class equality check as CGLIB creates a proxy class with
	 * a difference name. Because of the proxy class, we need to prevent referring
	 * directly to non final fields from final methods and use getters instead.
	 */
	@Override
	public final boolean equals(Object other) {
		if (other instanceof BaseEntity) {
			return (other != null && getId() != null && getId().equals(((BaseEntity) other).getId()))
					&& ((other.getClass().isAssignableFrom(this.getClass()))
							|| (this.getClass().isAssignableFrom(other.getClass())));
		}

		return false;
	}

	@Override
	public final int hashCode() {
		return 0;
	}

	@Column(name = "ACTIVE", nullable = false, columnDefinition = "bit")
	private Boolean active = Boolean.TRUE;

	@Column(name = "CREATED_ON", length = 30, nullable = false, updatable = false)
	private Timestamp createdOn;

	public Timestamp getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Timestamp createdOn) {
		this.createdOn = createdOn;
	}

	public Boolean getActive() {
		return active;
	}

	public void setActive(Boolean active) {
		this.active = active;
	}

}
