import { useEffect, useState } from "react";
import "./App.css";

const API_URL = "http://localhost:9012/api/v1/flights";

function App() {
  const [flights, setFlights] = useState([]);

  const [flight, setFlight] = useState({
    code: "",
    carrier: "",
    source: "",
    destination: "",
    cost: "",
  });

  const [route, setRoute] = useState({
    source: "",
    destination: "",
  });

  const [price, setPrice] = useState({
    min: "",
    max: "",
  });

  const fetchFlights = async () => {
    try {
      const response = await fetch(API_URL);
      const data = await response.json();
      setFlights(data);
    } catch (error) {
      console.log(error);
    }
  };

  useEffect(() => {
    fetchFlights();
  }, []);

  const handleChange = (e) => {
    setFlight({
      ...flight,
      [e.target.name]: e.target.value,
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      await fetch(API_URL, {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
        },
        body: JSON.stringify(flight),
      });

      setFlight({
        code: "",
        carrier: "",
        source: "",
        destination: "",
        cost: "",
      });

      fetchFlights();
    } catch (error) {
      console.log(error);
    }
  };

  const deleteFlight = async (code) => {
    try {
      await fetch(`${API_URL}/${code}`, {
        method: "DELETE",
      });

      fetchFlights();
    } catch (error) {
      console.log(error);
    }
  };

  const searchByCode = async (code) => {
    if (!code) {
      fetchFlights();
      return;
    }

    try {
      const response = await fetch(`${API_URL}/code/${code}`);
      const data = await response.json();

      setFlights([data]);
    } catch (error) {
      console.log(error);
    }
  };

  const searchByCarrier = async (carrier) => {
    if (!carrier) {
      fetchFlights();
      return;
    }

    try {
      const response = await fetch(`${API_URL}/carrier/${carrier}`);
      const data = await response.json();

      setFlights(data);
    } catch (error) {
      console.log(error);
    }
  };

  const searchByRoute = async () => {
    try {
      const response = await fetch(
        `${API_URL}/route?source=${route.source}&destination=${route.destination}`
      );

      const data = await response.json();

      setFlights(data);
    } catch (error) {
      console.log(error);
    }
  };

  const searchByPrice = async () => {
    try {
      const response = await fetch(
        `${API_URL}/price?min=${price.min}&max=${price.max}`
      );

      const data = await response.json();

      setFlights(data);
    } catch (error) {
      console.log(error);
    }
  };

  return (
    <div className="container">
      <h1>Flight Management System</h1>

      <form className="flight-form" onSubmit={handleSubmit}>
        <input
          type="number"
          placeholder="Flight Code"
          name="code"
          value={flight.code}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          placeholder="Carrier"
          name="carrier"
          value={flight.carrier}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          placeholder="Source"
          name="source"
          value={flight.source}
          onChange={handleChange}
          required
        />

        <input
          type="text"
          placeholder="Destination"
          name="destination"
          value={flight.destination}
          onChange={handleChange}
          required
        />

        <input
          type="number"
          placeholder="Cost"
          name="cost"
          value={flight.cost}
          onChange={handleChange}
          required
        />

        <button type="submit">Add Flight</button>
      </form>

      <div className="search-section">
        <input
          type="number"
          placeholder="Search By Code"
          onChange={(e) => searchByCode(e.target.value)}
        />

        <input
          type="text"
          placeholder="Search By Carrier"
          onChange={(e) => searchByCarrier(e.target.value)}
        />

        <div className="route-box">
          <input
            type="text"
            placeholder="Source"
            value={route.source}
            onChange={(e) =>
              setRoute({
                ...route,
                source: e.target.value,
              })
            }
          />

          <input
            type="text"
            placeholder="Destination"
            value={route.destination}
            onChange={(e) =>
              setRoute({
                ...route,
                destination: e.target.value,
              })
            }
          />

          <button onClick={searchByRoute}>
            Search Route
          </button>
        </div>

        <div className="price-box">
          <input
            type="number"
            placeholder="Min Price"
            value={price.min}
            onChange={(e) =>
              setPrice({
                ...price,
                min: e.target.value,
              })
            }
          />

          <input
            type="number"
            placeholder="Max Price"
            value={price.max}
            onChange={(e) =>
              setPrice({
                ...price,
                max: e.target.value,
              })
            }
          />

          <button onClick={searchByPrice}>
            Search Price
          </button>
        </div>

        <button className="show-all-btn" onClick={fetchFlights}>
          Show All Flights
        </button>
      </div>

      <div className="table-container">
        <table>
          <thead>
            <tr>
              <th>Code</th>
              <th>Carrier</th>
              <th>Source</th>
              <th>Destination</th>
              <th>Cost</th>
              <th>Action</th>
            </tr>
          </thead>

          <tbody>
            {flights.map((f) => (
              <tr key={f.code}>
                <td>{f.code}</td>
                <td>{f.carrier}</td>
                <td>{f.source}</td>
                <td>{f.destination}</td>
                <td>₹ {f.cost}</td>

                <td>
                  <button
                    className="delete-btn"
                    onClick={() => deleteFlight(f.code)}
                  >
                    Delete
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}

export default App;