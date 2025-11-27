import React, { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [students, setStudents] = useState([]);
  const [courses, setCourses] = useState([]);
  const [selectedStudent, setSelectedStudent] = useState('');
  const [selectedCourse, setSelectedCourse] = useState('');

  useEffect(() => {
    // Fetch students
    fetch('/api/students')
      .then(response => response.json())
      .then(data => setStudents(data))
      .catch(error => console.error('Error fetching students:', error));

    // Fetch courses
    fetch('/api/courses')
      .then(response => response.json())
      .then(data => setCourses(data))
      .catch(error => console.error('Error fetching courses:', error));
  }, []);

  const handleEnrollment = () => {
    if (!selectedStudent || !selectedCourse) {
      alert('Please select a student and a course.');
      return;
    }

    fetch(`/api/students/${selectedStudent}/enroll/${selectedCourse}`, {
      method: 'POST',
    })
      .then(response => {
        if (response.ok) {
          alert('Enrollment successful!');
        } else {
          alert('Enrollment failed.');
        }
      })
      .catch(error => console.error('Error enrolling student:', error));
  };

  return (
    <div className="App">
      <h1>Student Enrollment</h1>

      <div>
        <label>Select a Student:</label>
        <select value={selectedStudent} onChange={e => setSelectedStudent(e.target.value)}>
          <option value="">Select a student</option>
          {students.map(student => (
            <option key={student.id} value={student.id}>{student.name}</option>
          ))}
        </select>
      </div>

      <div>
        <label>Select a Course:</label>
        <select value={selectedCourse} onChange={e => setSelectedCourse(e.target.value)}>
          <option value="">Select a course</option>
          {courses.map(course => (
            <option key={course.id} value={course.id}>{course.name}</option>
          ))}
        </select>
      </div>

      <button onClick={handleEnrollment}>Enroll</button>
    </div>
  );
}

export default App;
