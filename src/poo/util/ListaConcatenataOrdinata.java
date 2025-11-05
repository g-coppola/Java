package poo.util;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;

public class ListaConcatenataOrdinata<T extends Comparable<? super T>> extends CollezioneOrdinataAstratta<T> {
	
	private static class Nodo<E> {	//la battezzo statica perchè non uso le istanze della outer class (size e testa)
		E info;
		Nodo<E> next;
		
	}//Nodo
	
	private Nodo<T> testa=null;
	private int size=0, contMod=0;
	
	public int size() { return size; }
	
	public void clear() { testa=null; size=0; contMod++; }
	
	public boolean contains( T e ) {
		Nodo<T> cor=testa;
		
		while( cor!=null ) {
			if( cor.info.equals(e) ) return true;
			if( cor.info.compareTo(e)>0 ) return false;
			cor=cor.next;
		}
		return false;
	}//contains
	
	public T get( T e ) {
		Nodo<T> cor=testa;
		
		while( cor!=null ) {
			if( cor.info.equals(e) ) return cor.info;
			if( cor.info.compareTo(e)>0 ) return null;
			cor=cor.next;
		}
		return null;
	}//get
	
	public boolean isEmpty() { 
		return testa==null;
	}//isEmpty
	
	public boolean isFull() {
		return false;		//perche usando una lista concatenata il concetto di pienezza non c'è (a meno che non si riempie tutta la RAM)
	}//isFull	
	
	public void add( T e ) {
		Nodo<T> n=new Nodo<>(); n.info=e;
		
		if( testa==null || testa.info.compareTo(e)>0 ) { 
			//inserimento in testa
			n.next=testa; testa=n;
		}
		else {
			//inserimento in un punto intermedio o alla fine (lista non vuota)
			Nodo<T> pre=testa, cor=testa.next;
			while( cor!=null && cor.info.compareTo(e)<0 ) {
				pre=cor;
				cor=cor.next;
			}
			//inserisci n tra pre e cor
			pre.next=n;
			n.next=cor;
		}
		size++;
		contMod++;
	}//add
	
	public void remove( T e ) {
		Nodo<T> pre=null, cor=testa;
		while( cor!=null && cor.info.compareTo(e)<0 ) {
			pre=cor;
			cor=cor.next;
		}
		if( cor!= null && cor.info.equals(e) ) {
			if( cor==testa ) testa=testa.next; 
			else pre.next=cor.next;  //bypass
			size--;
			contMod++;
		}
	}//remove
	
	public Iterator<T> iterator() {
		return new IteratoreLista();
	}//iterator
	
	
	private class IteratoreLista implements Iterator<T> {
		private Nodo<T> pre=null, cor=null;
		private int contModIte=contMod;
		
		public boolean hasNext() {
			if( cor==null ) return testa!=null;		//ho degli elementi
			return cor.next!=null;
		}//hasNext
		
		public T next() {
			if( contModIte!=contMod ) throw new ConcurrentModificationException();
			if( !hasNext() ) throw new NoSuchElementException();
			if( cor==null ) cor=testa;
			else {
				pre=cor;
				cor=cor.next;
			}
			//cor punta al nodo corrente
			return cor.info;
		}//next
		
		public void remove() {
			if( contModIte!=contMod ) throw new ConcurrentModificationException();
			if( pre==cor ) throw new IllegalStateException();
			if( cor==testa ) testa=testa.next;
			else {	//cor punta ad un nodo dal secondo all'ultimo
				pre.next=cor.next;
			}
			size--;
			cor=pre;	//arretriamo cor
		}//remove
	}//IteratoreLista
	
	
	public static void main( String[] args ) {
		CollezioneOrdinata<String> cs=new ListaConcatenataOrdinata<>();
		cs.add("lupo");
		cs.add("dado");
		cs.add("casa");
		cs.add("zorro");
		cs.add("tana");
		System.out.println(cs);
		
		Iterator<String> it=cs.iterator();
		System.out.println(it.next());
		cs.add("vate"); cs.remove("zorro");
		
		LinkedList<String> lls=new LinkedList<>();
		lls.add("fuoco"); lls.add("edificio"); lls.add("nano"); lls.add("cavallo");
		System.out.println(lls);
		Iterator<String> its=lls.iterator();
		System.out.println(its.next());
		lls.removeLast();
		System.out.println(its.next());
	}//main
}//ListaConcatenataOrdinata
