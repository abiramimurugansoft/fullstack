// interface Student {
//   name: string;
//   email: string;
//   course: string;
// }

// interface Props {
//   students: Student[];
// }

// function StudentList({ students }: Props) {
//   return (
//     <table className="table table-bordered mt-4">
//       <thead>
//         <tr>
//           <th>Name</th>
//           <th>Email</th>
//           <th>Course</th>
//         </tr>
//       </thead>

//       <tbody>
//         {students.map((student, index) => (
//           <tr key={index}>
//             <td>{student.name}</td>
//             <td>{student.email}</td>
//             <td>{student.course}</td>
//           </tr>
//         ))}
//       </tbody>
//     </table>
//   );
// }

// export default StudentList;


import type { Student } from "../types/Student";

interface Props {
  students: Student[];
  onEdit: (student: Student) => void;
  onDelete: (id: string) => void;
}

function StudentList({
  students,
  onEdit,
  onDelete
}: Props) {
  return (
    <div className="card shadow-sm p-4">
      <h4 className="mb-3">Student List</h4>

      <div className="table-responsive">
        <table className="table table-bordered table-hover">
          <thead className="table-dark">
            <tr>
              <th>S.No</th>
              <th>Name</th>
              <th>Email</th>
              <th>Course</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>
            {students.length === 0 ? (
              <tr>
                <td colSpan={5} className="text-center">
                  No students found
                </td>
              </tr>
            ) : (
              students.map((student, index) => (
                <tr key={student._id}>
                  <td>{index + 1}</td>
                  <td>{student.name}</td>
                  <td>{student.email}</td>
                  <td>{student.course}</td>

                  <td>
                    <button
                      className="btn btn-warning btn-sm me-2"
                      onClick={() => onEdit(student)}
                    >
                      Edit
                    </button>

                    <button
                      className="btn btn-danger btn-sm"
                      onClick={() =>
                        student._id && onDelete(student._id)
                      }
                    >
                      Delete
                    </button>
                  </td>
                </tr>
              ))
            )}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default StudentList;