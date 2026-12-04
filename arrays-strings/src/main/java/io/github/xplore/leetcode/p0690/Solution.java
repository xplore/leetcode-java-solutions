package io.github.xplore.leetcode.p0690;

import java.util.*;
import java.math.*;

public class Solution {
 public int getImportance(List<Employee> employees,int id) {
  Employee[] byId=new Employee[2001];
  for(Employee employee:employees)byId[employee.id]=employee;
  int[] stack=new int[employees.size()];int size=1,total=0;stack[0]=id;
  while(size>0){
   Employee employee=byId[stack[--size]];
   total+=employee.importance;
   for(int subordinate:employee.subordinates)stack[size++]=subordinate;
  }
  return total;
 }
}
