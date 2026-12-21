// Approach: index employees by id and traverse subordinates with an explicit stack, summing importance.
// Time: O(n), Space: O(n).
class Solution {
 public int getImportance(List<Employee> employees,int identifier) {
  Employee[] byId=new Employee[2001];
  for(Employee employee:employees)byId[employee.id]=employee;
  int[] stack=new int[employees.size()];int size=1,total=0;stack[0]=identifier;
  while(size>0){
   Employee employee=byId[stack[--size]];
   total+=employee.importance;
   for(int subordinate:employee.subordinates)stack[size++]=subordinate;
  }
  return total;
 }
}