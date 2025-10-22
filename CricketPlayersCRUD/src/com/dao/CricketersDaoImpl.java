package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.exceptions.CricketerNotFoundException;
import com.model.CricketersStats;
import com.util.DbConnectionUtil;

public class CricketersDaoImpl implements CricketersStatsDao {
	public void save(CricketersStats cricket) {
		String sql="insert into cricketers(player_id,name,team,role,runs,wickets) values(?,?,?,?,?,?)";
		try(Connection con = DbConnectionUtil.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
			pst.setInt(1, cricket.getPlayer_id());
			pst.setString(2, cricket.getName());
			pst.setString(3, cricket.getTeam());
			pst.setString(4, cricket.getRole());
			pst.setInt(5,cricket.getRuns());
			pst.setInt(6, cricket.getWickets());
			pst.executeUpdate();
			System.out.println("CrickterSaved:"+cricket);
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public List<CricketersStats> findAll() {
		String sql="select * from cricketers";
		List<CricketersStats> cricket=new ArrayList<>();
		try(Connection con=DbConnectionUtil.getConnection();
				PreparedStatement pst=con.prepareStatement(sql)){
		ResultSet res=pst.executeQuery();
		while(res.next()) {
			CricketersStats cric=new CricketersStats();
			cric.setPlayer_id(res.getInt(1));
			cric.setName(res.getString(2));
			cric.setTeam(res.getString(3));
			cric.setRole(res.getString(4));
			cric.setRuns(res.getInt(5));
			cric.setWickets(res.getInt(6));
			
			cricket.add(cric);
			
		}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return cricket;
	}

	@Override
	public CricketersStats findById(int player_id) throws CricketerNotFoundException {
		String sql="select * from cricketers where player_id=?";
		CricketersStats cric=new CricketersStats();
		try(Connection con = DbConnectionUtil.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
			pst.setInt(1, player_id);
			ResultSet res=pst.executeQuery();
			if(res.next()) {
				cric.setPlayer_id(res.getInt(1));
				cric.setName(res.getString(2));
				cric.setTeam(res.getString(3));
				cric.setRole(res.getString(4));
				cric.setRuns(res.getInt(5));
				cric.setWickets(res.getInt(6));
			}else {
				throw new CricketerNotFoundException("player_id not found"+player_id);
			}
		}catch(SQLException e) {
				e.printStackTrace();
			}
		return cric;
	}

	@Override
	public void update(CricketersStats cricket) throws CricketerNotFoundException {
		String sql="update cricketers set name=?,team=?,role=?,runs=?,wickets=? where player_id=?";
		try (Connection con = DbConnectionUtil.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
			pst.setString(1, cricket.getName());
			pst.setString(2,cricket.getTeam());
			pst.setString(3,cricket.getRole());
			pst.setInt(4, cricket.getRuns());
			pst.setInt(5, cricket.getWickets());
			pst.setInt(6,cricket.getPlayer_id());
			int rowsAffected=pst.executeUpdate();
			if(rowsAffected>0) {
				System.out.println("updated successfully:"+cricket.getPlayer_id()+"\t"+cricket.getName()+"\t"+cricket.getTeam()+"\t"+cricket.getRole()+"\t"+cricket.getRuns()+"\t"+cricket.getWickets());
			}else {
				throw new CricketerNotFoundException("player_id not found"+cricket.getPlayer_id());
				
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		
	}

	@Override
	public void deleteById(int player_id) throws CricketerNotFoundException {
		String sql="delete from cricketers where player_id=?";
		try (Connection con = DbConnectionUtil.getConnection();
                PreparedStatement pst = con.prepareStatement(sql)) {
            pst.setInt(1, player_id);
            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
            	System.out.println("cricketer with player_id"+player_id+"has deleted successfully");
            	}else {
            		throw new CricketerNotFoundException("player_id not found"+player_id);
            	}
            }catch(SQLException e) {
            	e.printStackTrace();
	}
		
	}

}
