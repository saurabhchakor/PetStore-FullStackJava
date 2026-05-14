import React from "react";
import "../App.css";

function Footer() {
  return (
    <footer className="footer">

      <div className="footer-container">

        {/* Left Section */}
        <div className="footer-section">
          <h2>Pet Store 🐾</h2>
          <p>Your one-stop destination for adorable pets and accessories.</p>
        </div>

        {/* Middle Section */}
        <div className="footer-section">
          <h3>Quick Links</h3>
          <a href="/">Home</a>
          <a href="/about">About</a>
          <a href="/contact">Contact</a>
        </div>

        {/* Right Section */}
        <div className="footer-section">
          <h3>Contact Info</h3>
          <p>Email: petstore@gmail.com</p>
          <p>Phone: +91 9876543210</p>
          <p>Location: Mumbai, India</p>
        </div>

      </div>

      {/* Bottom */}
      <div className="footer-bottom">
        <p>© 2026 Pet Store | All Rights Reserved</p>
      </div>

    </footer>
  );
}

export default Footer;