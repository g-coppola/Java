package poo.util;

import java.util.Iterator;

public interface CollezioneOrdinata<T extends Comparable<? super T>> extends Iterable<T>{
	
	default int size() {
		int c=0;
		for( Iterator<T> it=iterator(); it.hasNext(); it.next(), c++);
		return c;
	}//size
	
	default void clear() {
		Iterator<T> it=iterator();
		while( it.hasNext() ) {
			it.next();
			it.remove();
		}
	}//clear
	
	default boolean contains( T x ) {
		Iterator<T> it=iterator();
		while( it.hasNext() ) {
			T c=it.next();
			if( c.equals(x) ) return true;
		}
		return false;
	}//contains
	
	void add( T x );
	
	default void remove( T x ) {
		Iterator<T> it=iterator();
		while( it.hasNext() ) {
			T c=it.next();
			if( c.equals(x) ) {it.remove(); break; }
		}
	}//remove
	
	default T get( T x ) {
		Iterator<T> it=iterator();
		while( it.hasNext() ) {
			T c=it.next();
			if( c.equals(x) ) return c;
		}
		return null;
	}//get
	
	default boolean isEmpty() {
		Iterator<T> it=iterator();
		return !it.hasNext();
	}//isEmpty
	
	default boolean isFull() { return false; }//isFull
	
}//CollezioneOrdinata
