/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.oraclecourse.HumanResources;

import java.util.Map;
import java.util.HashMap;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import java.util.ArrayList;

/**
 *
 * @author ubuntu
 */
public class Department {
    Map<String, Integer> departments = new HashMap<>();
    
    public void fillDepartments(){
        for(Integer i = 0; i <= 5; i++){
            departments.put("A" + i, i);
            departments.put("B" + i, i);
        }
        System.out.println("Departamentos asignados");
    }
   
    public Set getDepartment(Integer roomNumber){
        for(Map.Entry<String, Integer> entrada : departments.entrySet()){
            if(entrada.getValue().equals(roomNumber)){
                String section = entrada.getKey();
                String roomNumberStr = String.valueOf(roomNumber);
                Set<String> department = new HashSet();
                department.add(section + roomNumberStr);
                return department;
            }
        }
        return null;
    }
}
