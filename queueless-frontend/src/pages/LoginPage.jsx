import { useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";

function LoginPage() {

  const navigate = useNavigate();

  const [email, setEmail] = useState("");

  const [password, setPassword] = useState("");

  const [message, setMessage] = useState("");

  const login = async () => {

    try {

      const response = await API.post(
        "/auth/login",
        {
          email,
          password
        }
      );

      localStorage.setItem(
        "token",
        response.data.token
      );

      localStorage.setItem(
        "role",
        response.data.role
      );

      setMessage("Login successful");

      if (response.data.role === "ADMIN") {

        navigate("/admin");

      } else {

        navigate("/student");
      }

    } catch (error) {

      console.error(error);

      setMessage("Invalid credentials");
    }
  };

  return (

    <div style={{ marginTop: "50px" }}>

      <h2 className="section-title">
        Login
      </h2>

      <input
        type="email"
        placeholder="Enter email"
        value={email}
        onChange={(e) =>
          setEmail(e.target.value)
        }
      />

      <br /><br />

      <input
        type="password"
        placeholder="Enter password"
        value={password}
        onChange={(e) =>
          setPassword(e.target.value)
        }
      />

      <br /><br />

      <button onClick={login}>
        Login
      </button>

      <p>{message}</p>

    </div>
  );
}

export default LoginPage;