import Header from "./Components/Header";
import Footer from "./Components/Footer";

import About from "./Pages/About";
import Contact from "./Pages/Contact";
import Home from "./Pages/Home";
import Login from "./Pages/Login";
import Forgot from "./Pages/Forgot";
import MyOrders from "./Pages/MyOrders";
import { Routes, Route } from "react-router-dom";
import Register from "./Pages/Register";
import AdminDashboard from "./Pages/AdminDashboard";
import UserDashboard from "./Pages/userDashboard";

function App() {
  return (
    <>
      <Header />

      <Routes>
        <Route path="/" element={<Home />} />


         <Route path="/about" element={<About />} />
         <Route path="/contact" element={<Contact />} />
        
        <Route path="/login" element={<Login />} />
        <Route path="/register" element={<Register/>}/>
        <Route path="/forgot" element={<Forgot/>} />
        <Route path="/adminDashboard" element={<AdminDashboard />} />
        <Route path="/userDashboard" element={<UserDashboard />} />
        <Route path="/orders" element={<MyOrders />} />
        
        
      </Routes>

      <Footer />
    </>
  );
}

export default App;