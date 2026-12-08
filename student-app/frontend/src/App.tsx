// import { useState } from 'react'
// import heroImg from './assets/hero.png'
// import reactLogo from './assets/react.svg'
// import viteLogo from './assets/vite.svg'
// import './App.css'

// function App() {
//   const [count, setCount] = useState(0)

//   return (
//     <>
    
//     </>
//   )
// }

// export default App

import { useEffect, useState } from "react";

import StudentForm from "./components/StudentForm";
import StudentList from "./components/StudentList";

import type { Student } from "./types/Student";

import 'bootstrap/dist/css/bootstrap.min.css';
import 'bootstrap/dist/js/bootstrap.bundle.min.js';

import {
  getStudents,
  addStudent,
  updateStudent,
  deleteStudent
} from "./services/studentService";

function App() {

  const [students, setStudents] = useState<Student[]>([]);

  const [editingStudent, setEditingStudent] =
    useState<Student | null>(null);

  const [loading, setLoading] = useState(true);

  const [error, setError] = useState("");

  // GET - Fetch Students
  const fetchStudents = async () => {
    try {
      setError("");

      const data = await getStudents();

      setStudents(data);

    } catch (error) {

      setError("Unable to fetch students");

    } finally {

      setLoading(false);

    }
  };

  useEffect(() => {
    fetchStudents();
  }, []);

  // POST - Add Student
  const handleAdd = async (student: Student) => {
    try {

      setError("");

      await addStudent(student);

      await fetchStudents();

    } catch (error: any) {

      setError(
        error.response?.data?.message ||
        "Unable to add student"
      );

    }
  };

  // PUT - Update Student
  const handleUpdate = async (student: Student) => {

    if (!student._id) return;

    try {

      setError("");

      await updateStudent(student._id, student);

      setEditingStudent(null);

      await fetchStudents();

    } catch (error: any) {

      setError(
        error.response?.data?.message ||
        "Unable to update student"
      );

    }
  };

  // DELETE - Delete Student
  const handleDelete = async (id: string) => {

    const confirmDelete = window.confirm(
      "Are you sure you want to delete this student?"
    );

    if (!confirmDelete) return;

    try {

      setError("");

      await deleteStudent(id);

      await fetchStudents();

    } catch (error) {

      setError("Unable to delete student");

    }
  };

  return (

    <div className="container py-5">

      <h2 className="text-center mb-4">
        Student Management System
      </h2>

      {error && (
        <div className="alert alert-danger">
          {error}
        </div>
      )}

      {/* Student Registration Form */}
      <StudentForm
        onAdd={handleAdd}
        editingStudent={editingStudent}
        onUpdate={handleUpdate}
        onCancel={() => setEditingStudent(null)}
      />

      {/* Student List */}
      {loading ? (

        <p className="text-center">
          Loading students...
        </p>

      ) : (

        <StudentList
          students={students}
          onEdit={setEditingStudent}
          onDelete={handleDelete}
        />

      )}

    </div>

  );
}

export default App;
