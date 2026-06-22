import { useEffect, useState } from "react";
import API from "../services/api";

function OrderPage() {

  const [menuItems, setMenuItems] = useState([]);

  const [selectedItem, setSelectedItem] = useState("");

  const [quantity, setQuantity] = useState(1);

  const [message, setMessage] = useState("");

  const [orderDetails, setOrderDetails] = useState(null);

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

  const placeOrder = async () => {

    try {

      const selectedMenuItem = menuItems.find(
        item => item.id === parseInt(selectedItem)
      );

      const orderData = {
        quantity: quantity,
        user: {
          id: 1
        },
        menuItem: {
          id: selectedMenuItem.id,
          prepTime: selectedMenuItem.prepTime
        }
      };

      const response = await API.post("/orders", orderData);

      setOrderDetails(response.data);

      setMessage("Order placed successfully!");

    } catch (error) {

      console.error(error);

      setMessage("Failed to place order");
    }
  };

  return (

    <div style={{ marginTop: "40px" }}>

      <h2 className="section-title">
        Place Order
      </h2>

      <select
        value={selectedItem}
        onChange={(e) => setSelectedItem(e.target.value)}
      >

        <option value="">
          Select Item
        </option>

        {menuItems.map((item) => (

          <option key={item.id} value={item.id}>
            {item.itemName} - ₹{item.price}
          </option>

        ))}

      </select>

      <br /><br />

      <input
        type="number"
        placeholder="Quantity"
        value={quantity}
        onChange={(e) => setQuantity(e.target.value)}
      />

      <br /><br />

      <button onClick={placeOrder}>
        Order Now
      </button>

      <p>{message}</p>

      {orderDetails && (

        <div className="order-box">

          <h3>Order Details</h3>

          <p>
            Token Number:
            {" "}
            {orderDetails.tokenNumber}
          </p>

          <p>
            Estimated Wait Time:
            {" "}
            {orderDetails.estimatedWaitTime} mins
          </p>

          <p>
            Status:
            {" "}
            {orderDetails.status}
          </p>

        </div>
      )}

    </div>
  );
}

export default OrderPage;