/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package studentmanagementsystem;

/**
 *
 * @author dell
 */
public class LabCourse extends Course {
    
    public LabCourse(String name , int credits) {
        super(name,credits, "LabCourse");
    }
     @Override
    public String getStatus() {
        return "LabCourse";
    }
    
}
