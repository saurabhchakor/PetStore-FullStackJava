
// import React, { useEffect, useState } from "react";
// import "./UserDashboard.css";
// import axios from "axios";
// import CartPage from "./CartPage";

// function UserDashboard() {
//   const user = JSON.parse(localStorage.getItem("user"));

//   const [activePage, setActivePage] = useState("dashboard");
//   const [pets, setPets] = useState([]);
//   const [cartCount, setCartCount] = useState(0);

//   if (!user) {
//     alert("⚠️ Please login first");
//     window.location.href = "/login";
//   }

  
//   const fetchPets = async () => {
//     try {
//       const res = await axios.get("http://localhost:8080/pets/display");
//       setPets(res.data);
//     } catch (err) {
//       console.error(err);
//     }
//   };

  
//   const fetchCartCount = async () => {
//     try {
//       const res = await axios.get(
//         `http://localhost:8080/cart/user/${user.id}`
//       );
//       setCartCount(res.data.length);
//     } catch (err) {
//       console.error(err);
//     }
//   };

 
//   const updateCartCount = () => {
//     fetchCartCount();
//   };

//   useEffect(() => {
//     fetchPets();
//     fetchCartCount();
//   }, []);

//   // ADD TO CART
//   const handleAddToCart = async (petId) => {

//     const user = JSON.parse(localStorage.getItem("user"));
//     console.log("userid", user.id,"petId:", petId);
//     if(!user) {
//       alert("⚠️ Please login first");
//       window.location.href = "/login";
//       return;
//     }else {
//     try {
//       await axios.post(
//         `http://localhost:8080/cart/add/${user.id}/${petId}?quantity=1`
//       );

//       alert("🛒 Added to cart");

//       fetchCartCount(); 
//     } catch (err) {
//       console.error(err);
//     }}
//   };

//   // CONTENT
//   const renderContent = () => {
//     switch (activePage) {
//       case "pets":
//         return (
//           <div className="pet-container">
//             {pets.map((pet) => (
//               <div key={pet.id} className="pet-card">
//                 <img src={pet.imgurl} alt={pet.name} />

//                 <h3>{pet.name}</h3>
//                 <p>🐾 {pet.breed}</p>
//                 <p>🎂 {pet.age} yrs</p>
//                 <p className="price">₹{pet.price}</p>

//                 <button onClick={() => handleAddToCart(pet.id)}>
//                   🛒 Add to Cart
//                 </button>
//               </div>
//             ))}
//           </div>
//         );

//       case "profile":
//         return (
//           <div className="profile-box">
//             <h2>👤 My Profile</h2>
//             <p>
//               <b>Name:</b> {user.name}
//             </p>
//             <p>
//               <b>Email:</b> {user.email}
//             </p>
//           </div>
//         );

//     case "cart":
//   return <CartPage onUpdate={updateCartCount} />;

//       default:
//         return (
//           <div className="home-box">
//             <h1>👋 Welcome {user.name}</h1>
//             <p>Find your perfect pet 🐾</p>

//             <button onClick={() => setActivePage("pets")}>
//               🐶 Explore Pets
//             </button>
//           </div>
//         );
//     }
//   };

//   return (
//     <div className="user-dashboard">
//       <div className="navbar">
//         <div className="nav-left">🐾 PetStore</div>

//         <div className="nav-search">
//           <input type="text" placeholder="Search for pets..." />
//           <button>🔍</button>
//         </div>

//         <div className="nav-right">
//           <span onClick={() => setActivePage("dashboard")}>Home</span>
//           <span onClick={() => setActivePage("pets")}>Pets</span>

//           {/* 🔥 LIVE CART COUNT */}
//           <span className="cart" onClick={() => setActivePage("cart")}>
//             🛒 Cart <b>({cartCount})</b>
//           </span>

//           <span onClick={() => setActivePage("profile")}>
//             👤 {user.name}
//           </span>

//           <span
//             className="logout"
//             onClick={() => {
//               localStorage.removeItem("user");
//               window.location.href = "/login";
//             }}
//           >
//             Logout
//           </span>
//         </div>
//       </div>

//       <div className="main-content">{renderContent()}</div>
//     </div>
//   );
// }

// export default UserDashboard;

import React, { useEffect, useState } from "react";
import "./UserDashboard.css";
import axios from "axios";
import CartPage from "./CartPage";
import MyOrders from "./MyOrders"; // ✅ ADDED

function UserDashboard() {
  const user = JSON.parse(localStorage.getItem("user"));

  const [activePage, setActivePage] = useState("dashboard");
  const [pets, setPets] = useState([]);
  const [cartCount, setCartCount] = useState(0);

  if (!user) {
    alert("⚠️ Please login first");
    window.location.href = "/login";
  }

  const fetchPets = async () => {
    try {
      const res = await axios.get("http://localhost:8080/pets/display");
      setPets(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  const fetchCartCount = async () => {
    try {
      const res = await axios.get(
        `http://localhost:8080/cart/user/${user.id}`
      );
      setCartCount(res.data.length);
    } catch (err) {
      console.error(err);
    }
  };

  const updateCartCount = () => {
    fetchCartCount();
  };

  useEffect(() => {
    fetchPets();
    fetchCartCount();
  }, []);

  // ADD TO CART
  const handleAddToCart = async (petId) => {
    const user = JSON.parse(localStorage.getItem("user"));
    console.log("userid", user.id, "petId:", petId);

    if (!user) {
      alert("⚠️ Please login first");
      window.location.href = "/login";
      return;
    } else {
      try {
        await axios.post(
          `http://localhost:8080/cart/add/${user.id}/${petId}?quantity=1`
        );

        alert("🛒 Added to cart");
        fetchCartCount();
      } catch (err) {
        console.error(err);
      }
    }
  };

  // CONTENT
  const renderContent = () => {
    switch (activePage) {
      case "pets":
        return (
          <div className="pet-container">
            {pets.map((pet) => (
              <div key={pet.id} className="pet-card">
                <img src={pet.imgurl} alt={pet.name} />

                <h3>{pet.name}</h3>
                <p>🐾 {pet.breed}</p>
                <p>🎂 {pet.age} yrs</p>
                <p className="price">₹{pet.price}</p>

                <button onClick={() => handleAddToCart(pet.id)}>
                  🛒 Add to Cart
                </button>
              </div>
            ))}
          </div>
        );

      case "profile":
        return (
          <div className="profile-box">
            <h2>👤 My Profile</h2>
            <p>
              <b>Name:</b> {user.name}
            </p>
            <p>
              <b>Email:</b> {user.email}
            </p>
          </div>
        );

      case "cart":
        return <CartPage onUpdate={updateCartCount} />;

      case "orders": // ✅ ADDED
        return <MyOrders />;

      default:
        return (
          <div className="home-box">
            <h1>👋 Welcome {user.name}</h1>
            <p>Find your perfect pet 🐾</p>

            <button onClick={() => setActivePage("pets")}>
              🐶 Explore Pets
            </button>
          </div>
        );
    }
  };

  return (
    <div className="user-dashboard">
      <div className="navbar">
        <div className="nav-left">🐾 PetStore</div>

        <div className="nav-search">
          <input type="text" placeholder="Search for pets..." />
          <button>🔍</button>
        </div>

        <div className="nav-right">
          <span onClick={() => setActivePage("dashboard")}>Home</span>
          <span onClick={() => setActivePage("pets")}>Pets</span>

          <span className="cart" onClick={() => setActivePage("cart")}>
            🛒 Cart <b>({cartCount})</b>
          </span>

          
          <span onClick={() => setActivePage("orders")}>
            📦 My Orders
          </span>

          <span onClick={() => setActivePage("profile")}>
            👤 {user.name}
          </span>

          <span
            className="logout"
            onClick={() => {
              localStorage.removeItem("user");
              window.location.href = "/login";
            }}
          >
            Logout
          </span>
        </div>
      </div>

      <div className="main-content">{renderContent()}</div>
    </div>
  );
}

export default UserDashboard;