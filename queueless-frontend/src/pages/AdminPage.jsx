import { useEffect, useState } from "react";
import API from "../services/api";

function AdminPage() {

  const [orders, setOrders] = useState([]);

  useEffect(() => {
    fetchOrders();
  }, []);

  const fetchOrders = async () => {

    try {

      const response = await API.get("/orders");

      setOrders(response.data);

    } catch (error) {

      console.error(error);
    }
  };

  const updateStatus = async (id, status) => {

    try {

      await API.put(
        `/orders/${id}/status?status=${status}`
      );

      fetchOrders();

    } catch (error) {

      console.error(error);
    }
  };

  return (

    <div style={{ marginTop: "50px" }}>

      <h2 className="section-title">
        Admin Dashboard
      </h2>

      <div className="menu-grid">

        {orders.map((order) => (

          <div className="card" key={order.id}>

            <h3>
              Token #{order.tokenNumber}
            </h3>

            <p>
              Quantity:
              {" "}
              {order.quantity}
            </p>

            <p>
              Status:
              {" "}
              {order.status}
            </p>

            <p>
              Wait Time:
              {" "}
              {order.estimatedWaitTime} mins
            </p>

            <button
              onClick={() =>
                updateStatus(order.id, "PREPARING")
              }
            >
              Preparing
            </button>

            <br /><br />

            <button
              onClick={() =>
                updateStatus(order.id, "READY")
              }
            >
              Ready
            </button>

            <br /><br />

            <button
              onClick={() =>
                updateStatus(order.id, "COMPLETED")
              }
            >
              Completed
            </button>

          </div>
        ))}

      </div>

    </div>
  );
}

export default AdminPage;