CREATE TABLE employee (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    department_id BIGINT,
    role VARCHAR(255),
    salary DECIMAL(10, 2),
    hire_date DATE
);

CREATE TABLE department (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    dept_name VARCHAR(255) NOT NULL,
    location VARCHAR(255)
);

CREATE TABLE project (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    proj_name VARCHAR(255) NOT NULL,
    status VARCHAR(50), -- 'ACTIVE', 'COMPLETED', 'PLANNED'
    budget DECIMAL(15, 2)
);

CREATE TABLE project_assignment (
    emp_id BIGINT,
    proj_id BIGINT,
    role VARCHAR(100),
    PRIMARY KEY(emp_id, proj_id)
);
