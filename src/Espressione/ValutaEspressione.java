package Espressione;

import java.util.Scanner;
import java.util.Stack;
import java.util.StringTokenizer;
import java.util.Comparator;
import java.util.List;


class MioComparatore implements Comparator<String> {
	public int compare( String s1, String s2 ) {
		if( s1.equals("^") || 
				( (s1.equals("*") || s1.equals("/") || s1.equals("%") ) && (s2.equals("+") || s2.equals("-") ) )) return 1;
		else if( s2.equals("^") || 
				( ( s1.equals("+") || s1.equals("-") ) && (s2.equals("*") || s2.equals("/") || s2.equals("%") ) ) ) return -1;
		return 0;
		
	}
}	
public class ValutaEspressione {
	static String linea;
	
	public static int valutaEspressione( StringTokenizer st ) {
		Stack<Integer> operandi=new Stack<>();
		Stack<String> operatori=new Stack<>();
		String[] lop= {"+","-","*","/","%","^"};
		List<String> op=java.util.Arrays.asList(lop);
		
		MioComparatore c=new MioComparatore();
		int ris=0;
		
		
		if( linea.charAt(0)=='-' ) {
			st.nextToken(); 
			String s=st.nextToken();
			operandi.push(-Integer.parseInt(s));
		}
		
		while( st.hasMoreTokens() ) {
			String tk=st.nextToken();
			if ( tk.equals("(") ) operandi.push(valutaEspressione(st));
			else if( op.contains(tk) ) {
				if( operatori.size()==0 || c.compare(tk,operatori.peek())>0) 
					operatori.push(tk);
				else {
					while ( operatori.size()>0 && c.compare(tk,operatori.peek())<0 ) {
						String oper=operatori.pop();
						int o2=operandi.pop();
						int o1=operandi.pop();
						ris = valutaRisultato(oper,o1,o2);
						operandi.push(ris);
					}
					operatori.push(tk);
				}
			}
			else operandi.push(Integer.parseInt(tk));
			System.out.println(operandi);
			System.out.println(operatori);
		}
		
		while( !operatori.isEmpty() ) {
			String oper=operatori.pop();
			int o2=operandi.pop();
			int o1=operandi.pop();
			ris=valutaRisultato(oper,o1,o2);
			operandi.push(ris);
			System.out.println();
			System.out.println("op");
			System.out.println(o1+oper+o2+"");
			System.out.println(operandi);
			System.out.println(operatori);
		}
		
		return operandi.pop();
	}
	
	public static int valutaRisultato(String oper, int o1, int o2) {
		int ris;
		
		switch(oper) {
		case "+" : ris=o1+o2; break;
		case "-" : ris=o1-o2; break;
		case "%" : ris=o1%o2; break;
		case "/" : ris=o1/o2; break;
		case "*" : ris=o1*o2; break;
		default  : ris=(int)Math.pow(o1, o2); break;
		}
		return ris;
	}

	public static void main( String[] args ) {
		String SNG="[\\+\\-\\*/\\%\\^]";
		String NUM="\\d+";
		String EXPR="((\\(?)+("+SNG+")?"+NUM+SNG+"("+NUM+")?(\\)?)+)+";	//TODO [RIGUARDARE --> ((2+1)-(1+1) NON VALE]
		
		Scanner sc=new Scanner( System.in );
		System.out.print("> ");
		linea=sc.nextLine();
		
		if( linea.matches(EXPR) ) {
			StringTokenizer st=new StringTokenizer(linea,"+-*/%^()",true);
		
			System.out.println(valutaEspressione(st));
		
		}
		
		sc.close();
		
		
	}
	
}
