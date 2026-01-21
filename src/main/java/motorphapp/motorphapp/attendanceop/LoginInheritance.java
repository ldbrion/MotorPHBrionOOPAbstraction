/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package motorphapp.motorphapp.attendanceop;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 *
 * @author DonB
 */
public class LoginInheritance extends LoginOps {

    public LoginInheritance() {
    }
    @Override
    public boolean loginAuth (String username, String password){
    
    try (BufferedReader reader = new BufferedReader(new FileReader(LoginOps.getUserCsv()))){
    reader.readLine();
    String line;
        while ((line = reader.readLine()) != null) {
            String[] data = line.split(",", -1);
            String user = data[0].trim();
            String pass = data[1].trim();
            if (user.equals(username)&& pass.equals(password)){
                return true;
                }
    }
    }catch (IOException e) {
        e.printStackTrace();
    }
    return false;
    }
}