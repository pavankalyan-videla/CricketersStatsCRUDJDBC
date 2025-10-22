package com.dao;

import java.util.List;

import com.exceptions.CricketerNotFoundException;
import com.model.CricketersStats;

public interface CricketersStatsDao {
void save(CricketersStats cricket);
List<CricketersStats> findAll();
CricketersStats findById(int player_id) throws CricketerNotFoundException;
void update(CricketersStats cricket) throws CricketerNotFoundException;
void deleteById(int player_id)throws CricketerNotFoundException;

}
