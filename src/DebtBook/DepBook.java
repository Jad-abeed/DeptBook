package DebtBook;

import java.util.ArrayList;

public class DepBook {

	private ArrayList<Dept> deptors = new ArrayList<>();

	/*
	 * public void addDebtor(Dept d) { deptors.add(d); }
	 */

	public void addDebtor(Dept d) {
		deptors.add(d);
	}
	
	  public void showAll() { if (deptors.isEmpty()) {
	  System.out.println("📭 لا يوجد أي ديون مسجلة."); } else { for (Dept d :
	  deptors) { System.out.println(d); } } }
	

	public void removeDept(String Name) {
		boolean removed = deptors.removeIf(d -> d.GetName().equalsIgnoreCase(Name));
		if (removed) {
			System.out.println("✅ تم الحذف");
		} else {
			System.out.println("⚠️ لم يتم العثور على اسم مطابق");
		}
	}

	// جديد: لتسهيل العرض في الجدول
	public ArrayList<Dept> getAll() {
		return deptors;
	}
}
