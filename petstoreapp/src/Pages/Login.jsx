import React, { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import axios from "axios";
import "../App.css";

function Login() {

  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const navigate = useNavigate();
  const HandleSubmit = async (e) => {
    e.preventDefault();

  const newUser = { email, password };

  try {
    console.log("Attempting Login:", newUser);

    const response = await axios.post(
      `http://localhost:8080/user/login?email=${email}&password=${password}`
    );

    console.log(response.data);

    localStorage.setItem("user",JSON.stringify({
      id:response.data.id,
      name:response.data.name,
      email:response.data.email,
      role:response.data.role
    }))

    alert("Login successful!");

    if (
      response.data.role === "admin" ||
      response.data.role === "Admin" ||
      response.data.role === "ADMIN"
    ) {
      navigate("/AdminDashboard");
    } else {
      navigate("/userDashboard");
    }

  } catch (error) {
    console.error("Login error:", error);

    if (error.response?.status === 404) {
      alert("Invalid email or password.");
    } else {
      alert("Login failed!! Please try again.");
    }
  }
};

  return (
    <div className="form-container">

      <h2>Login</h2>

      <form onSubmit={HandleSubmit}>

        <input
          type="email"
          name="email"
          placeholder="Email"
          onChange={(e) => setEmail(e.target.value)}
          required
        />

        <input
          type="password"
          name="password"
          placeholder="Password"
          onChange={(e) => setPassword(e.target.value)}
          required
        />

        <p style={{ textAlign: "right" }}>
          <Link to="/forgot">Forgot Password?</Link>
        </p>

        <button type="submit">
          Login
        </button>

      </form>

      <p className="switch-text">
        Don't have an account?
        <Link to="/register"> Register here</Link>
      </p>

    </div>
  );
}

export default Login;