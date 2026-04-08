package Lessons.JOptionPaneMethod;

import javax.swing.JOptionPane;

public class JOptionPane2 {
    public static void main(String[]args){
        //JOptionPane.showMessageDialog(null,"HelloWorld");
        //JOptionPane.showMessageDialog(null,"Hello students\nHow are you doing this morning");
        //JOptionPane.showMessageDialog(null,"Message","Title",JOptionPane.INFORMATION_MESSAGE);
        //JOptionPane.showMessageDialog(null,"Message","Testing MessageBox",JOptionPane.INFORMATION_MESSAGE);
        //JOptionPane.showMessageDialog(null,"Message","Title",JOptionPane.WARNING_MESSAGE);
        //JOptionPane.showMessageDialog(null,"Message","Title",JOptionPane.ERROR_MESSAGE);
        //JOptionPane.showMessageDialog(null,"Message","Title",JOptionPane.PLAIN_MESSAGE);
        //JOptionPane.showMessageDialog(null,"Message","Title",JOptionPane.QUESTION_MESSAGE);

        String first_name;
        first_name=JOptionPane.showInputDialog("First Lessons.Constructor.Person.Name");

        String family_name;
        family_name=JOptionPane.showInputDialog("Family Lessons.Constructor.Person.Name");

        String full_name;
        full_name="You are "+family_name+" "+first_name;

        JOptionPane.showMessageDialog(null, full_name);
        System.exit(0);
    }
}
