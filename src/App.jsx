import './App.css'
import EmployeeList from './components/EmployeeList'
import EmployeeSearch from './components/EmployeeSearch'

function App() {
  return (
    <>
      <h1>MyBatis Practice ERP</h1>
      <p style={{ marginBottom: '2rem', color: '#888' }}>
        Spring Boot + MyBatis Backend | React + Vite Frontend
      </p>

      <EmployeeSearch />
      <EmployeeList />
    </>
  )
}

export default App
