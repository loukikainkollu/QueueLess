import "./styles/app.css";

import {
  BrowserRouter,
  Routes,
  Route,
  Link
} from "react-router-dom";

import MenuPage from "./pages/MenuPage";
import OrderPage from "./pages/OrderPage";
import AdminPage from "./pages/AdminPage";
import LoginPage from "./pages/LoginPage";

import ProtectedRoute from "./components/ProtectedRoute";

function StudentPage() {

  return (

    <div>

      <MenuPage />

      <OrderPage />

    </div>
  );
}

function App() {

  const logout = () => {

    localStorage.removeItem("token");

    localStorage.removeItem("role");

    window.location.href = "/login";
  };

  return (

    <BrowserRouter>

      <div className="container">

        <h1 className="title">
          QueueLess
        </h1>

        <nav style={{ marginBottom: "30px" }}>

          <Link to="/login">
            Login
          </Link>

          {" | "}

          <button
            onClick={logout}
            style={{ marginLeft: "10px" }}
          >
            Logout
          </button>

        </nav>

        <Routes>

          {/* LOGIN PAGE */}

          <Route
            path="/login"
            element={<LoginPage />}
          />

          {/* STUDENT PAGE */}

          <Route
            path="/student"
            element={
              <ProtectedRoute requiredRole="STUDENT">
                <StudentPage />
              </ProtectedRoute>
            }
          />

          {/* ADMIN PAGE */}

          <Route
            path="/admin"
            element={
              <ProtectedRoute requiredRole="ADMIN">
                <AdminPage />
              </ProtectedRoute>
            }
          />

        </Routes>

      </div>

    </BrowserRouter>
  );
}

export default App;