-- 부서 데이터 (Department)
INSERT INTO department (dept_name, location) VALUES ('Engineering', 'Seoul');
INSERT INTO department (dept_name, location) VALUES ('HR', 'Busan');
INSERT INTO department (dept_name, location) VALUES ('Sales', 'Daejeon');
INSERT INTO department (dept_name, location) VALUES ('Marketing', 'Seoul');
INSERT INTO department (dept_name, location) VALUES ('Finance', 'Seoul');
INSERT INTO department (dept_name, location) VALUES ('R&D', 'Daejeon');
INSERT INTO department (dept_name, location) VALUES ('Operations', 'Gwangju');

-- 직원 데이터 (Employee) - 다양한 급여, 역할, 입사일
-- Engineering 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Alice', 1, 'Developer', 75000.00, '2023-01-15');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Charlie', 1, 'Developer', 72000.00, '2023-03-01');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Eve', 1, 'Senior Developer', 95000.00, '2021-06-10');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Frank', 1, 'Tech Lead', 110000.00, '2020-02-14');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Grace', 1, 'Junior Developer', 55000.00, '2024-01-05');

-- HR 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Bob', 2, 'Manager', 85000.00, '2022-05-20');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Helen', 2, 'Recruiter', 62000.00, '2023-02-11');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Ian', 2, 'HR Specialist', 68000.00, '2022-09-15');

-- Sales 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('David', 3, 'Sales Specialist', 65000.00, '2023-07-10');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Jack', 3, 'Account Manager', 78000.00, '2022-11-03');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Kate', 3, 'Sales Director', 105000.00, '2020-04-22');

-- Marketing 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Liam', 4, 'Marketing Manager', 82000.00, '2022-08-17');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Mia', 4, 'Content Creator', 58000.00, '2023-05-09');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Noah', 4, 'Digital Marketer', 64000.00, '2023-10-25');

-- Finance 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Olivia', 5, 'CFO', 150000.00, '2019-01-10');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Paul', 5, 'Accountant', 70000.00, '2022-03-18');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Quinn', 5, 'Financial Analyst', 75000.00, '2023-06-12');

-- R&D 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Rachel', 6, 'Research Lead', 98000.00, '2021-11-08');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Sam', 6, 'Researcher', 80000.00, '2022-07-22');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Tina', 6, 'Data Scientist', 92000.00, '2023-04-14');

-- Operations 부서
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Uma', 7, 'Operations Manager', 88000.00, '2021-12-05');
INSERT INTO employee (name, department_id, role, salary, hire_date) VALUES ('Victor', 7, 'Logistics Coordinator', 60000.00, '2023-08-30');

-- 프로젝트 데이터 (Project) - 다양한 상태와 예산
INSERT INTO project (proj_name, status, budget) VALUES ('AI Platform', 'ACTIVE', 1000000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Legacy Migration', 'PLANNED', 500000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Website Redesign', 'COMPLETED', 200000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Mobile App Development', 'ACTIVE', 750000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('CRM System', 'ACTIVE', 1200000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Data Analytics Platform', 'PLANNED', 900000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Security Audit', 'COMPLETED', 150000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Cloud Migration', 'ACTIVE', 1500000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Marketing Campaign 2024', 'COMPLETED', 300000.00);
INSERT INTO project (proj_name, status, budget) VALUES ('Web Portal Enhancement', 'CANCELLED', 400000.00);

-- 프로젝트 할당 데이터 (Project Assignment)
-- AI Platform 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (1, 1, 'Lead Developer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (2, 1, 'Developer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (3, 1, 'Senior Developer');

-- Legacy Migration 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (4, 2, 'Tech Lead');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (5, 2, 'Developer');

-- Website Redesign 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (9, 3, 'Designer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (12, 3, 'Marketing Lead');

-- Mobile App Development 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (1, 4, 'Developer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (3, 4, 'Lead Developer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (5, 4, 'Junior Developer');

-- CRM System 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (4, 5, 'Tech Lead');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (2, 5, 'Developer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (10, 5, 'Sales Consultant');

-- Data Analytics Platform 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (18, 6, 'Research Lead');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (20, 6, 'Data Scientist');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (19, 6, 'Researcher');

-- Security Audit 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (4, 7, 'Security Lead');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (3, 7, 'Developer');

-- Cloud Migration 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (4, 8, 'Tech Lead');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (21, 8, 'Operations Manager');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (1, 8, 'Developer');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (3, 8, 'Senior Developer');

-- Marketing Campaign 2024 프로젝트
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (12, 9, 'Marketing Manager');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (13, 9, 'Content Creator');
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (14, 9, 'Digital Marketer');

-- Web Portal Enhancement 프로젝트 (취소됨)
INSERT INTO project_assignment (emp_id, proj_id, role) VALUES (2, 10, 'Developer');
