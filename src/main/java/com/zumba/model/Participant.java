package com.zumba.model;
public class Participant{
 private int id,age,batchId; private String name,email,phone,batchName;
 public Participant(){} public Participant(int id,String name,String email,String phone,int age,int batchId){this.id=id;this.name=name;this.email=email;this.phone=phone;this.age=age;this.batchId=batchId;}
 public int getId(){return id;} public void setId(int v){id=v;} public String getName(){return name;} public void setName(String v){name=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPhone(){return phone;} public void setPhone(String v){phone=v;} public int getAge(){return age;} public void setAge(int v){age=v;} public int getBatchId(){return batchId;} public void setBatchId(int v){batchId=v;} public String getBatchName(){return batchName;} public void setBatchName(String v){batchName=v;}
}