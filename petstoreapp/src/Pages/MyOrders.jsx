import React, { useEffect, useState } from "react";
import axios from "axios";
import "./MyOrders.css";

const MyOrders = () => {
  const [orders, setOrders] = useState([]);

  const user = JSON.parse(localStorage.getItem("user"));
  const userId = user?.id;

  const fetchOrders = async () => {
    try {
      const res = await axios.get(
        `http://localhost:8080/purchased/user/${userId}`
      );

      
      const sortedOrders = res.data.sort(
        (a, b) => new Date(b.purchaseOn) - new Date(a.purchaseOn)
      );

      setOrders(sortedOrders);
    } catch (err) {
      console.error(err);
    }
  };

  useEffect(() => {
    if (userId) fetchOrders();
  }, [userId]);

  
  const getDeliveryRange = (purchaseOn) => {
    const start = new Date(purchaseOn);
    const end = new Date(purchaseOn);

    start.setDate(start.getDate() + 3);
    end.setDate(end.getDate() + 5);

    return `${start.toLocaleDateString("en-IN", {
      day: "numeric",
      month: "short",
    })} - ${end.toLocaleDateString("en-IN", {
      day: "numeric",
      month: "short",
    })}`;
  };

  return (
    <div className="orders-container">
      <h2 className="orders-title">📦 My Orders</h2>

      {orders.length === 0 ? (
        <h3 className="no-orders">No Orders Yet 😢</h3>
      ) : (
        orders.map((item, index) => (
          <div key={index} className="order-card">
            
        
            <div className="order-left">
              <img
                src={item.pet.imgurl}
                alt={item.pet.name}
                className="order-img"
              />

              <div className="order-details">
                <h3>{item.pet.name}</h3>
                <p>Qty: {item.quantity}</p>
                <p>Price: ₹{item.price}</p>

                <p className="order-total">
                  Total: ₹{item.price * item.quantity}
                </p>

                <p className="order-date">
                  🕒 Ordered On:{" "}
                  {item.purchaseOn
                    ? new Date(item.purchaseOn).toLocaleString("en-IN", {
                        dateStyle: "medium",
                        timeStyle: "short",
                      })
                    : "N/A"}
                </p>

                
                <p className="order-delivery">
                  🚚 Delivery between {getDeliveryRange(item.purchaseOn)}
                </p>
              </div>
            </div>

           
            <div className="order-right">
              <p>📍 {item.address}</p>
              <p>📞 {item.alternativeContact}</p>
              <p>💳 Payment ID: {item.paymentId}</p>
            </div>
          </div>
        ))
      )}
    </div>
  );
};

export default MyOrders;