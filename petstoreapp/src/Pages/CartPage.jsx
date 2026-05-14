import React, { useEffect, useState } from "react";
import axios from "axios";

const CartPage = ({ onUpdate }) => {
  const [cart, setCart] = useState([]);
  const [showForm, setShowForm] = useState(false);

  // Form fields
  const [form, setForm] = useState({
    name: "",
    email: "",
    address: "",
    contact: "",
  });

  const user = JSON.parse(localStorage.getItem("user"));
  const userId = user?.id;


  const handlePayment = async () => {
  try {
   
    const res = await axios.get(
      `http://localhost:8080/getTransaction/${total}`
    );

    const data = res.data;

  
    const options = {
      key: data.key,
      amount: data.amount,
      currency: data.currency,
      order_id: data.orderId,

      name: "Pet Store 🐶",
      description: "Purchase Payment",

     handler: async function (response) {
  try {
    alert("Payment Successful ✅");

    const purchasedItems = cart.map((item) => ({
      quantity: item.quantity,
      price: item.pet.price,
      paymentId: response.razorpay_payment_id,
      address: form.address,
      alternativeContact: form.contact,
      user: { id: userId },
      pet: { id: item.pet.id },
    }));

    const res = await axios.post(
      "http://localhost:8080/verify",
      purchasedItems
    );

   
    if (res.status === 200) {
      confirmOrder();
    } else {
      alert("Saving purchase failed ❌");
    }

  } catch (err) {
    console.error("Saving purchase failed", err);
    alert("Purchase not saved ❌ Cart not cleared");
  }
},

      prefill: {
        name: form.name,
        email: form.email,
        contact: form.contact,
      },

      theme: {
        color: "#94cc33",
      },
    };

    
    const rzp = new window.Razorpay(options);
    rzp.open();

  } catch (err) {
    console.error("Payment failed", err);
  }
};


  const fetchCart = async () => {
    try {
      const res = await axios.get(`http://localhost:8080/cart/user/${userId}`);
      setCart(res.data);
    } catch (err) {
      console.error("Error fetching cart", err);
    }
  };

  useEffect(() => {
    if (userId) {
      fetchCart();
    } else {
      console.error("User not logged in");
    }
  }, [userId]);

  const increaseQty = async (item) => {
    await axios.put("http://localhost:8080/cart/update", {
      id: item.id,
      quantity: item.quantity + 1,
    });

    fetchCart();
    onUpdate && onUpdate();
  };

  const decreaseQty = async (item) => {
    if (item.quantity > 1) {
      await axios.put("http://localhost:8080/cart/update", {
        id: item.id,
        quantity: item.quantity - 1,
      });
    } else {
      await axios.delete(
        `http://localhost:8080/cart/delete/${item.user.id}/${item.pet.id}`,
      );
    }

    fetchCart();
    onUpdate && onUpdate();
  };

  const deleteItem = async (item) => {
    await axios.delete(
      `http://localhost:8080/cart/delete/${item.user.id}/${item.pet.id}`,
    );

    fetchCart();
    onUpdate && onUpdate();
  };

  const deleteAll = async () => {
    await axios.delete(`http://localhost:8080/cart/deleteAll/${userId}`);

    fetchCart();
    onUpdate && onUpdate();
  };

  // Total
  const total = cart.reduce(
    (sum, item) => sum + item.pet.price * item.quantity,
    0,
  );

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

 const confirmOrder = async () => {
  try {
    alert("Order Confirmed 🎉");

    setShowForm(false);
    setForm({ name: "", email: "", address: "", contact: "" });

    await deleteAll(); 
  } catch (err) {
    console.error("Order failed", err);
  }
};

  return (
    <div style={{ padding: "20px" }}>
      <h2>🛒 My Cart</h2>

      {cart.length === 0 ? (
        <h3>Cart is Empty 😢</h3>
      ) : (
        <>
          {cart.map((item) => (
            <div
              key={item.id}
              style={{
                border: "1px solid #ccc",
                padding: "15px",
                margin: "10px 0",
                borderRadius: "10px",
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
              }}
            >
              <div
                style={{ display: "flex", alignItems: "center", gap: "15px" }}
              >
                <img
                  src={item.pet.imgurl}
                  alt={item.pet.name}
                  style={{
                    width: "100px",
                    height: "100px",
                    objectFit: "cover",
                    borderRadius: "8px",
                  }}
                />

                <div >
                  <h3>{item.pet.name}</h3>
                  <p
                    style={{
                      fontSize: "20px",
                      color: "#120a26",
                      margin: "4px 0",
                    }}
                  >
                    Price: ₹{item.pet.price}
                  </p>
                  <p
                    style={{
                      fontSize: "17px",
                      fontWeight: "bold",
                      color: "#16a34a", // green
                    }}
                  >
                    Total: ₹{item.pet.price * item.quantity}
                  </p>
                </div>
              </div>

              <div>
                <button onClick={() => decreaseQty(item)}>-</button>
                <span style={{ margin: "0 10px" }}>{item.quantity}</span>
                <button onClick={() => increaseQty(item)}>+</button>
              </div>

              <button
                onClick={() => deleteItem(item)}
                style={{
                  background: "red",
                  color: "white",
                  border: "none",
                  padding: "6px 10px",
                  borderRadius: "5px",
                }}
              >
                ❌ Remove
              </button>

              <button
                onClick={() => setShowForm(true)}
                style={{
                  background: "green",
                  color: "white",
                  padding: "10px",
                  borderRadius: "5px",
                  marginTop: "10px",
                }}
              >
                ✅Buy Now
              </button>
            </div>
          ))}

          <h2>💰 Total Amount: ₹{total}</h2>

          <button
            onClick={deleteAll}
            style={{
              background: "black",
              color: "white",
              padding: "10px",
              borderRadius: "5px",
              marginTop: "10px",
              marginRight:"10px"
            }}
          >
            🧹 Clear Cart
          </button>

          <button
            onClick={() => setShowForm(true)}
            style={{
              background: "green",
              color: "white",
              marginRight:"10px",
              margin: "10px",
              padding: "10px",
              borderRadius: "5px",
            }}
          >
            🧾 Process to Pay
          </button>
        </>
      )}

      {showForm && (
        <div
          style={{
            position: "fixed",
            top: 0,
            left: 0,
            width: "100%",
            height: "100%",
            background: "rgba(0,0,0,0.5)",
            display: "flex",
            justifyContent: "center",
            alignItems: "center",
          }}
        >
          <div
            style={{
              background: "white",
              padding: "20px",
              borderRadius: "10px",
              width: "300px",
              height: "500px",
            }}
          >
            <h3>Confirm Order</h3>

            <input
              type="text"
              name="name"
              placeholder="Name"
              value={form.name}
              onChange={handleChange}
              style={{ width: "100%", height: "25px", margin: "5px 0" }}
            />

            <input
              type="email"
              name="email"
              placeholder="Email"
              value={form.email}
              onChange={handleChange}
              style={{ width: "100%", height: "25px", margin: "5px 0" }}
            />

            <input
              type="text"
              name="address"
              placeholder="Address"
              value={form.address}
              onChange={handleChange}
              style={{ width: "100%", height: "25px", margin: "5px 0" }}
            />

            <input
              type="text"
              name="contact"
              placeholder="Contact"
              value={form.contact}
              onChange={handleChange}
              style={{ width: "100%", height: "25px", margin: "5px 0" }}
            />

            <button
              onClick={handlePayment}
              style={{
                background: "green",
                color: "white",
                padding: "8px",
                marginTop: "10px",
                width: "100%",
              }}
            >
              ✅ Confirm Order
            </button>

            <button
              onClick={() => setShowForm(false)}
              style={{
                marginTop: "10px",
                width: "100%",
                padding: "8px",
              }}
            >
              ❌ Cancel
            </button>
          </div>
        </div>
      )}
    </div>
  );
};

export default CartPage;
