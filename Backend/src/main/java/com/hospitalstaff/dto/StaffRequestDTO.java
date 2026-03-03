package com.hospitalstaff.dto;

import jakarta.validation.constraints.*;

public class StaffRequestDTO {

    @NotBlank(message = "Name is required")
    @Size(min = 3, max = 50)
    private String name;

    @Email(message = "Invalid email")
    @NotBlank(message = "Email is required")
    private String email;

    @Pattern(regexp = "^[0-9]{10}$", message = "Phone must be 10 digits")
    private String phone;

    @Positive(message = "Salary must be positive")
    private Double salary;

    @NotNull(message = "Role is required")
    private Long roleId;

    @NotNull(message = "Specialization is required")
    private Long specializationId;

    @NotNull(message = "Department is required")
    private Long departmentId;

    // Constructors
    public StaffRequestDTO() {
    }

    public StaffRequestDTO(String name, String email, String phone, Double salary, Long roleId, Long specializationId, Long departmentId) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.salary = salary;
        this.roleId = roleId;
        this.specializationId = specializationId;
        this.departmentId = departmentId;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }

    public Long getRoleId() {
        return roleId;
    }

    public void setRoleId(Long roleId) {
        this.roleId = roleId;
    }

    public Long getSpecializationId() {
        return specializationId;
    }

    public void setSpecializationId(Long specializationId) {
        this.specializationId = specializationId;
    }

    public Long getDepartmentId() {
        return departmentId;
    }

    public void setDepartmentId(Long departmentId) {
        this.departmentId = departmentId;
    }
}