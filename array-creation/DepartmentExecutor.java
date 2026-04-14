class DepartmentExecutor {

    public static void main(String[] arny) {

Department d1 = new Department();
d1.deptId = 1;
d1.deptName = "Computer Science";

Department d2 = new Department();
d2.deptId = 2;
d2.deptName = "Information Science";

Department d3 = new Department();
d3.deptId = 3;
d3.deptName = "Electronics and Communication";

Department d4 = new Department();
d4.deptId = 4;
d4.deptName = "Mechanical Engineering";

Department d5 = new Department();
d5.deptId = 5;
d5.deptName = "Civil Engineering";

Department d6 = new Department();
d6.deptId = 6;
d6.deptName = "Electrical Engineering";

Department d7 = new Department();
d7.deptId = 7;
d7.deptName = "Artificial Intelligence";

Department d8 = new Department();
d8.deptId = 8;
d8.deptName = "Data Science";

Department d9 = new Department();
d9.deptId = 9;
d9.deptName = "Biotechnology";

Department d10 = new Department();
d10.deptId = 10;
d10.deptName = "Chemical Engineering";

Department d11 = new Department();
d11.deptId = 11;
d11.deptName = "MBA";

Department d12 = new Department();
d12.deptId = 12;
d12.deptName = "BBA";

Department d13 = new Department();
d13.deptId = 13;
d13.deptName = "Commerce";

Department d14 = new Department();
d14.deptId = 14;
d14.deptName = "Physics";

Department d15 = new Department();
d15.deptId = 15;
d15.deptName = "Mathematics";

Department departments[] = new Department[15];

departments[0] = d1;
departments[1] = d2;
departments[2] = d3;
departments[3] = d4;
departments[4] = d5;
departments[5] = d6;
departments[6] = d7;
departments[7] = d8;
departments[8] = d9;
departments[9] = d10;
departments[10] = d11;
departments[11] = d12;
departments[12] = d13;
departments[13] = d14;
departments[14] = d15;

        for (Department dept : departments) {
            System.out.println("Department ID: " + dept.deptId);
            System.out.println("Department Name: " + dept.deptName);
        }
    }
}



