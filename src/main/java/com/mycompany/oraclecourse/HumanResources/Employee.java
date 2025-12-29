/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oraclecourse.HumanResources;

import java.util.Set;

/**
 *
 * @author ubuntu
 */
public class Employee {
    Set<String> department;
    
    public void setDepartment(Set<String> newDepartment){
        department = newDepartment;
    }
    
    public Set<String> getDepartment(){
        return department;
    }
}
