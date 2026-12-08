// import { useState } from "react";

// function StudentForm() {
//   const [name, setName] = useState("");
//   const [email, setEmail] = useState("");
//   const [course, setCourse] = useState("");

//   const handleSubmit = (e: React.FormEvent) => {
//     e.preventDefault();

//     console.log({ name, email, course });

//     setName("");
//     setEmail("");
//     setCourse("");
//   };

//   return (
//     <div className="card p-4">
//       <h3>Student Registration</h3>

//       <form onSubmit={handleSubmit}>
//         <input
//           className="form-control mb-3"
//           placeholder="Student Name"
//           value={name}
//           onChange={(e) => setName(e.target.value)}
//           required
//         />

//         <input
//           className="form-control mb-3"
//           type="email"
//           placeholder="Email"
//           value={email}
//           onChange={(e) => setEmail(e.target.value)}
//           required
//         />

//         <input
//           className="form-control mb-3"
//           placeholder="Course"
//           value={course}
//           onChange={(e) => setCourse(e.target.value)}
//           required
//         />

//         <button className="btn btn-primary">
//           Add Student
//         </button>
//       </form>
//     </div>
//   );
// }

// export default StudentForm;


import { useEffect, useState } from "react";
import type { Student } from "../types/Student";

interface Props {
  onAdd: (student: Student) => void;
  editingStudent: Student | null;
  onUpdate: (student: Student) => void;
  onCancel: () => void;
}

function StudentForm({
  onAdd,
  editingStudent,
  onUpdate,
  onCancel
}: Props) {
  const [name, setName] = useState("");
  const [email, setEmail] = useState("");
  const [course, setCourse] = useState("");

  useEffect(() => {
    if (editingStudent) {
      setName(editingStudent.name);
      setEmail(editingStudent.email);
      setCourse(editingStudent.course);
    } else {
      setName("");
      setEmail("");
      setCourse("");
    }
  }, [editingStudent]);

  const handleSubmit = (e: React.FormEvent) => {
    e.preventDefault();

    const student = { name, email, course };

    if (editingStudent) {
      onUpdate({
        ...student,
        _id: editingStudent._id
      });
    } else {
      onAdd(student);
    }

    setName("");
    setEmail("");
    setCourse("");
  };

  return (
    <div className="card shadow-sm p-4 mb-4">
      <h4 className="mb-3">
        {editingStudent ? "Edit Student" : "Student Registration"}
      </h4>

      <form onSubmit={handleSubmit}>
        <div className="mb-3">
          <label className="form-label">Student Name</label>
          <input
            type="text"
            className="form-control"
            placeholder="Enter student name"
            value={name}
            onChange={(e) => setName(e.target.value)}
            required
          />
        </div>

        <div className="mb-3">
          <label className="form-label">Email</label>
          <input
            type="email"
            className="form-control"
            placeholder="Enter email"
            value={email}
            onChange={(e) => setEmail(e.target.value)}
            required
          />
        </div>

        <div className="mb-3">
          <label className="form-label">Course</label>
          <select
            className="form-select"
            value={course}
            onChange={(e) => setCourse(e.target.value)}
            required
          >
            <option value="">Select Course</option>
            <option value="MERN Stack">MERN Stack</option>
            <option value="React JS">React JS</option>
            <option value="Angular">Angular</option>
            <option value="Python">Python</option>
            <option value="UI Development">UI Development</option>
          </select>
        </div>

        <button type="submit" className="btn btn-primary me-2">
          {editingStudent ? "Update Student" : "Add Student"}
        </button>

        {editingStudent && (
          <button
            type="button"
            className="btn btn-secondary"
            onClick={onCancel}
          >
            Cancel
          </button>
        )}
      </form>
    </div>
  );
}

export default StudentForm;