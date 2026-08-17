package com.zumba.model;
public class Batch{
 private int id,capacity; private String name,timing;
 public Batch(){} public Batch(int id,String name,String timing,int capacity){this.id=id;this.name=name;this.timing=timing;this.capacity=capacity;}
 public int getId(){return id;} public void setId(int v){id=v;} public String getName(){return name;} public void setName(String v){name=v;}
 public String getTiming(){return timing;} public void setTiming(String v){timing=v;} public int getCapacity(){return capacity;} public void setCapacity(int v){capacity=v;}
}