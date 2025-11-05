package Polinomi;

import java.util.ArrayList;
import java.util.Iterator;

public class PolinomioAL extends PolinomioAstratto {
	private ArrayList<Monomio> lista=new ArrayList<>();
	
	public PolinomioAL factory() { return new PolinomioAL(); }
	
	public int size() { return lista.size(); }
	
	public Iterator<Monomio> iterator() { return lista.iterator(); }
	
	public void add( Monomio m ) {
		if( m.getCoeff()==0 ) return;
		
		boolean flag=false;
		for( int i=0; i<size() && !flag; ++i ) {
			Monomio mc=lista.get(i);
			if( mc.equals(m) ) {
				Monomio ms=mc.add(m);
				lista.remove(i);
				if( ms.getCoeff()==0) flag=true; 
				else {
					lista.add(i, ms); 
					flag=true;
				}
			}
			else if( mc.compareTo(m)>0 ) {
				lista.add(i,m);
				flag=true;
			}
			
		}
		if( !flag ) lista.add(m);
	}//add
}//PolinomioAL
