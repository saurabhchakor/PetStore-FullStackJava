import { useNavigate } from "react-router-dom";

import axios from "axios";
import { useState } from "react";

const Register = ()   => {

    const [name, setUsername] = useState("");
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [confirmPassword, setConfirmPassword] = useState("");

       
    const navigate = useNavigate();

    const handleSubmit = async(e) => {
        e.preventDefault();

        if(password !== confirmPassword)
        {
            alert("Passwords do not match. Please try again.");
            return;
        }

        var newUser = {
             name,
             email,
             password
        }
        try{
            console.log(newUser);

            const response = await axios.post("http://localhost:8080/user/adduser", newUser);

            console.log(response.data);

            alert("Registration successful! Please login to continue.");
            navigate("/login");

        }
        // catch(error)
        // {
        
        //     console.error("Error creating user");
        //     alert("Registration failed. Please try again.");

        // }

        catch(error)
         {
           console.error(error);   // 👈 IMPORTANT
           alert("Registration failed");
          }
    }

    return (
        <>

        
        
         <form className="login-form" onSubmit={handleSubmit}>

        <label>Name</label>
        <input value={name} onChange={(e) => setUsername(e.target.value)} type="text" placeholder="Enter your name" />

          <label>Email</label>
        <input value={email} onChange={(e) => setEmail(e.target.value)}  type="email" placeholder="Enter your email" />

        <label>Password</label>
        <input value={password} onChange={(e) => setPassword(e.target.value)} type="password" placeholder="Enter your password" />

        <label>Confirm Password</label>
        <input value={confirmPassword} onChange={(e) => setConfirmPassword(e.target.value)} type="password" placeholder="Confirm your password" />

        <button type="submit" >Sign up</button>

        <label>Already have an account? <a href="/login">Login here</a></label>
      </form>
        
        
      
        
        
        
        </>

    );
}



export default Register;