package DebtBook;

public class Dept {
private String Name;
private double Amount;
private String Date;
private String Note;

Dept(String name,double amount,String date,String note){
	this.Name=name;
	this.Amount=amount;
	this.Date=date;
	this.Note=note;
	
}
public String GetName() {
	return Name;
}
public double GetAmount() {
	return Amount;
}
public String GetNote() {
	return Note;
}
public String GetDate() {
	return Date;
}

public String tostring() {
	return "Name:,"+Name+",Amount"+Amount+",Date:"+Date+",Note:"+Note;
	
}
}
