/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

//import java.io.BufferedReader;
//import java.io.FileReader;
//import java.io.IOException;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DonB
 */
public abstract class LoadEmpCsvTable implements LoadCsvInterface {

    protected String empCsv;
    protected DefaultTableModel model;

    public LoadEmpCsvTable(DefaultTableModel model, String empCsv) {
        this.model = model;
        this.empCsv = empCsv;
    }

    @Override
    public void loadTable (){
/*        
        model.setRowCount(0);
        model.setColumnCount(0);
        
        model.setColumnIdentifiers(new Object[]{
        "Emp ID No.", "Last Name", "First Name",
        "Birthday", "Status","Position", "Basic Salary"
        });
        
        try (BufferedReader empCsvReader = new BufferedReader(new FileReader(empCsv))) {
        //br.readLine(); // skip header
        String line;
        boolean firstLine = true;

        while ((line = empCsvReader.readLine()) != null) {
            String[] values = line.split(",");
            
            // Skip CSV header
            if (firstLine) {
                firstLine = false;
                continue;
            }
            if (values.length >= 14)
            model.addRow(new Object[]{
            values[0],
            values[1],
            values[2],
            values[3],
            values[10],
            values[11],
            values[13]
            });
            }
        } catch (IOException e) {
        e.printStackTrace();
    }
*/
    }
    
}
