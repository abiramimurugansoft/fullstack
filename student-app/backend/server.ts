// import express from "express";
// import mongoose from "mongoose";
// import cors from "cors";
// import dotenv from "dotenv";

// import connectDB  from "./config/db";
// import studentRoutes from "../routes/studentRouts";

// dotenv.config();

// const app = express();

// app.use(cors());
// app.use(express.json());


// // 1. Student Schema
// const studentSchema = new mongoose.Schema({
//     name: String,
//     email: String,
//     course: String
// });

// // 2. Student Model
// const Student = mongoose.model(
//     "Student",
//     studentSchema
// );

// const PORT = process.env.PORT || 5000;

// // async function connectDB() {
// //   try {
// //     await mongoose.connect(process.env.MONGO_URI!);

// //     console.log("MongoDB Connected Successfully");

// //     app.listen(PORT, () => {
// //       console.log(`Server running on port ${PORT}`);
// //     });

// //   } catch (error) {
// //     console.log("MongoDB Connection Error:", error);
// //   }
// // }

// app.get("/", (req, res) => {
//   res.send("Student API is Working!");
// });

// connectDB();



import express from "express";
import cors from "cors";
import dotenv from "dotenv";

import connectDB from "./config/db";
import studentRoutes from "./routes/studentroutes";

dotenv.config();

const app = express();

app.use(cors({
  origin: "http://localhost:5173"
}));

app.use(express.json());

app.get("/", (req, res) => {
  res.send("Student Management API Running");
});

app.use("/api/students", studentRoutes);

const PORT = process.env.PORT || 5000;

const startServer = async () => {
  await connectDB();

  app.listen(PORT, () => {
    console.log(`Server running on port ${PORT}`);
  });
};

startServer();


