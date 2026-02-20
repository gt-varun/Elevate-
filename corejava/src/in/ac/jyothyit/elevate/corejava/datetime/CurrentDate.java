/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package in.ac.jyothyit.elevate.corejava.datetime;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 *
 * @author Admin
 */
public class CurrentDate {
    public static String getCurrentDate( String pattern){
        Date date = new Date();
        SimpleDateFormat sdf= new SimpleDateFormat(pattern);
        return sdf.format(date);       
    }
}
