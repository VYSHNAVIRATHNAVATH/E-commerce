package com.project.E_Commerce.DTO;
import java.util.List;
import com.project.E_Commerce.Entities.Address;
public class CustomerDTO {
	private String name;
	private long mob;
	private String email;
	private Address address;
	public CustomerDTO(String name, long mob, String email, Address address) {
		super();
		this.name = name;
		this.mob = mob;
		this.email = email;
		this.address = address;
	}
	public CustomerDTO() {
		super();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public long getMob() {
		return mob;
	}
	public void setMob(long mob) {
		this.mob = mob;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Address getAddress() {
		return address;
	}
	public void setAddress(Address address) {
		this.address = address;
	}
	@Override
	public String toString() {
		return "CustomerDTO [name=" + name + ", mob=" + mob + ", email=" + email + ", address=" + address + "]";
	}
	
	
	
	
}
