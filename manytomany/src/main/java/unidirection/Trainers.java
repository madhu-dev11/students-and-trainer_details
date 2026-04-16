package unidirection;

import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;


@Entity
public class Trainers {

@Column(nullable=false,unique=false)
private String name;
@Column(nullable=false,unique=true)
private long phone;
@Id
private String id;
@ManyToMany
List<Students> ls;
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public long getPhone() {
	return phone;
}
public void setPhone(long phone) {
	this.phone = phone;
}
public String getId() {
	return id;
}
public void setId(String id) {
	this.id = id;
}
public List<Students> getLs() {
	return ls;
}
public void setLs(List<Students> ls) {
	this.ls = ls;
}




}












