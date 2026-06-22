import { useEffect, useState } from "react";
import API from "../services/api";

function MenuPage() {

  const [menuItems, setMenuItems] = useState([]);

  useEffect(() => {
    fetchMenu();
  }, []);

  const fetchMenu = async () => {
    try {
      const response = await API.get("/menu");
      setMenuItems(response.data);
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <div>

      <h2 className="section-title">
        Menu
      </h2>

      <div className="menu-grid">

        {menuItems.map((item) => (

          <div className="card" key={item.id}>

            <h3>{item.itemName}</h3>

            <p>Price: ₹{item.price}</p>

            <p>Preparation Time: {item.prepTime} mins</p>

            <p>
              Status:
              {" "}
              {item.available ? "Available" : "Unavailable"}
            </p>

          </div>
        ))}

      </div>

    </div>
  );
}

export default MenuPage;