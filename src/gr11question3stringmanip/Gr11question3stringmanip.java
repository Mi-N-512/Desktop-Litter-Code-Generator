/*Contributor 03/03/21 question 3 of string manipulation
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package gr11question3stringmanip;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Gr11question3stringmanip {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        
        String  posstr= ""; 
        int pos = 0;
        char fbit =' ';
        String schoolname = "";
        String  lowstr= "";
        double low = 0.0;
        String highstr = "";
        double high = 0.0;
        double rannum = 0.0;
        double randnumrounded = 0.0;
        String code = "";
        posstr = JOptionPane.showInputDialog("Enter the schools position");
        pos = Integer.parseInt(posstr);
        schoolname = JOptionPane.showInputDialog("Enter the schools name");
        lowstr = JOptionPane.showInputDialog("Enter the lowest mass of litter");
        low = Double.parseDouble(lowstr);
        highstr = JOptionPane.showInputDialog("enter the highest mass of litter");
        high = Double.parseDouble(highstr);
        fbit = schoolname.charAt(pos -1);
        rannum = Math.random()*(high-low) + low;
        randnumrounded = (int)(rannum * 10)/10.0;//rounded to 1 decimal place
        code = fbit +" "+ randnumrounded;
        System.out.println(code);
        
        
        
    }
    
}
