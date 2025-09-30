import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;

public class MyWindow {
	public static void main(String[] args) {
		
		
		JFrame jFrame = new JFrame("Demo ");
		//set size of windows
	jFrame.setSize(400,400);
	//set size of layout
	jFrame.setLayout(new FlowLayout());
	
		
		//create button and add jframe
		JButton jButton = new JButton("Hit Me!!"); 
		/*
		 * 
		 * //by anonymous classes used
		 * 
		 *  jButton.addActionListener(new ActionListener() {
		 * 
		 * @Override 
		 * public void actionPerformed(ActionEvent e) 
		 * { // TODO Auto-generated
		 * 
		 *  System.out.println("Hit Me!!");
		 * JOptionPane.showMessageDialog(null , "HEY"); } });
		 * 
		 */
		
		
		//Implementation by lambda function
		jButton.addActionListener((e) -> {
			
			System.out.println("Hit Me");
			JOptionPane.showMessageDialog(null , "HEYyyyyyyy"); 
			
		});
	
		
	//use mouse Listener it has two method so we can't use lamda, need to use anonymous or impl 
		
		jButton.addMouseMotionListener( new MouseMotionListener() {

			@Override
			public void mouseDragged(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}

			@Override
			public void mouseMoved(MouseEvent e) {
				// TODO Auto-generated method stub
				
			}
			
		});
		jFrame.add(jButton);
		/*
		 * JButton jButton1 = new JButton("Click ME!!"); jFrame.add(jButton1);
		 */
		
		jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		jFrame.setVisible(true);
	}

}
