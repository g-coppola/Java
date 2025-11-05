package poo.util;

import java.util.Iterator;

public abstract class CollezioneOrdinataAstratta<T extends Comparable<? super T>> implements CollezioneOrdinata<T>{
	
	public boolean equals( Object x ) {
		if( !(x instanceof CollezioneOrdinata) ) return false;
		if( x==this ) return true;
		
		CollezioneOrdinata<T> c=(CollezioneOrdinata)x;
		
		if( this.size()!=c.size() ) return false;
		
		Iterator<T> it1=iterator(), it2=iterator();
		while( it1.hasNext() ) {
			T e1=it1.next();
			T e2=it2.next();
			if( !(e1.equals(e2)) ) return false;
		}
		return true;
	}//equals
	
	public int hashCode() {
		final int M=43;
		int h=0;
		for( T e : this ) 
			h=h*M+e.hashCode();
		return h;
	}//hashCode
	
	public String toString() {
		StringBuilder sb=new StringBuilder(200);
		sb.append("[");
		Iterator<T> it=iterator();
		while( it.hasNext() ) {
			T x=it.next();
			sb.append(x);
			if( it.hasNext() ) sb.append(", ");
		}
		sb.append("]");
		return sb.toString();
	}//toString
}//CollezioneOrdinataAstratta
