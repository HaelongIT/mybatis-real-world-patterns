import { useState, useEffect } from 'react';
import axios from 'axios';

const EmployeeList = () => {
    const [employees, setEmployees] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        fetchEmployees();
    }, []);

    const fetchEmployees = async () => {
        try {
            const response = await axios.get('/api/employees');
            setEmployees(response.data);
            loading && setLoading(false);
        } catch (error) {
            console.error('Error fetching employees:', error);
            setLoading(false);
        }
    };

    if (loading) return <div className="card">Loading employees...</div>;

    return (
        <div className="card">
            <h2>Employee List</h2>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Role</th>
                        <th>Department</th>
                        <th>Salary</th>
                    </tr>
                </thead>
                <tbody>
                    {employees.map((emp) => (
                        <tr key={emp.id}>
                            <td>{emp.id}</td>
                            <td style={{ fontWeight: 'bold' }}>{emp.name}</td>
                            <td>
                                <span className={`badge ${getRoleBadgeClass(emp.role)}`}>
                                    {emp.role}
                                </span>
                            </td>
                            <td>{emp.departmentId}</td>
                            <td>${emp.salary.toLocaleString()}</td>
                        </tr>
                    ))}
                </tbody>
            </table>
        </div>
    );
};

const getRoleBadgeClass = (role) => {
    if (role === 'Developer' || role === 'Dev') return 'badge-dev';
    if (role === 'HR') return 'badge-hr';
    if (role === 'Manager') return 'badge-mgr';
    return '';
};

export default EmployeeList;
