package Polinomi;

import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class PolinomioSet extends PolinomioAstratto{
	private Set<Monomio> set=new TreeSet();
	
	public PolinomioSet factory() { return new PolinomioSet(); }
	
	public int size() { return set.size(); }
	
	public Iterator<Monomio> iterator() { return set.iterator(); }
	
	public void add( Monomio m ) {
		if( m.getCoeff()==0 ) return;
		if( set.contains(m) ) {
			System.out.println(set.contains(m));
			for( Monomio mc : set ) {
				if ( mc.equals(m) ) {
					Monomio ms=mc.add(m);
					System.out.println(m+", "+mc+" = "+ms);
					set.remove(mc);
					if( ms.getCoeff()==0 ) break;
					else { set.add(ms); break; }
				}
			}
		}
		else set.add(m);
		
		System.out.println(set);
	}//add
}//PolinomioSet