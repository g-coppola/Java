package LinkedList;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public class LinkedList<T> extends AbstractList<T>{
	
	private static class Nodo<E>{
		E info;
		Nodo<E> next, prior;
	}//Nodo
	
	private enum Move { UNKNOWN, FORWARD, BACKWARD }
	
	private Nodo<T> first=null, last=null;
	
	private int size=0, modCounter=0;
	
	public int size() { return size; }
	
	public void clear() { 
		first=null; last=null; size=0; 
		modCounter++;
	}//clear
/*
	public void addFirst( T e ) {
		ListIterator<T> lit=this.listIterator();
		lit.add(e);
	}//addFirst
*/
	public void addFirst( T e ) {
		Nodo<T> n=new Nodo<>();
		n.info=e; n.next=first; n.prior=null;
		if( first!=null ) first.prior=n;
		else last=n;
		first=n;
		size++;
		modCounter++;
	}//addFirst
/*
	public void addLast( T e ) {
		ListIterator<T> lit=this.listIterator( size() );
		lit.add(e);		
	}//addLast
	
	public T getFirst() {
		return this.listIterator().next();
	}//getFirst
	
	public T getLast() {
		return this.listIterator(size()).previous();
	}//getLast
	
	public T removeFirst() {
		ListIterator<T> lit=this.listIterator();
		T x=lit.next();
		lit.remove();
		return x;
	}//removeFirst
	
	public T removeLast() {
		ListIterator<T> lit=this.listIterator(size());
		T x=lit.previous();
		lit.remove();
		return x;
	}//removeLast
*/
	
	public void addLast( T e ) {
		Nodo<T> n=new Nodo<>();
		n.info=e;
		n.prior=last; n.next=null;
		if( first!=null ) last.next=n;
		else first=n;
		last=n;
		size++;
		modCounter++;
	}//addLast
	
	public T getFirst() {
		return first.info;
	}//getFirst
	
	public T getLast() {
		return last.info;
	}//getLast
	
	public T removeFirst() {
		if( first==null ) throw new NoSuchElementException();
		T x=first.info;
		if( first==last ) { first=last=null; }
		else { first=first.next; first.prior=null; }
		size--;
		modCounter++;
		return x;
	}//removeFirst
	
	public T removeLast() {
		if( first==null ) throw new NoSuchElementException();
		T x=last.info;
		if( first==last ) { first=last=null; }
		else { last=last.prior; last.next=null; }
		size--;
		modCounter++;
		return x;
	}//removeLast
	
	public void add( T e ) { addLast(e); }//add
	
	public Iterator<T> iterator(){ return new ListIteratore(); }
	
	public ListIterator<T> listIterator(){ return new ListIteratore(); }
	
	public ListIterator<T> listIterator( int pos ) { return new ListIteratore(pos); }
	
	private class ListIteratore implements ListIterator<T>{
		
		private Nodo<T> pre=null, cor=null;
		//la freccia del list iterator e' (logicamente) tra i nodi pre e cor;
		//dopo una next(), il nodo corrente è puntato da pre;
		//dopo una previous(), il nodo corrente è puntato da cor.
		
		private Move lastMove=Move.UNKNOWN;
		private int modCounterMirror=modCounter;
		private int indice=0;
		
		public ListIteratore() {
			pre=null; cor=first;
		}
		public ListIteratore( final int pos ) {
			if( pos<0 || pos>size ) 
				throw new IllegalArgumentException();
			pre=null; cor=first;
			for( int i=0; i<pos; ++i ) {
				pre=cor; 
				cor=cor.next; 
				indice++;
			}
		}
		
		public boolean hasNext() {
			return cor!=null;
		}//hasNext
		
		public T next() {
			if( modCounterMirror!=modCounter ) 
				throw new ConcurrentModificationException();
			if( !hasNext() ) throw new NoSuchElementException();
			lastMove=Move.FORWARD;
			pre=cor; cor=cor.next;
			indice++;
			return pre.info;
		}//next
		
		public void remove() {
			if( modCounterMirror!=modCounter ) 
				throw new ConcurrentModificationException();
			if( lastMove==Move.UNKNOWN ) 
				throw new IllegalStateException();
			Nodo<T> r=null; //nodo da r(imuove
			if( lastMove==Move.FORWARD )
				r=pre;
			else
				r=cor;
			if( r==first ) {
				first=first.next;
				if( first==null ) last=null;
				else first.prior=null;
			}
			else if( r==last ) {
				last=last.prior;
				last.next=null;
			}
			else {//r è un nodo intermedio - occorrono due bypass
				r.prior.next=r.next;
				r.next.prior=r.prior;
			}
			//riposizionare la freccia dell'iterator
			if( lastMove==Move.FORWARD )
				pre=r.prior;
			else 
				cor=r.next;
			size--;
			indice--;
			lastMove=Move.UNKNOWN;
			modCounter++;
			modCounterMirror++;
		}//remove
		
		public boolean hasPrevious() { 
			return pre!=null;
		}//hasPrevious
		
		public T previous() { 
			if( modCounterMirror!=modCounter ) 
				throw new ConcurrentModificationException();
			if( !hasPrevious() ) 
				throw new NoSuchElementException();
			lastMove=Move.BACKWARD;
			cor=pre; pre=pre.prior;
			indice--;
			return cor.info;
		}//previous
		
		public void add( T e ) {
			if( modCounterMirror!=modCounter ) 
				throw new ConcurrentModificationException();
			Nodo<T> n=new Nodo<>();
			n.info=e;
		    //n va messo prima di cor
			n.next=cor;
			//n deve seguire pre
			n.prior=pre; 
			if( cor!=null ) cor.prior=n;
			if( pre!=null ) pre.next=n;
			//aggiustare posizione iteratore
			pre=n;
			//aggiornare eventualmente first e/o last
			if( n.next==first ) first=n;
			if( n.prior==last ) last=n;
			size++;
			indice++;
			lastMove=Move.UNKNOWN;
			modCounter++;
			modCounterMirror++;			
		}//add
		
		public void set( T e ) {
			if( modCounterMirror!=modCounter ) 
				throw new ConcurrentModificationException();
			if( lastMove==Move.UNKNOWN )
				throw new IllegalStateException();
			if( lastMove==Move.FORWARD )
				pre.info=e;
			else
				cor.info=e;
		}//set
		
		public int nextIndex() { 
			if( cor==null ) return size();
			return indice;
			
		}//nextIndex
		public int previousIndex() {
			if ( pre==null ) return -1;
			return indice-1;
		}//previousIndex
		
	}//ListIterator
	
	public static void main( String[] args ) {
		LinkedList<Integer> l=new LinkedList<>();
		l.addLast(12); l.addLast(2); l.addFirst(30); l.addLast(-1); 
		l.addLast(5);
		System.out.println(l);
		List.sort( l, (i1,i2)->{ 
			return i1<i2?-1:i1>i2?1:0;
		},true );
		System.out.println(l);
	}//main
	
}//LinkedList
