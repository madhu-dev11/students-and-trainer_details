package unidirection;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class controller {
public static void main(String[] args) {
	EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
	EntityManager em=emf.createEntityManager();
	EntityTransaction et=em.getTransaction();
	
	//Create Many Objects for Students 
	Students s1=new Students(); 
	s1.setCourse("Java fullstack"); 
	s1.setName("Ragu"); 
	s1.setPhone(78989484684l); 
	Students s2=new Students(); 
	s2.setCourse("Java fullstack"); 
	s2.setName("Manasa"); 
	s2.setPhone(8485151545132l); 
	Students s3=new Students(); 
	s3.setCourse("Java fullstack"); 
	s3.setName("Kemparaju"); 
	s3.setPhone(87945564355l); 
	Students s4=new Students(); 
	s4.setCourse("Java fullstack"); 
	s4.setName("kolimanja"); 
	s4.setPhone(87485546586l); 
	//Create many objects for Trainers 
	
	Trainers t1=new Trainers(); 
	t1.setId("TYP125"); 
	t1.setName("Shashank"); 
	 
	 t1.setPhone(78484746494l); 
	 
	  
	 
	 Trainers t2=new Trainers(); 
	 t2.setId("TYP126"); 
	 t2.setName("Laxman"); 
	 t2.setPhone(87486545536l); 
	 
	  
	 
	 Trainers t3=new Trainers(); 
	 t3.setId("TYP127"); 
	 t3.setName("preetham"); 
	 t3.setPhone(78484785494l); 
	 
	  
	 
	 Trainers t4=new Trainers(); 
	 t4.setId("TYP128"); 
	 t4.setName("Durgesh"); 
	 t4.setPhone(78484786494l); 
	 
	  
	 
	 //Add many students address into one list of address 
	 
	 List<Students> l=new ArrayList<Students>(); 
	 l.add(s1); 
	 l.add(s2); 
	 l.add(s3); 
	 l.add(s4); 
	 
	 
	 
	 //unidirectional Mapping Many to Many  
	 //Students Data availavble in Trainers table 
	 //Many Trainers to Many Students  
	 
	 t1.setLs(l); 
	 t2.setLs(l); 
	 t3.setLs(l); 
	 t4.setLs(l); 
	 
	 et.begin(); 
	 em.persist(s1); 
	 em.persist(s2);
	 em.persist(s3); 
	 em.persist(s4); 
	 em.persist(t1); 
	 em.persist(t2); 
	 em.persist(t3); 
	 em.persist(t4); 
	et.commit(); 
	System.out.println("ManyToMany unidirection mapping is done"); 

}
}
