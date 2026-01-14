package chapter14.treeSet;

import java.util.Comparator;

public class AD_AgeComparator implements Comparator<AD_Employee>{

	@Override
	public int compare(AD_Employee e1, AD_Employee e2) {
		return Integer.compare(e1.age(), e2.age());
	}
}
