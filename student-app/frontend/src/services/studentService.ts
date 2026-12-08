// import axios from "axios";
// import type { Student } from "../types/Student";

// const API = "http://localhost:5000/api/students";

// export const getStudents = async () => {
//   const response = await axios.get<Student[]>(API);
//   return response.data;
// };

// export const addStudent = async (student: Student) => {
//   const response = await axios.post(API, student);
//   return response.data;
// };


import axios from "axios";
import type { Student } from "../types/Student";

const API = "http://localhost:5000/api/students";

// GET - Fetch Students
export const getStudents = async () => {
  const response = await axios.get<Student[]>(API);
  return response.data;
};

// POST - Add Student
export const addStudent = async (student: Student) => {
  const response = await axios.post(API, student);
  return response.data;
};

// PUT - Update Student
export const updateStudent = async (
  id: string,
  student: Student
) => {
  const response = await axios.put(`${API}/${id}`, student);
  return response.data;
};

// DELETE - Delete Student
export const deleteStudent = async (id: string) => {
  const response = await axios.delete(`${API}/${id}`);
  return response.data;
};