/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

//import java.io.BufferedWriter;
//import java.io.FileWriter;
//import java.io.IOException;
//import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DonB
 */
public abstract class SaveAddMethod implements SaveAddInterface {

    protected DefaultTableModel model;
    protected String empCsv;

    public SaveAddMethod(DefaultTableModel model, String empCsv) {
        this.model = model;
        this.empCsv = empCsv;
    }

    @Override
    public boolean saveAdd (
        String empId1,
        String firstName,
        String lastName,
        String birthday,
        String status,
        String position,
        String basicSalary,
        String address,
        String sss,
        String philhealth,
        String pagibig,
        String riceAllo,
        String phoneAllo,
        String clothAllo,
        String tin,
        String contact,
        String supervisor ){
/*  
    // Check empId is numeric
    if (empId1.isEmpty()) {
        JOptionPane.showMessageDialog(null, "Employee ID is required", "Input Error", JOptionPane.ERROR_MESSAGE);
        return false; // stop saving
    }

    int empId;
    try {
        empId = Integer.parseInt(empId1);
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(null, "Employee ID must be numbers only", "Input Error", JOptionPane.ERROR_MESSAGE);
        return false; // stop saving
    }

    if (empId <= 0) {
        JOptionPane.showMessageDialog(null, "Employee ID must be a positive number", "Input Error", JOptionPane.ERROR_MESSAGE);
        return false; // stop saving
    }

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(empCsv, true))){
        writer.newLine();
        writer.write(empId + "," + lastName + "," + firstName + "," + birthday + "," +
                address + "," + contact + "," + sss + "," + philhealth + "," + 
                tin + "," + pagibig + "," + status + "," + position + "," + 
                basicSalary + "," + riceAllo + "," + phoneAllo + "," + 
                clothAllo + "," + supervisor);   
    }catch(IOException e){
    e.printStackTrace();
    return false;
    }
        // Add to JTable
        model.addRow(new Object[]{
        empId1, firstName, lastName, birthday, status, position, basicSalary
    });
*/
    return true;

    }
    
}
