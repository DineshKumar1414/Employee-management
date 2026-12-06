package com.example.crud_employee.model;

public class Employee {

        private Long id;
        private String name;
        private String email;
        private String department;
        private Double salary;

        public Employee(Long id, String name, String email,String department,Double salary) {
            this.id = id;
            this.name = name;
            this.email = email;
            this.department = department;
            this.salary = salary;
        }
        public Employee() {
        }

        public Long getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public String getDepartment(){
            return department;
        }
        public Double getSalary(){
        return salary;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}
