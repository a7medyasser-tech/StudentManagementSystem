/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

/**
 *
 * @author dell
 */
public class ElectiveCourse extends Course {
    
    public ElectiveCourse(String name , int credits) {
        super(name,credits, "ElectiveCourse");
    }
     @Override
    public String getStatus() {
        return "ElectiveCourse";
    }
}
