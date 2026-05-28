package com.project.E_Commerce.DTO;

public class CarrierDTO {
private String name;
private long mob;
private String mail;
public CarrierDTO(String name, long mob, String mail) {
	super();
	this.name = name;
	this.mob = mob;
	this.mail = mail;
}
public CarrierDTO() {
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
public String getMail() {
	return mail;
}
public void setMail(String mail) {
	this.mail = mail;
}

}
