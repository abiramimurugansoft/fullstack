// Create Student Controller
// Create backend/controllers/studentController.ts.
import { Request, Response } from "express";
import Student from "../models/student";

// Add Student
export const addStudent = async (
  req: Request,
  res: Response
) => {
  try {
    const student = await Student.create(req.body);

    res.status(201).json(student);
  } catch (error) {
    res.status(400).json({
      message: "Unable to add student"
    });
  }
};          

// Get Students
export const getStudents = async (
  req: Request,
  res: Response
) => {
  try {
    const students = await Student.find();

    res.json(students);
  } catch (error) {
    res.status(500).json({
      message: "Unable to fetch students"
    });
  }
};

// update
export const updateStudent = async (
  req: Request,
  res: Response
) => {
  try {
    const student = await Student.findByIdAndUpdate(
      req.params.id,
      req.body,
      { new: true }
    );

    if (!student) {
      res.status(404).json({
        message: "Student not found"
      });
      return;
    }

    res.json(student);

  } catch (error) {
    res.status(400).json({
      message: "Unable to update student"
    });
  }
};


// 4. Delete Student - DELETE
export const deleteStudent = async (
  req: Request,
  res: Response
) => {
  try {
    const student = await Student.findByIdAndDelete(
      req.params.id
    );

    if (!student) {
      res.status(404).json({
        message: "Student not found"
      });
      return;
    }

    res.status(200).json({
      message: "Student deleted successfully"
    });

  } catch (error) {
    res.status(500).json({
      message: "Unable to delete student"
    });
  }
};