/*
// Definition for Employee.
class Employee {
    public int id;
    public int importance;
    public List<Integer> subordinates;
};
*/

class Solution {

    Map<Integer, Employee> map = new HashMap<>();

    public int getImportance(List<Employee> employees, int id) {

        // ID -> Employee
        for (Employee e : employees) {
            map.put(e.id, e);
        }

        return dfs(id);
    }

    private int dfs(int id) {

        Employee e = map.get(id);

        int total = e.importance;

        // Visit all subordinates
        for (int subId : e.subordinates) {
            total += dfs(subId);
        }

        return total;
    }
}