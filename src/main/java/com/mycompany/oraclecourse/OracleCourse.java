/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.oraclecourse;

import com.mycompany.oraclecourse.HumanResources.Department;
import com.mycompany.oraclecourse.HumanResources.Employee;
import java.util.Set;
import java.util.HashSet;

/**
 *
 * @author ubuntu
 */
public class OracleCourse {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        Department departments = new Department();
        Employee employee = new Employee();
        
        departments.fillDepartments();
        Set department = departments.getDepartment(4);
        
        employee.setDepartment(department);
        System.out.println("Departamento asignado al empleado: ");
        System.out.println(employee.getDepartment());
    }
}
