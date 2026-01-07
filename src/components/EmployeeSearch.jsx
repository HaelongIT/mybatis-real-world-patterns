import { useState } from 'react';
import axios from 'axios';

const EmployeeSearch = () => {
    const [department, setDepartment] = useState('');
    const [role, setRole] = useState('');
    const [results, setResults] = useState([]);
    const [searched, setSearched] = useState(false);

    const handleSearch = async () => {
        try {
            // Dynamic SQL Test: Pass only what's entered
            const params = {};
            if (department) params.department = department;
            if (role) params.role = role;

            const response = await axios.get('/api/employees/search', { params });
            setResults(response.data);
            setSearched(true);
        } catch (error) {
            console.error('Error searching employees:', error);
        }
    };

    return (
        <div className="card">
            <h2>Dynamic SQL Search</h2>
            <div className="flex-row">
                <input
                    type="text"
                    placeholder="Department (e.g. Engineering)"
                    value={department}
                    onChange={(e) => setDepartment(e.target.value)}
                />
                <input
                    type="text"
                    placeholder="Role (e.g. Manager)"
                    value={role}
                    onChange={(e) => setRole(e.target.value)}
                />
                <button onClick={handleSearch}>Search</button>
            </div>

            {searched && (
                <div style={{ marginTop: '1rem' }}>
                    {results.length > 0 ? (
                        <table>
                            <thead>
                                <tr>
                                    <th>ID</th>
                                    <th>Name</th>
                                    <th>Department</th>
                                    <th>Role</th>
                                </tr>
                            </thead>
                            <tbody>
                                {results.map((emp) => (
                                    <tr key={emp.id}>
                                        <td>{emp.id}</td>
                                        <td>{emp.name}</td>
                                        <td>{emp.departmentId}</td>
                                        <td>{emp.role}</td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    ) : (
                        <p>No results found for these conditions.</p>
                    )}
                </div>
            )}
        </div>
    );
};

export default EmployeeSearch;
