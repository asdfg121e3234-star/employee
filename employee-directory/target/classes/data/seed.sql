-- Seed roles
INSERT INTO roles (name) VALUES ('ROLE_ADMIN'), ('ROLE_MANAGER'), ('ROLE_EMPLOYEE');

-- Seed users
INSERT INTO users (username, password_hash, email, role_id, enabled) VALUES
('admin', '$2a$10$QWERTYUIOPLKJHGFDSAZXCVBNM1234567890abcd', 'admin@company', 1, true),
('manager', '$2a$10$QWERTYUIOPLKJHGFDSAZXCVBNM0987654321abcd', 'manager@company', 2, true),
('employee1', '$2a$10$QWERTYUIOPLKJHGFDSAZXCVBNM1122334455abcd', 'employee1@company', 3, true),
('employee2', '$2a$10$QWERTYUIOPLKJHGFDSAZXCVBNM5566778899abcd', 'employee2@company', 3, true);

-- Seed departments
INSERT INTO departments (name, head_id) VALUES ('Engineering', 2), ('HR', 1);

-- Seed employees
INSERT INTO employees (user_id, employee_code, first_name, last_name, email, phone, designation, joining_date, salary, department_id, manager_id, photo_path, skills) VALUES
(1, 'EMP-001', 'Alice', 'Admin', 'admin@company', '1234567890', 'Administrator', '2022-01-01', 120000, 2, NULL, NULL, 'Leadership,Management'),
(2, 'EMP-002', 'Bob', 'Manager', 'manager@company', '2345678901', 'Manager', '2022-02-01', 90000, 1, 1, NULL, 'Java,Spring'),
(3, 'EMP-003', 'Charlie', 'Employee', 'employee1@company', '3456789012', 'Developer', '2022-03-01', 70000, 1, 2, NULL, 'JavaScript,React'),
(4, 'EMP-004', 'Dana', 'Employee', 'employee2@company', '4567890123', 'QA Engineer', '2022-04-01', 65000, 1, 2, NULL, 'Testing,Automation');

-- Seed projects
INSERT INTO projects (title, description, start_date, end_date, status, created_by) VALUES
('Website Revamp', 'Revamp company website', '2023-01-01', '2023-06-01', 'IN_PROGRESS', 2),
('HR Onboarding', 'Automate onboarding', '2023-02-01', '2023-05-01', 'TODO', 1);

-- Seed project_members
INSERT INTO project_members (project_id, employee_id) VALUES (1, 3), (1, 4), (2, 1);

-- Seed tasks
INSERT INTO tasks (title, description, project_id, assigned_to, created_by, status, priority, due_date, progress_percent) VALUES
('Frontend Design', 'Design new UI', 1, 3, 2, 'IN_PROGRESS', 'HIGH', '2023-05-01', 50),
('Testing', 'QA for new site', 1, 4, 2, 'TODO', 'MEDIUM', '2023-05-15', 0),
('Onboarding Docs', 'Prepare docs', 2, 1, 1, 'TODO', 'LOW', '2023-04-01', 0);
