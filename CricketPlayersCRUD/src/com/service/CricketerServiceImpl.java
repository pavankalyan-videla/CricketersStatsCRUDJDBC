package com.service;

import java.util.List;

import com.dao.CricketersDaoImpl;
import com.dao.CricketersStatsDao;
import com.exceptions.CricketerNotFoundException;
import com.model.CricketersStats;

public class CricketerServiceImpl implements CricketerService {
	CricketersStatsDao dao=new CricketersDaoImpl();

	@Override
	public void addCricketer(CricketersStats cricket) {
		dao.save(cricket);
		
	}

	@Override
	public List<CricketersStats> getAllCricketers() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}

	@Override
	public CricketersStats getCricketer(int player_id) throws CricketerNotFoundException {
		// TODO Auto-generated method stub
		return dao.findById(player_id);
	}

	@Override
	public void updateCrickter(CricketersStats cricket) throws CricketerNotFoundException {
		// TODO Auto-generated method stub
		dao.update(cricket);
	}

	@Override
	public void deleteCricketer(int player_id) throws CricketerNotFoundException {
		// TODO Auto-generated method stub
		dao.deleteById(player_id);
	}

}
