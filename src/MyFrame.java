import java.awt.BorderLayout;
import java.awt.Button;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

public class MyFrame extends JFrame implements ActionListener{
    JLabel displayLabel;
    Border border =  BorderFactory.createLineBorder(Color.green,3);
    JButton btn1,btn2,btn3,btn4,btn5,btn6,btn7,btn8,btn9,btn0,btnSub,btnPlus,btnClear,btnEqual;
    String sign;
    String val1 = "";
    String val2 = "";
    int result = 0;
    MyFrame(){

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);//exit out of the application because the x does close the program it hides it resizing is still possible
        this.setResizable(false);// set it from being resizable 
        this.setTitle("Calculator");// this sets the title of the this 
        this.setSize(338,540);//set the x and y dimensions of our this
        this.setLayout(new BorderLayout(10,10));
       
        JPanel resultPanel =  new JPanel();
        JPanel buttonPanel =  new JPanel();
    
        displayLabel = new JLabel();
        displayLabel.setBackground(Color.yellow);


        displayLabel.setText("Results: ");// sets text to a label 
       
        
        displayLabel.setHorizontalTextPosition(JLabel.RIGHT);//sets left ,centre of right of image icon 
        displayLabel.setVerticalTextPosition(JLabel.BOTTOM); // sets text top, centre or bottom of image icon 
        displayLabel.setForeground(new Color(123, 50, 250));// sets font color of font 
        displayLabel.setFont(new Font("MV Boli", Font.PLAIN, 20));// font , apperance and the size of the text 
        //displayLabel.setIconTextGap(15);// sets gap think of it as a padding 
        //displayLabel.setBackground(Color.black);//set background color 
        displayLabel.setOpaque(true);// display the background color
        displayLabel.setVerticalAlignment(JLabel.BOTTOM);//sets vertical position of the icon+text within label 
        displayLabel.setHorizontalAlignment((JLabel.RIGHT));//sets horizontal position of the icon+text within label 
        displayLabel.setBorder(border);
        displayLabel.setPreferredSize(new Dimension( 325,100));
        

        resultPanel.setBackground(Color.red);
        buttonPanel.setBackground(Color.blue);

        resultPanel.setPreferredSize(new Dimension(100, 100));
        buttonPanel.setPreferredSize(new Dimension(100, 100));


        btn1 = new JButton("1");
        btn2 = new JButton("2");
        btn3 = new JButton("3");
        btn4 = new JButton("4");
        btn5 = new JButton("5");
        btn6 = new JButton("6");
        btn7 = new JButton("7");
        btn8 = new JButton("8");
        btn9 = new JButton("9");
        btnSub = new JButton("-");
        btn0 = new JButton("0");
        btnPlus = new JButton("+");
        btnClear = new JButton("Clear");
        btnEqual = new JButton("=");

        btn1.setPreferredSize(new Dimension(100, 70));
        btn1.addActionListener(this);
        btn2.setPreferredSize(new Dimension(100, 70));
        btn2.addActionListener(this);
        btn3.setPreferredSize(new Dimension(100, 70));
        btn3.addActionListener(this);
        btn4.setPreferredSize(new Dimension(100, 70));
        btn4.addActionListener(this);
        btn5.setPreferredSize(new Dimension(100, 70));
        btn5.addActionListener(this);
        btn6.setPreferredSize(new Dimension(100, 70));
        btn6.addActionListener(this);
        btn7.setPreferredSize(new Dimension(100, 70));
        btn7.addActionListener(this);
        btn8.setPreferredSize(new Dimension(100, 70));
        btn8.addActionListener(this);
        btn9.setPreferredSize(new Dimension(100, 70));
        btn9.addActionListener(this);
        btn0.setPreferredSize(new Dimension(100, 70));
        btn0.addActionListener(this);
        
        
        
        //All about the signs 
        btnSub.setPreferredSize(new Dimension(100, 70));
        btnSub.addActionListener(this);

        btnPlus.setPreferredSize(new Dimension(100, 70));
        btnPlus.addActionListener(this);

        btnEqual.setPreferredSize(new Dimension(156, 70));
        btnEqual.addActionListener(this);


        //btnPlus.addActionListener(e ->  getBtnValue(e));
        btnClear.setPreferredSize(new Dimension(156, 70));
        btnClear.addActionListener(this);


        
        resultPanel.add(displayLabel);
        buttonPanel.add(btn1);
        buttonPanel.add(btn2);
        buttonPanel.add(btn3);
        buttonPanel.add(btn4);
        buttonPanel.add(btn5);
        buttonPanel.add(btn6);
        buttonPanel.add(btn7);
        buttonPanel.add(btn8);
        buttonPanel.add(btn9);
        buttonPanel.add(btnSub);
        buttonPanel.add(btn0);
        buttonPanel.add(btnPlus);
        buttonPanel.add(btnClear);
        buttonPanel.add(btnEqual);

        
    
      
       
        
        this.add(resultPanel,BorderLayout.NORTH);//add takes two arguement one for the object and the other one for the border placment
        this.add(buttonPanel,BorderLayout.CENTER);

        this.setVisible(true);


   
    }

    //result button 
    public int resultButton(){
        int x = Integer.valueOf(val1);
        int y = Integer.valueOf(val2);
        
        if (sign == "+"){
            result = addition(x, y);
            val1 = String.valueOf(result);
            val2 = "";
        }
        else if (sign == "-"){
            result = subtraction(x, y);
            val1 = String.valueOf(result);
            val2 = "";
        }
        else{
            System.out.println("helo there is an error");
        }
        displayLabel.setText(String.valueOf(result+ " "));
       
        
        System.out.println(result);
        return result;



    }
    public void clear(){
        //resets all values to null
        sign = null;
        val1 = "";
        val2 = "";
         
    }

    public int addition(int x, int y){
        x = x + y;
        return x;
    
    
    }
    
    public int subtraction(int x, int y){
        x = x - y;
        return x;
    
    
    }
    @Override
    public void actionPerformed(ActionEvent e) {
        //Listen for when a button is clicked and get the title of that button 
        Object source = e.getSource();
        if (source instanceof JButton) {
            JButton btn = (JButton)source;
            String btnValue = btn.getText();
            //System.out.println(btnValue);


            if (btnValue == "+"){
                sign = "+";
                displayLabel.setText(val1 + sign +" ");
                resultButton();
                //System.out.println(sign);
            }
            else if (btnValue == "-"){
                sign = "-";
                displayLabel.setText(val1 + sign+" ");
                resultButton();
                //System.out.println(sign);
            }


            else if (btnValue ==  "="){

                resultButton();
               
            }


            
            else if (btnValue != "+" && btnValue != "-" && btnValue != "Clear" && btnValue != "="){

                if ( sign ==  null || val1 == null){
                
                    val1 = val1 + btnValue;
                    displayLabel.setText(val1+ " ");
                    System.out.println(val1);
                
                }

                else {
                    val2 = val2 + btnValue;
                    displayLabel.setText(val1 + sign + val2+ " ");

                    System.out.println(val2);
                }

            }

            else {
                clear();
                displayLabel.setText("");

            }
            
            
            
            
        }
    }
        



}



 /**JPanel resultPanel = new JPanel();
        

        resultPanel.setBackground(Color.red);
        resultPanel.setBounds(0,0,338,100);
        resultPanel.setLayout(new BorderLayout(10,13));

       


        


        

        JPanel buttonPanel = new JPanel();
        //JButton button = new JButton("1");
        JLabel label = new JLabel();
        label.setBounds(0, 0, 200, 200 );
        label.setBackground(Color.BLACK);
        
        buttonPanel.setBackground(Color.green);
        buttonPanel.setBounds(0, 100, 338, 540 );
        //buttonPanel.setLayout(new FlowLayout());
        //buttonPanel.setLayout(new GridLayout(3,3, 2, 1));
       
        

        
      
        
        
        
        **/
    
    /**frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setSize(500,500);
    frame.setVisible(true);
    frame.setLayout(new BorderLayout(10,10));// This is for using with containers The new Border layout takes two arguement one for width one for height 
    **/