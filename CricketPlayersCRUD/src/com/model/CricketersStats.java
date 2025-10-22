package com.model;

public class CricketersStats {
private int player_id;
private String name;
private String team;
private String role;
private int runs;
private int wickets;

public CricketersStats(){
	
}
public int getPlayer_id() {
	return player_id;
}
public void setPlayer_id(int player_id) {
	this.player_id = player_id;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getTeam() {
	return team;
}
public void setTeam(String team) {
	this.team = team;
}
public String getRole() {
	return role;
}
public void setRole(String role) {
	this.role = role;
}
public int getRuns() {
	return runs;
}
public void setRuns(int runs) {
	this.runs = runs;
}
public int getWickets() {
	return wickets;
}
public void setWickets(int wickets) {
	this.wickets = wickets;
}
public CricketersStats(int player_id, String name, String team, String role, int runs, int wickets) {
	super();
	this.player_id = player_id;
	this.name = name;
	this.team = team;
	this.role = role;
	this.runs = runs;
	this.wickets = wickets;
}
@Override
public String toString() {
	return "CricketersStats [player_id=" + player_id + ", name=" + name + ", team=" + team + ", role=" + role
			+ ", runs=" + runs + ", wickets=" + wickets + "]";
}

}
