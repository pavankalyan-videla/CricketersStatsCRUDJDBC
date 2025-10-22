package com.service;

import java.util.List;

import com.exceptions.CricketerNotFoundException;
import com.model.CricketersStats;

public interface CricketerService {
	void addCricketer(CricketersStats cricket);
	List<CricketersStats> getAllCricketers();
	CricketersStats getCricketer(int player_id) throws CricketerNotFoundException;
	void updateCrickter(CricketersStats cricket) throws CricketerNotFoundException;
	void deleteCricketer(int player_id)throws CricketerNotFoundException;
}
