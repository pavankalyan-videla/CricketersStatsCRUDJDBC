package com.controller;

import java.util.List;

import com.exceptions.CricketerNotFoundException;
import com.model.CricketersStats;
import com.service.CricketerService;
import com.service.CricketerServiceImpl;

public class CricketerApp {
public static void main(String[] args) {
	CricketerService service=new CricketerServiceImpl();
	service.addCricketer(new CricketersStats(77,"shubman Gill","India","Batter,Captain",6000,0));
	service.addCricketer(new CricketersStats(18,"Virat Kohli","India","Batter",27599,9));
	service.addCricketer(new CricketersStats(45,"Rohit Sharma","India","Batter",11176,497));
	service.addCricketer(new CricketersStats(73,"Mohammed Siraj","India","Bowler",220,200));
	service.addCricketer(new CricketersStats(33,"Hardik Pandya","India","Allrounder",4296,206));
	service.addCricketer(new CricketersStats(22,"Kane Williamson","NewZealand","Batter",19086,73));
	service.addCricketer(new CricketersStats(37,"jacques kallis","SouthAfrica","Allrounder",25534,577));
	System.out.println("Cricketers Saved Successfully");
	
	List<CricketersStats> allCrics=service.getAllCricketers();
	for(CricketersStats all:allCrics) {
		System.out.println(all);
	}
	System.out.println("fetch cricketer with player_id 45");
	try {
		CricketersStats fetchCricketer=service.getCricketer(45);
		System.out.println("cric found:"+fetchCricketer);
		
	}catch(CricketerNotFoundException e) {
		e.printStackTrace();
	}
	
	System.out.println("updating cricketer with player_id 45");
	try {
		service.updateCrickter(new CricketersStats(45,"Rohit Gurunath Sharma","India","Batter",11176,497));
		System.out.println("Cricketer updated successfully");
	}catch(CricketerNotFoundException e) {
		e.printStackTrace();	
	}
	System.out.println("deleting cricketer with id 37");
	try {
		service.deleteCricketer(37);
		
	}catch(CricketerNotFoundException e) {
		e.printStackTrace();
	}
}
}
