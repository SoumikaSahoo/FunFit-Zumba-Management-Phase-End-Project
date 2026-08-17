package com.zumba.dao;
import com.zumba.model.Batch; import com.zumba.util.DBConnection; import java.sql.*; import java.util.*;
public class BatchDAO{
 public List<Batch> findAll() throws SQLException{List<Batch>x=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("select * from batches order by id");ResultSet r=p.executeQuery()){while(r.next())x.add(new Batch(r.getInt("id"),r.getString("name"),r.getString("timing"),r.getInt("capacity")));}return x;}
 public void save(Batch b)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("insert into batches(name,timing,capacity) values(?,?,?)")){p.setString(1,b.getName());p.setString(2,b.getTiming());p.setInt(3,b.getCapacity());p.executeUpdate();}}
 public void update(Batch b)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("update batches set name=?,timing=?,capacity=? where id=?")){p.setString(1,b.getName());p.setString(2,b.getTiming());p.setInt(3,b.getCapacity());p.setInt(4,b.getId());p.executeUpdate();}}
 public void delete(int id)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("delete from batches where id=?")){p.setInt(1,id);p.executeUpdate();}}
}