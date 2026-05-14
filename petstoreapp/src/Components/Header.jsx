import React from "react";
import { Link, useLocation } from "react-router-dom";
import "../App.css";

function Header() {

  const location = useLocation();

  
  let user = null;
  try {
    user = JSON.parse(localStorage.getItem("user"));
  } catch (e) {
    user = null;
  }

  
  const isLoggedIn = user && user.id;


  if (
    location.pathname === "/userDashboard" ||
    location.pathname === "/adminDashboard"
  ) {
    return null;
  }

  const handleLogout = () => {
    localStorage.removeItem("user");
    window.location.href = "/login";
  };

  return (
    <header>

      
      <div className="top-navbar">

        <div className="logo">🐾 Pet Store App</div>

        <div className="search-box">
          <input type="text" placeholder="Search pets..." />
          <button>🔍</button>
        </div>

        <div className="icons">

          {/* CART */}
          <Link to="/cart" className="icon">🛒 0</Link>

          {/* NOT LOGGED IN */}
          {!isLoggedIn && (
            <Link to="/login" className="icon">Login</Link>
          )}

          {/* LOGGED IN */}
          {isLoggedIn && (
            <>
              {/* <span className="icon">👤 {user.name}</span> */}

              <span
                className="icon"
                onClick={handleLogout}
                style={{ cursor: "pointer" }}
              >
                Logout
              </span>
            </>
          )}

        </div>
      </div>

      {/* BOTTOM NAVBAR */}
      <nav className="menu-navbar">
        <Link to="/">Home</Link>
        <Link to="/register">Register</Link>
        <Link to="/about">About</Link>
        <Link to="/contact">Contact</Link>
      </nav>

    </header>
  );
}

export default Header;