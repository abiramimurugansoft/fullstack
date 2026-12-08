// import express from "express";

// import {
//   addStudent,
//   getStudents
// } from "../controllers/StudentController";

// const router = express.Router();

// router.post("/", addStudent);

// router.get("/", getStudents);

// export default router;

// routes/studentRoutes.ts
import express from "express";

import {addStudent,getStudents,updateStudent,deleteStudent} from "../controllers/studentController";



import validateStudent from "../middleware/validateStudent";

const router = express.Router();

router.post("/", validateStudent, addStudent);

router.get("/", getStudents);

router.put("/:id", validateStudent, updateStudent);

router.delete("/:id", deleteStudent);

export default router;