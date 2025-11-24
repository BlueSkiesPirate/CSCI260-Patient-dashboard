package Default;

import java.sql.Date;

public class Patient {
	String name;
	String id; // This is the key
	String address;
	int height; //inches
	double weight;
	Date DOB;
	Date DateOfFirstVisit;
	Date MostRecentVisit;
	
	Patient(String name,String id,String address,int height,double weight,Date DOB,Date DateOfFirstVisit, Date MostRecentVisit){
		this.name = name;
		this.id = id; // This is the key
		this.address= address;
		this.height= height; //inches
		this.weight= weight;
		this.DOB =DOB;
		this.DateOfFirstVisit= DateOfFirstVisit;
		this.MostRecentVisit= MostRecentVisit;
	}
	
	
	public String getName() {
	    return name;
	}

	public void setName(String name) {
	    this.name = name;
	}

	public String getId() {
	    return id;
	}

	public void setId(String id) {
	    this.id = id;
	}

	public String getAddress() {
	    return address;
	}

	public void setAddress(String address) {
	    this.address = address;
	}

	public int getHeight() {
	    return height;
	}

	public void setHeight(int height) {
	    this.height = height;
	}

	public double getWeight() {
	    return weight;
	}

	public void setWeight(double weight) {
	    this.weight = weight;
	}

	// ---- Date fields (with defensive copying) ----

//	public Date getDOB() {
//
//	}
//
//	public void setDOB(Date DOB) {
//
//	}
//
//	public Date getDateOfFirstVisit() {
//
//	}
//
//	public void setDateOfFirstVisit(Date dateOfFirstVisit) {
//	   
//	}
//
//	public Date getMostRecentVisit() {
//
//	}
//
//	public void setMostRecentVisit(Date mostRecentVisit) {
//	   
//	}

	
	
	

public int get_age(Date DOB) {
	return 2;
}

public int get_time_as_patient() {
	return 1;
}

public int get_time_sincee_last_visit(){
	return 1;
}

}