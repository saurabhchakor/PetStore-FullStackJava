
import React, { useEffect, useState } from 'react'
import './AdminDashboard.css'
import axios from 'axios';

const AdminDashboard = () => {
  const [activeTab, setActiveTab] = useState("home");

  const [pets, setPets] = useState([]);
  const [users, setUsers] = useState([]);
  const [carts, setCarts] = useState([]); 

  const [showModal, setShowModal] = useState(false);

  const [showAddModal, setShowAddModal] = useState(false);

  const [selectedPet, setSelectedPet] = useState({
    id: "",
    name: "",
    breed: "",
    age: "",
    gender: "",
    price: "",
    imgurl: ""
  });

  const [newPet, setNewPet] = useState({
    name: "",
    breed: "",
    age: "",
    gender: "",
    price: "",
    imgurl: ""
  });

  const [currentPage, setCurrentPage] = useState(1);
  const petsPerPage = 8;

  const indexOfLastPet = currentPage * petsPerPage;
  const indexOfFirstPet = indexOfLastPet - petsPerPage;
  const currentPets = pets.slice(indexOfFirstPet, indexOfLastPet);

  // FETCH PETS
  const fetchPets = async () => {
    try {
      const res = await axios.get("http://localhost:8080/pets/display");
      setPets(res.data);
    } catch (err) {
      console.error(err);
    }
  };

 
  const fetchCarts = async () => {
    try {
      const res = await axios.get("http://localhost:8080/cart/display");
      setCarts(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    fetchPets();
  }, []);

  useEffect(() => {
    axios.get("http://localhost:8080/user/display")
      .then(res => setUsers(res.data))
      .catch(err => console.error(err));
  }, []);

  const handleEditPet = (pet) => {
    setSelectedPet(pet);
    setShowModal(true);
  };

  const handleUpdatePet = async (e) => {
    e.preventDefault();

    try {
      await axios.put(
        `http://localhost:8080/pets/update/${selectedPet.id}`,
        selectedPet
      );

      alert("✅ Pet updated successfully");
      setShowModal(false);
      fetchPets();

    } catch (error) {
      console.log(error);
      alert("❌ Error while updating pet");
    }
  };

  const handleDeletePet = async (id) => {
    if (!window.confirm("Delete this pet?")) return;

    try {
      await axios.delete(`http://localhost:8080/pets/delete/${id}`);

      alert("🗑️ Pet deleted");
      fetchPets();

    } catch (error) {
      console.log(error);
      alert("❌ Error deleting pet");
    }
  };

  const handleAddPet = async (e) => {
    e.preventDefault();

    try {
      await axios.post("http://localhost:8080/pets/insert", [newPet]);

      alert("🐶 Pet added successfully");
      setShowAddModal(false);
      fetchPets();

      setNewPet({
        name: "",
        breed: "",
        age: "",
        gender: "",
        price: "",
        imgurl: "",
        status: true 
      });

    } catch (error) {
      console.log(error);
      alert("❌ Error adding pet");
    }
  };

  const handleLogout = () => {
    localStorage.removeItem("token");
    localStorage.removeItem("user");

    alert("👋 Logged out successfully");
    window.location.href = "/login";
  };

  const renderContent = () => {
    switch (activeTab) {

      case "add":
        return <h2>➕ Add New Pet Component</h2>;

      case "viewPets":
        return (
          <>
            <div className="petsss">
              {currentPets.map((pet) => (
                <div key={pet.id} className="pet-card">

                  <img src={pet.imgurl} alt={pet.name} className="pet-img" />

                  <h3>🐶 {pet.name}</h3>
                  <p>🐾 Breed: {pet.breed}</p>
                  <p>🎂 Age: {pet.age}</p>
                  <p>💰 Price: ₹{pet.price}</p>

                  <button onClick={() => handleEditPet(pet)}>
                    ✏️ Update
                  </button>

                  <button onClick={() => handleDeletePet(pet.id)}>
                    🗑️ Delete
                  </button>

                </div>
              ))}
            </div>

            <div style={{ textAlign: "center", marginTop: "20px" }}>
              <button
                disabled={currentPage === 1}
                onClick={() => setCurrentPage(currentPage - 1)}
              >
                ⬅ Prev
              </button>

              <span style={{ margin: "0 15px" }}>
                Page {currentPage}
              </span>

              <button
                disabled={indexOfLastPet >= pets.length}
                onClick={() => setCurrentPage(currentPage + 1)}
              >
                Next ➡
              </button>
            </div>
          </>
        );

      case "viewUsers":
        return (
          <div>
            <h2>👥 Users List</h2>

            <table border="1" cellPadding="8">
              <thead>
                <tr>
                  <th>#</th>
                  <th>👤 Name</th>
                  <th>📧 Email</th>
                  <th>🛡️ Role</th>
                </tr>
              </thead>

              <tbody>
                {users.map((user, index) => (
                  <tr key={user.id}>
                    <td>{index + 1}</td>
                    <td>{user.name}</td>
                    <td>{user.email}</td>
                    <td>{user.role}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        );

      
      case "viewCarts":
        return (
          <div>
            <h2>🛒 All Users Cart</h2>

            <table border="1" cellPadding="8">
              <thead>
                <tr>
                  <th>#</th>
                  <th>👤 User ID</th>
                  <th>🐶 Pet ID</th>
                  <th>🔢 Quantity</th>
                  
                </tr>
              </thead>

              <tbody>
                {carts.map((cart, index) => (
                  <tr key={index}>
                    <td>{index + 1}</td>
                    <td>{cart.user?.id}</td>
                    <td>{cart.pet?.id}</td>
                    <td>{cart.quantity}</td>
                  </tr>
                ))}
              </tbody>
            </table>
          </div>
        );

      default:
        return (
          <>
            <h1>🏠 Welcome to Admin Dashboard</h1>
            <p>Manage your pet store from here.</p>
          </>
        );
    }
  };

  return (
    <div className="admin-container">

      <div className="sidebar">
        <h2 className="logo">🐾 Pet Admin</h2>

        <ul>
          <li onClick={() => setShowAddModal(true)}>➕ Add Pet</li>
          <li onClick={() => setActiveTab("viewPets")}>🐶 View Pets</li>
          <li onClick={() => setActiveTab("viewUsers")}>👥 View Users</li>
          <li onClick={() => { setActiveTab("viewCarts"); fetchCarts(); }}>
            🛒 View Carts
          </li>

          <li
            onClick={handleLogout}
            style={{ marginTop: "auto", color: "white", background: "red" }}
          >
            🚪 Logout
          </li>
        </ul>
      </div>

      <div className="content">
        {renderContent()}
      </div>

      {showModal && (
        <div className="modal-overlay">
          <div className="modal-box">
            <h2>✏️ Update Pet</h2>

            <form onSubmit={handleUpdatePet}>
              <input type="text" value={selectedPet.name} onChange={(e) => setSelectedPet({ ...selectedPet, name: e.target.value })} />
              <input type="text" value={selectedPet.breed} onChange={(e) => setSelectedPet({ ...selectedPet, breed: e.target.value })} />
              <input type="number" value={selectedPet.age} onChange={(e) => setSelectedPet({ ...selectedPet, age: e.target.value })} />
              <input type="text" value={selectedPet.gender} onChange={(e) => setSelectedPet({ ...selectedPet, gender: e.target.value })} />
              <input type="number" value={selectedPet.price} onChange={(e) => setSelectedPet({ ...selectedPet, price: e.target.value })} />
              <input type="text" value={selectedPet.imgurl} onChange={(e) => setSelectedPet({ ...selectedPet, imgurl: e.target.value })} />

              <button type="submit">✅ Update</button>
              <button type="button" onClick={() => setShowModal(false)}>❌ Cancel</button>
            </form>
          </div>
        </div>
      )}

      {showAddModal && (
        <div className="modal-overlay">
          <div className="modal-add">
            <h2>➕ Add Pet</h2>

            <form onSubmit={handleAddPet}>
              <input type="text" placeholder="Name" value={newPet.name} onChange={(e) => setNewPet({ ...newPet, name: e.target.value })} />
              <input type="text" placeholder="Breed" value={newPet.breed} onChange={(e) => setNewPet({ ...newPet, breed: e.target.value })} />
              <input type="number" placeholder="Age" value={newPet.age} onChange={(e) => setNewPet({ ...newPet, age: e.target.value })} />
              <input type="text" placeholder="Gender" value={newPet.gender} onChange={(e) => setNewPet({ ...newPet, gender: e.target.value })} />
              <input type="number" placeholder="Price" value={newPet.price} onChange={(e) => setNewPet({ ...newPet, price: e.target.value })} />
              <input type="text" placeholder="Image URL" value={newPet.imgurl} onChange={(e) => setNewPet({ ...newPet, imgurl: e.target.value })} />

              <button type="submit">➕ Add</button>
              <button type="button" onClick={() => setShowAddModal(false)}>❌ Cancel</button>
            </form>
          </div>
        </div>
      )}

    </div>
  );
};

export default AdminDashboard;