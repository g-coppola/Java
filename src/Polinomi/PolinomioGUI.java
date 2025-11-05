package Polinomi;

import java.awt.*;
import java.awt.event.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.LinkedList;
import java.util.StringTokenizer;
import javax.swing.*;


class FrameGUI extends JFrame {
	private LinkedList<JCheckBox> listaBox=new LinkedList<>();
	private LinkedList<Polinomio> listaPolinomi=new LinkedList<>();
	private Polinomio polinomio;
	private JTextField verifica;
	private enum Tipo { PolinomioArrayList, PolinomioLinkedList, 
						PolinomioMap, PolinomioSet, PolinomioListaConcatenata};
	private Tipo tipo=Tipo.PolinomioMap;
	private String titolo="PolinomioGUI";
	private String impl=" Map";
	private JMenuItem scrivi, apri, salva, salvaConNome, about;
	private JPanel p;
	private JButton bott;
	private FrameScriviPolinomio fSP=null;
	private FrameVisualizzaPolinomi fVP=null;
	private File fileSalvataggio;
	
	private static String regexPolinomio() {
		String SIGN="[\\-\\+]";
		String COEF="\\d+";
		String LETT="[xX](\\^([2-9]|1\\d)\\d*)?";
		
		String UMON="("+COEF+"|"+LETT+"|"+COEF+LETT+")"; 
		
		String POL="\\-?"+UMON+"("+SIGN+UMON+")*";
		
		return POL;
	}
	
	
	public FrameGUI() {
		setTitle(titolo+impl);
		setDefaultCloseOperation( JFrame.DO_NOTHING_ON_CLOSE );
        addWindowListener( new WindowAdapter() {
	        public void windowClosing(WindowEvent e){
	       	 if( consensoUscita() ) System.exit(0);
	        }
	     } );
        
        RadioButtonFrame rBF=new RadioButtonFrame();
        rBF.setVisible(true);
        
        AscoltatoreEventiAzione listener=new AscoltatoreEventiAzione();
        
        JMenuBar menuBar=new JMenuBar();
        this.setJMenuBar(menuBar);
        
        JMenu file=new JMenu("File");
        menuBar.add(file);
        apri=new JMenuItem("Apri");
        file.add(apri);
        apri.addActionListener(listener);
        salva=new JMenuItem("Salva");
        file.add(salva);
        salva.addActionListener(listener);
        salvaConNome=new JMenuItem("Salva con Nome");
        file.add(salvaConNome);
        salvaConNome.addActionListener(listener);        

        JMenu aggiungi=new JMenu("AggiungiPolinomio");
        menuBar.add(aggiungi);
        scrivi=new JMenuItem("Scrivi");
        aggiungi.add(scrivi);
        scrivi.addActionListener(listener);
        
        JMenu help= new JMenu("Help");
        about=new JMenuItem("About");
        help.add(about);
        about.addActionListener(listener);
        menuBar.add(help);
        
        
        p=new JPanel();
        bott=new JButton("VISUALIZZA POLINOMI");
        p.add(bott);
        bott.addActionListener(listener);
        add(p,BorderLayout.CENTER);
        
        setSize(550,250);
        setLocation(400,200);
	}
	
	
	private class RadioButtonFrame extends JFrame implements ActionListener {
		private JRadioButton buttonAL, buttonLL, buttonSet, buttonMap, buttonLCO;
		private Tipo tipo=Tipo.PolinomioMap;
		private JLabel etichetta;
		private JPanel pannello;
		private ButtonGroup gruppo;
		
		public RadioButtonFrame() {
			setTitle("Programma Polinomi");
			setSize(430,200);
			setLocation(400,200);
			setDefaultCloseOperation( JFrame.DO_NOTHING_ON_CLOSE );
			
			addWindowListener( new WindowAdapter() {
				public void windowClosing(WindowEvent e) {
					if( tipo==Tipo.PolinomioArrayList )
						polinomio=new PolinomioAL();
					else if( tipo==Tipo.PolinomioLinkedList ) 
						polinomio=new PolinomioLL();
					else if( tipo==Tipo.PolinomioListaConcatenata ) 
						polinomio=new PolinomioLCO();
					else if( tipo==Tipo.PolinomioSet ) 
						polinomio=new PolinomioSet();
					else
						polinomio=new PolinomioMap();
					
					
					FrameGUI.this.setTitle(titolo+impl);
	 				FrameGUI.this.setVisible(true);
	 				dispose();	
				}
			});
			
			etichetta=new JLabel("Scegli il tipo di implementazione...");
			etichetta.setFont(new Font("Times New Roman", Font.BOLD, 26));
			add(etichetta, BorderLayout.CENTER);
			
			pannello=new JPanel();
			gruppo=new ButtonGroup();
			buttonAL=new JRadioButton("ArrayList",false);
			buttonLL=new JRadioButton("LinkedList",false);
			buttonSet=new JRadioButton("Set",false);
			buttonMap=new JRadioButton("Map",true);
			buttonLCO=new JRadioButton("LCO",false);
			buttonAL.addActionListener(this);
			buttonLL.addActionListener(this);
			buttonSet.addActionListener(this);
			buttonMap.addActionListener(this);
			buttonLCO.addActionListener(this);
			gruppo.add(buttonAL);
			gruppo.add(buttonLL);
			gruppo.add(buttonSet);
			gruppo.add(buttonMap);
			gruppo.add(buttonLCO);
			pannello.add(buttonAL);
			pannello.add(buttonLL);
			pannello.add(buttonSet);
			pannello.add(buttonMap);
			pannello.add(buttonLCO);
			add(pannello, BorderLayout.SOUTH);
		}
		
		public void actionPerformed(ActionEvent e) {
			if( e.getSource()==buttonAL) {
				impl=" AL";
				tipo=Tipo.PolinomioArrayList;
				FrameGUI.this.setTitle(titolo+impl);
			}
			else if( e.getSource()==buttonLL ) {
				impl=" LL";
				tipo=Tipo.PolinomioLinkedList;
				FrameGUI.this.setTitle(titolo+impl);
			}
			else if( e.getSource()==buttonLCO ) {
				impl=" LCO";
				tipo=Tipo.PolinomioListaConcatenata;
				FrameGUI.this.setTitle(titolo+impl);
			}
			else if ( e.getSource()==buttonSet ) {
				impl=" Set";
				tipo=Tipo.PolinomioSet;
				FrameGUI.this.setTitle(titolo+impl);
			}
			else {
				impl=" Map";
				tipo=Tipo.PolinomioMap;
				FrameGUI.this.setTitle(titolo+impl);
			}
		}
	}//RadioButtonFrame
	
	
	private class FrameScriviPolinomio extends JFrame implements ActionListener {
		private JButton ok;
		
		public FrameScriviPolinomio() {
			setSize(430,200);
			setLocation(470,300);
			setDefaultCloseOperation( JFrame.DO_NOTHING_ON_CLOSE );
			addWindowListener( new WindowAdapter() {
		        public void windowClosing(WindowEvent e){
		       	 	dispose();
		        }
		     } );
			
			JPanel p=new JPanel();
	        p.add(new JLabel("Inserisci polinomio ", JLabel.RIGHT));
	        p.add(verifica=new JTextField("",20));
	        p.add(ok=new JButton("OK"));
	        add(p);
	        
	        ok.addActionListener(this);
	        verifica.addActionListener(this);  
		}
		
		public void actionPerformed(ActionEvent evt) {
        	if ( evt.getSource()==ok || evt.getSource()==verifica ) {
        		if( !verifica.getText().matches(regexPolinomio()) ) 
        			verifica.setText("Polinomio Invalido!");
        		else {
        			costruisciPolinomio(verifica.getText());
        			listaPolinomi.add(polinomio);
        			JCheckBox boxPol=new JCheckBox(""+polinomio,false);
        			listaBox.add(boxPol);
        			azzeraPolinomio();
        			this.dispose();
        		}
        	}
        }
	}//FrameScriviPolinomio
	
	
	private class FrameVisualizzaPolinomi extends JFrame implements ActionListener{
		private JMenuItem somma,moltiplicazione,derivata,valore,rimuovi;
		public FrameVisualizzaPolinomi() {
			setSize(750,200);
			setLocation(310,260);
			setDefaultCloseOperation( JFrame.DO_NOTHING_ON_CLOSE );
			addWindowListener( new WindowAdapter() {
		        public void windowClosing(WindowEvent e){
		       	 	dispose();
		        }
		     } );
			
			JPanel p=new JPanel();
			for( JCheckBox box : listaBox ) {
				p.add(box);
				repaint();
				revalidate();
			}
			add(p,BorderLayout.WEST);
			
			JMenuBar menuBar=new JMenuBar();
	        this.setJMenuBar(menuBar);
			
			JMenu comandi=new JMenu("Comandi");
	        menuBar.add(comandi);
	        somma=new JMenuItem("Somma");
	        comandi.add(somma);
	        somma.addActionListener(this);
	        moltiplicazione=new JMenuItem("Moltiplicazione");
	        comandi.add(moltiplicazione);
	        moltiplicazione.addActionListener(this);
	        derivata=new JMenuItem("Derivata");
	        comandi.add(derivata);
	        derivata.addActionListener(this);
	        valore=new JMenuItem("Valore");
	        comandi.add(valore);
	        valore.addActionListener(this);
	        rimuovi=new JMenuItem("Rimuovi");
	        comandi.add(rimuovi);
	        rimuovi.addActionListener(this);	
		}
		
		public void actionPerformed(ActionEvent e ) {
			if( e.getSource()==rimuovi ) {
				if( boxSelezionate().size()==1 ) {
					int i=boxSelezionate().get(0);
					listaBox.remove(i);
					listaPolinomi.remove(i);
					dispose();
				}
				else JOptionPane.showMessageDialog( null, "Seleziona un solo Polinomio \n", 
													"", JOptionPane.PLAIN_MESSAGE );
			}
			else if( e.getSource()==somma ) {
				if( boxSelezionate().size()!=2 ) 
					JOptionPane.showMessageDialog( null,
		  					   "Seleziona due Polinomi \n",
		  					 "", JOptionPane.PLAIN_MESSAGE );
				else {
					int i=boxSelezionate().get(0);
					int j=boxSelezionate().get(1);
					polinomio=listaPolinomi.get(i).add(listaPolinomi.get(j));
					listaPolinomi.add(polinomio);
					listaBox.add(new JCheckBox(""+polinomio,false));
					azzeraPolinomio();
					dispose();
				}
			}
			else if( e.getSource()==moltiplicazione ) {
				if( boxSelezionate().size()!=2 ) {
					JOptionPane.showMessageDialog( null,
		  					   "Seleziona due Polinomi \n",
		  					   "", JOptionPane.PLAIN_MESSAGE );
				}
				else {
					int i=boxSelezionate().get(0);
					int j=boxSelezionate().get(1);
					polinomio=listaPolinomi.get(i).mul(listaPolinomi.get(j));
					listaPolinomi.add(polinomio);
					listaBox.add(new JCheckBox(""+polinomio,false));
					azzeraPolinomio();
					dispose();
				}
				
			}
			else if( e.getSource()==derivata ) {
				if( boxSelezionate().size()==1 ) {
					int i=boxSelezionate().get(0);
					polinomio=listaPolinomi.get(i).derivata();
					listaPolinomi.add(polinomio);
					listaBox.add(new JCheckBox(""+polinomio,false));
					azzeraPolinomio();
					dispose();
				}
				else JOptionPane.showMessageDialog( null, "Seleziona un solo Polinomio \n",
													"", JOptionPane.PLAIN_MESSAGE );	
			}
			else if( e.getSource()==valore ) {
				if( boxSelezionate().size()==1 ) {
					double x;
					for(;;) {
						String input=JOptionPane.showInputDialog("Fornire la x");
						try {
							x=Double.parseDouble(input);
							break;
							
						}catch( RuntimeException exc ) {
							JOptionPane.showMessageDialog(null, "Valore non valido");
						}
					}
					int i=boxSelezionate().get(0);
					double valore=listaPolinomi.get(i).valore(x);
					JOptionPane.showMessageDialog( null, "Valore: "+valore+"\n",
							"Polinomio: ("+listaPolinomi.get(i)+") data la x = "+x, JOptionPane.PLAIN_MESSAGE );
				}
				else JOptionPane.showMessageDialog( null, "Seleziona un solo Polinomio \n",
						"", JOptionPane.PLAIN_MESSAGE );
			}
		}
	}//FrameVisualizzaPolinomi
	
	
	private class AscoltatoreEventiAzione implements ActionListener {
		public void actionPerformed(ActionEvent e) {
			if ( e.getSource()==scrivi ) {
				fSP=new FrameScriviPolinomio();
				fSP.setVisible(true);		
			}
			else if( e.getSource()==about ){
	  			   JOptionPane.showMessageDialog( null,
	  					   "Programma sui Polinomi\n",
	  					   "About", JOptionPane.PLAIN_MESSAGE );
	  		   }
			else if( e.getSource()==bott ) {
				fVP=new FrameVisualizzaPolinomi();
				fVP.setVisible(true);
			}
			else if( e.getSource()==salva ) {
				JFileChooser c=new JFileChooser();
				try {
					if( fileSalvataggio!=null ) {
						 int ans=JOptionPane.showConfirmDialog(null,"Sovrascrivere "+fileSalvataggio.getAbsolutePath()+" ?");
						 if( ans==0 /*SI*/) salvaPolinomi(fileSalvataggio.getAbsolutePath());
						 else
							   JOptionPane.showMessageDialog(null,"Nessun salvataggio!");
						 return;
					}
					if( c.showSaveDialog(null)==JFileChooser.APPROVE_OPTION ) {
						fileSalvataggio=c.getSelectedFile();
						FrameGUI.this.setTitle(titolo+impl+" - "+fileSalvataggio.getName());
					}
					if( fileSalvataggio!=null ) 
						salvaPolinomi(fileSalvataggio.getAbsolutePath());
					else
						JOptionPane.showMessageDialog(null,"Nessun Salvataggio!");
				}catch( Exception exc ){
	  				   exc.printStackTrace();
				}
			}
			else if( e.getSource()==salvaConNome ){
	  			   JFileChooser chooser=new JFileChooser();
	  			   try{
	  				   if( chooser.showSaveDialog(null)==JFileChooser.APPROVE_OPTION ){
	  						   fileSalvataggio=chooser.getSelectedFile();
	  						   FrameGUI.this.setTitle(titolo+impl+" - "+fileSalvataggio.getName());
	  					   }
	  				   if( fileSalvataggio!=null ){
	  					   salvaPolinomi( fileSalvataggio.getAbsolutePath() );
	  				   }
	  				   else
	  					   JOptionPane.showMessageDialog(null,"Nessun Salvataggio!");
	  			   }catch( Exception exc ){
	  				   exc.printStackTrace();
	  			   }  			   
	  		   }
			else if( e.getSource()==apri ) {
				JFileChooser c=new JFileChooser();
				try {
					if( c.showOpenDialog(null)==JFileChooser.APPROVE_OPTION ) {	
						if( !c.getSelectedFile().exists() ) 
							JOptionPane.showMessageDialog(null,"File inesistente");
						else {
							fileSalvataggio=c.getSelectedFile();
							FrameGUI.this.setTitle(titolo+impl+" - "+fileSalvataggio.getName());
							try {
								ripristinaPolinomi(fileSalvataggio.getAbsolutePath());
							}catch( IOException ioe ) {
								JOptionPane.showMessageDialog(null, "Fallimento apertura. File malformato!");
							}
						}
					}
					else JOptionPane.showMessageDialog(null,"Nessuna apertura!");
				}catch( Exception exc ) {
					exc.printStackTrace();
				}
			}
		}
	}//AscoltatoreEventiAzione
	
	
	private void costruisciPolinomio(String linea) {
		StringTokenizer st=new StringTokenizer(linea,"-+",true);
		boolean segno=true;
		
		while( st.hasMoreTokens() ) {
			String s=st.nextToken();
			int b=0,e=0;
			
			if( s.matches("[1-9]+") ) {
				b=Integer.parseInt(s);
				e=0;
			}else if (s.charAt(0)=='-') segno=false;
			else if ( s.charAt(0)=='+' ) segno=true;
			else {
				StringTokenizer st2=new StringTokenizer(s,"x^",false);
				if( s.charAt(0)=='x' ) {	
					if( segno ) b=1;
					else b=-1;
						
				}
				else {
					String n=st2.nextToken();
					if( segno ) b=Integer.parseInt(n);
					else b=-Integer.parseInt(n);
				}
				if( s.charAt(s.length()-1)=='x' ) e=1;
				else e=Integer.parseInt(st2.nextToken());
			}
			polinomio.add(new Monomio(b,e));
		}
	}//costruisciPolinomio
	
	private LinkedList<Integer> boxSelezionate() {
		LinkedList<Integer> l=new LinkedList<>();
		int i=0;
		for( JCheckBox box : listaBox ) {
			if( box.isSelected() ) l.add(i);
			i++;
		}
		return l;
	}//boxSelezionate
	
	private void azzeraPolinomio() {
		polinomio=polinomio.add(polinomio.mul(new Monomio(-1,0)));
	}//azzeraPolinomio
	
	private void salvaPolinomi( String nomeFile ) throws IOException{
		PrintWriter pw=new PrintWriter( new FileWriter(nomeFile) );
		for( Polinomio p : listaPolinomi ) pw.println(p);
		pw.close();
	}//salvaPolinomi
	
	private void ripristinaPolinomi( String nomeFile ) throws IOException {
		BufferedReader br=new BufferedReader( new FileReader(nomeFile) );
		boolean oklettura=true;
		LinkedList<Polinomio> b=new LinkedList<>();
		for(;;) {
			String linea=br.readLine();
			if( linea==null ) break;
			try {
				costruisciPolinomio(linea);
				b.add(polinomio);
				azzeraPolinomio();
			}catch( Exception e ) {
				oklettura=false; break;
			}
		}
		br.close();
		
		if( oklettura ) {
			listaPolinomi.clear(); listaBox.clear();
			for( Polinomio p : b ) {
				listaPolinomi.add(p);
				listaBox.add(new JCheckBox(""+p,false));
			}
		}
	}//ripristinaPolinomi
	
    private boolean consensoUscita(){
	  int option=JOptionPane.showConfirmDialog(
			  null, "Continuare ?", "Uscendo si perderanno tutti i dati!",
			  JOptionPane.YES_NO_OPTION);
	  return option==JOptionPane.YES_OPTION;
	}//consensoUscita
}//FrameGUI


public class PolinomioGUI {
	
	public static void main( String[] args ) {
		EventQueue.invokeLater( new Runnable(){
			public void run(){
				FrameGUI f=new FrameGUI();	
			}
		});
	}//main
}//PolinomioGUI

