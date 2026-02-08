package com.libraryprojec;

public abstract class LibraryItem {
	
	private int id;
	private String tittle;
	private boolean isIssued;
	
	public LibraryItem(int id, String tittle) {
		super();
		this.id = id;
		this.tittle = tittle;
		this.isIssued = false;
	}
	
	public int getId() {
		return id;
	}
	public String getTittle() {
		return tittle;
	}
	public boolean isIssued() {
		return isIssued;
	}
	
	public void setIssued(boolean issued) {
        this.isIssued = issued;
    }
	
	public  abstract void showDetails();

}
