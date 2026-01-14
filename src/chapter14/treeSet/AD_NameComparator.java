package chapter14.treeSet;

import java.util.Comparator;

public class AD_NameComparator implements Comparator<AD_Employee>{

	@Override
	public int compare(AD_Employee e1, AD_Employee e2) {
		return e1.name().compareToIgnoreCase(e2.name());
		
	}
	
	

}
