// middleware/validateStudent.ts
import { Request, Response, NextFunction } from "express";

const validateStudent = (
  req: Request,
  res: Response,
  next: NextFunction
) => {
  const { name, email, course } = req.body;

  if (
    typeof name !== "string" ||
    typeof email !== "string" ||
    typeof course !== "string" ||
    !name.trim() ||
    !email.trim() ||
    !course.trim()
  ) {
    res.status(400).json({
      message: "Valid name, email and course are required"
    });
    return;
  }

  const emailPattern = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

  if (!emailPattern.test(email.trim())) {
    res.status(400).json({
      message: "Please enter a valid email"
    });
    return;
  }

  next();
};

export default validateStudent;