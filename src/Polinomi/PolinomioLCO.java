package Polinomi;

import java.util.Iterator;

import poo.util.CollezioneOrdinata;
import poo.util.ListaConcatenataOrdinata;

public class PolinomioLCO extends PolinomioAstratto {
	private CollezioneOrdinata<Monomio> lista=new ListaConcatenataOrdinata<>();
	
	public PolinomioLCO factory() { return new PolinomioLCO(); }
	
	public int size() { return lista.size(); }
	
	public Iterator<Monomio> iterator() { return lista.iterator(); }
	
	public void add( Monomio m ) {
		if( m.getCoeff()==0 ) return;
		
		if( lista.contains(m) ) {
			Monomio mc=lista.get(m);
			lista.remove(mc);
			Monomio ms=m.add(mc);
			if(ms.getCoeff()!=0) lista.add(ms);
		}
		else {
			lista.add(m);
		}
	}//add
}//PolinomioLCO
