package com.ipl.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Player {
     

	    @Id
	    private int pid;

	    private String pname;

	    private String team;

	    private int runs;

	    public Player() {

	    }

	    public Player(int pid, String pname, String team, int runs) {
	        this.pid = pid;
	        this.pname = pname;
	        this.team = team;
	        this.runs = runs;
	    }

	    public int getPid() {
	        return pid;
	    }

	    public void setPid(int pid) {
	        this.pid = pid;
	    }

	    public String getPname() {
	        return pname;
	    }

	    public void setPname(String pname) {
	        this.pname = pname;
	    }

	    public String getTeam() {
	        return team;
	    }

	    public void setTeam(String team) {
	        this.team = team;
	    }

	    public int getRuns() {
	        return runs;
	    }

	    public void setRuns(int runs) {
	        this.runs = runs;
	    }

	    @Override
	    public String toString() {
	        return "Player [pid=" + pid + ", pname=" + pname + ", team=" + team + ", runs=" + runs + "]";
	    }
	}
