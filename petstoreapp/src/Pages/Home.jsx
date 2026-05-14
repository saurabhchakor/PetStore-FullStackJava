import React, { useEffect, useState } from "react";
import axios from "axios";
import "../App.css";

function Home() {

  

  const [pets,setPets] = useState([]);
  const [selectedImage,setSelectedImage] = useState(null);

  useEffect(()=>{
    axios.get("http://localhost:8080/pets/display")
    .then(res=>{
      setPets(res.data);
    })
    .catch(err=>console.log(err));
  },[]);

  const addToCart=(pet)=>{
    alert(pet.name + " added to cart 🛒");
  }

  return (
    <div className="home">

      {/* <h1 className="title">Welcome to Pet Store</h1> */}

      <div className="pets-list">

        {pets.map((pet,index)=>(
          <div key={index} className="pet-card">

            <div className="img-container">
              <img
                src={pet.imgurl}
                alt={pet.name}
                onClick={()=>setSelectedImage(pet.imgurl)}
              />
            </div>

            <h3>{pet.name}</h3>

            <p>Breed: {pet.breed}</p>

            <p className="price">₹{pet.price}</p>

            <button onClick={()=>addToCart(pet)}>
              Add to Cart
            </button>

          </div>
        ))}

      </div>

      {selectedImage && (
        <div
          className="modal"
          onClick={()=>setSelectedImage(null)}
        >
          <img src={selectedImage} alt="preview"/>
        </div>
      )}

    </div>
  );
}

export default Home;



// import React, { useEffect, useState } from "react";
// import axios from "axios"
// import "../App.css";

// function Home() {

//     const [pets , setPets] = useState([])

//     useEffect(()=>{
//         axios.get("http://localhost:8080/pets/display")
//         .then(res => {
//              setPets(res.data)
//              console.log(res.data)
//             })
//         .catch(error => console.error(error));
        
//     },[]);



//   return (
//     <div className="home">
//       <h1>Welcome to Pet Store</h1>

// <div className="pets-list">
//   {pets.map((pet, index) => (
//     <div key={index} className="pet-card">
//       <h3>{pet.name}</h3>
//       <p><img src={pet.imgurl}  alt={[pet.name]}/></p>
//       <p>Breed: {pet.breed}</p>
//       <p>Price: ₹{pet.price}</p>
//     </div>
//   ))}
// </div>
      
//     </div>
//   );
// }

// export default Home;