import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class TrafficLight extends JPanel implements MouseListener, MouseMotionListener {
    private int xClick = -9999;
	private int yClick = -9999;
    private int counter = 0;
    public TrafficLight() {
        JFrame myFrame = new JFrame();      
        myFrame.setSize (2000, 2000);
        myFrame.add (this);
        myFrame.setVisible (true); //calls paintcompeontnt
                
        addMouseListener (this);
	
    }
    
	public void mouseDragged(MouseEvent event){
		this.xClick = event.getX();
		this.yClick = event.getY();
		repaint();// call paint compoenent.
	}
	public void mouseMoved(MouseEvent event){
		//this.xClick = event.getX();
		//this.yClick = event.getY();
		//repaint();
	}

	public void paintComponent(Graphics g){
		Graphics2D g2d = (Graphics2D) g;
		g2d.setStroke(new BasicStroke(10.0f));
		g.drawRect( 1600, 350, 200, 100);
        
        g.drawRect( 1600, 600, 200, 100);
        
        g.drawRect( 100, 350, 200, 100);
        
        g.drawRect( 100, 600, 200, 100);
        
            
        g.setColor(Color.red);
                //g.fillRect( 500, 470, 200, 100);
        g.drawRect( 500, 470, 200, 100);
        
        g.drawLine(300,400, 400,400);
        g.drawLine(300,650, 400,650);
        g.drawLine(400,400, 400,650);
        g.drawLine(400,525, 500,525);
        g.setColor(Color.yellow);
        g.drawLine(1600,400, 1500,400);
        g.drawLine(1600,650, 1500,650);
        g.drawLine(1500,400, 1600,650);
        g.drawLine(400,525, 500,525);
                //g.fillRect( 1100, 470, 200, 100);
        g.drawRect( 1100, 470, 200, 100);
        
        g.setColor(Color.green);
                //g.fillRect( 850, 200, 200, 100);
        g.drawRect( 850, 200, 200, 100);
        

        if(counter% 3 == 0){
        g.setColor(Color.red);
        g.fillRect( 500, 470, 200, 100);
        } else if (counter% 3 ==1){
        g.setColor(Color.yellow);
        g.fillRect( 1100, 470, 200, 100);
        } else if(counter% 3 == 2){
        g.setColor(Color.green);
        g.fillRect( 850, 200, 200, 100);
    
        }

        // if(counter == 0){
        // g.setColor(Color.red);
        // g.fillOval( 100, 100, 200, 200);
        // } else if (counter ==1){
        // g.setColor(Color.yellow);
        // g.fillOval( 100, 350, 200, 200);
        // } else if(counter == 2){
        // g.setColor(Color.green);
        // g.fillOval( 100, 600, 200, 200);
        // }

      
	}

    public void mouseClicked (MouseEvent event) {
		
        this.counter = counter+1;
        System.out.println(counter);
		
		repaint();

        // counter++;
        // if(counter > 2){
        //     counter = 0;
        // }
        // repaint();
	}
	
	public void mouseReleased (MouseEvent event) {
	}
	
	public void mousePressed (MouseEvent event) {
	}
	
	public void mouseEntered (MouseEvent event) {
	}
	
	public void mouseExited (MouseEvent event) {
	}
}
