package Espressione;

import java.awt.*;
import java.awt.event.*;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;
import java.util.StringTokenizer;

import javax.swing.*;

class MioComparatore implements Comparator<String> {
	public int compare( String s1, String s2 ) {
		if( s1.equals("^") || 
				( ( s1.equals("*") || s1.equals("/") || s1.equals("%") ) && ( s2.equals("+") || s2.equals("-") ) ) ) return 1;
		else if( s2.equals("^") || 
				( ( s1.equals("+") || s1.equals("-") ) && ( s2.equals("*") || s2.equals("/") || s2.equals("%") ) ) ) return -1;
		return -1;
	}//compare
}//MioComparatore

class FinestraGUI extends JFrame implements ActionListener {	
	static String[] lop= {"+","-","*","/","%","^"};
	static List<String> op=java.util.Arrays.asList(lop);	
	private JTextField espressione;
	private String EXPR=exprRegex();
	static String linea;
	
	private static String exprRegex() {
		String OP="[\\+\\-\\*/\\%\\^]";
		String NUM="\\d+";
		String PA="\\(*";
		String PC="\\)*";
		String ESPR=PA+"\\-?"+NUM+"("+OP+PA+NUM+PC+")+"+PC;
		return ESPR;
	}//exprRegex
	
	public FinestraGUI() {
		setTitle("Valutatore Espressione");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		JPanel p=new JPanel();
		p.add(new JLabel("Scrivi espressione", JLabel.RIGHT));
		p.add(espressione=new JTextField("",25));
		add(p, BorderLayout.CENTER);
		espressione.addActionListener(this);
		setLocation(400,400);
		setSize(450,150);
	}
	
	public void actionPerformed(ActionEvent e) {
		linea=espressione.getText();
		if( !linea.matches(EXPR) ) {
			espressione.setText("Espressione non valida!");
			return;
		}
		
		StringTokenizer st=new StringTokenizer(linea,"+-*/%^()",true);
		int ris=valutaEspressione(st);
		espressione.setText(""+ris);
		return;
	}
	
	private static int valutaEspressione( StringTokenizer st ) {
		Stack<Integer> operandi=new Stack<>();
		Stack<String> operatori=new Stack<>();
		
		MioComparatore c=new MioComparatore();
		int ris=0;
		
		
		if( linea.charAt(0)=='-' ) 
			operandi.push(0);
		
		while( st.hasMoreTokens() ) {
			String tk=st.nextToken();
			if ( tk.equals("(") ) operandi.push(valutaEspressione(st));
			else if( tk.equals(")") ) { opera(operandi,operatori,ris); return operandi.pop(); }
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
		}
		opera(operandi,operatori,ris);
		return operandi.pop();
	}//valutaEspressione
	
	private static int valutaRisultato(String oper, int o1, int o2) {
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
	}//valutaRisultato
	
	private static void opera( Stack<Integer> operandi, Stack<String> operatori, int ris ) {
		while( !operatori.isEmpty() ) {
			String oper=operatori.pop();
			int o2=operandi.pop();
			int o1=operandi.pop();
			ris=valutaRisultato(oper,o1,o2);
			operandi.push(ris);
		}
	}//opera
}//FinestraGUI
	
public class ValutaEspressioneGUI {
	public static void main( String[] args ) {
		FinestraGUI fc=new FinestraGUI();
	    fc.setVisible(true);
	}//main
}//ValutaEspressioneGUI

