package com.zumba.dao;
import com.zumba.model.Participant; import com.zumba.util.DBConnection; import java.sql.*; import java.util.*;
public class ParticipantDAO{
 private Participant map(ResultSet r)throws SQLException{Participant p=new Participant(r.getInt("id"),r.getString("name"),r.getString("email"),r.getString("phone"),r.getInt("age"),r.getInt("batch_id"));p.setBatchName(r.getString("batch_name"));return p;}
 private String base="select p.*,b.name batch_name from participants p join batches b on p.batch_id=b.id";
 public List<Participant> findAll()throws SQLException{return find("");}
 public List<Participant> findByBatch(int id)throws SQLException{return find(" where p.batch_id="+id);}
 private List<Participant> find(String where)throws SQLException{List<Participant>x=new ArrayList<>();try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement(base+where+" order by p.id");ResultSet r=p.executeQuery()){while(r.next())x.add(map(r));}return x;}
 public void save(Participant p)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement s=c.prepareStatement("insert into participants(name,email,phone,age,batch_id) values(?,?,?,?,?)")){s.setString(1,p.getName());s.setString(2,p.getEmail());s.setString(3,p.getPhone());s.setInt(4,p.getAge());s.setInt(5,p.getBatchId());s.executeUpdate();}}
 public void update(Participant p)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement s=c.prepareStatement("update participants set name=?,email=?,phone=?,age=?,batch_id=? where id=?")){s.setString(1,p.getName());s.setString(2,p.getEmail());s.setString(3,p.getPhone());s.setInt(4,p.getAge());s.setInt(5,p.getBatchId());s.setInt(6,p.getId());s.executeUpdate();}}
 public void delete(int id)throws SQLException{try(Connection c=DBConnection.getConnection();PreparedStatement s=c.prepareStatement("delete from participants where id=?")){s.setInt(1,id);s.executeUpdate();}}
}