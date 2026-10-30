package com.medicare.doctorservice.model;
import jakarta.persistence.*;
@Entity
public class Doctor {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false) private String name;
 @Column(nullable=false) private String specialization;
 @Column(nullable=false) private String facility;
 @Column(nullable=false) private String availableFrom;
 @Column(nullable=false) private String availableTo;
 public Doctor() {}
 public Doctor(String name,String specialization,String facility,String availableFrom,String availableTo){this.name=name;this.specialization=specialization;this.facility=facility;this.availableFrom=availableFrom;this.availableTo=availableTo;}
 public Long getId(){return id;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getSpecialization(){return specialization;} public void setSpecialization(String v){specialization=v;}
 public String getFacility(){return facility;} public void setFacility(String v){facility=v;}
 public String getAvailableFrom(){return availableFrom;} public void setAvailableFrom(String v){availableFrom=v;}
 public String getAvailableTo(){return availableTo;} public void setAvailableTo(String v){availableTo=v;}
}
