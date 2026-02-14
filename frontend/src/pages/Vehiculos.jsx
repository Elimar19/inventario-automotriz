import { useEffect, useState } from "react";
import { getVehiculos } from "../services/vehiculoService";
import VehiculoForm from "../components/VehiculoForm";
import axiosClient from "../api/axiosClient";
import Menu from "../components/Navbar";

export default function Vehiculos() {
  const [vehiculos, setVehiculos] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [editingId, setEditingId] = useState(null);

  const cargarVehiculos = async () => {
    try {
      const res = await getVehiculos();
      setVehiculos(res.data);
      setError(null); // Clear any previous errors
    } catch (err) {
      console.error("Error al cargar vehículos:", err);
      console.error("Error response:", err.response);
      console.error("Error message:", err.message);
      setError(`No se pudieron cargar los vehículos. ${err.message || ''}`);
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    cargarVehiculos();
  }, []);

  const handleEdit = (id) => {
    setEditingId(id);
    setShowForm(true);
  };

  const handleDelete = async (id) => {
    if (!window.confirm("¿Seguro que quieres eliminar este vehículo?")) return;
    try {
      await axiosClient.delete(`/vehiculos/${id}`);
      cargarVehiculos();
    } catch (err) {
      console.error(err);
      alert("Error al eliminar vehículo");
    }
  };

  if (loading) return <p>Cargando vehículos...</p>;
  if (error) return <p>{error}</p>;

  return (
    <div>
      <Menu />
      <h1>Vehículos</h1>

      <button className="btn btn-primary mb-3" onClick={() => { setEditingId(null); setShowForm(true); }}>Crear Vehículo</button>

      {showForm && (
        <VehiculoForm
          id={editingId}
          onSaved={() => {
            setShowForm(false);
            cargarVehiculos();
          }}
        />
      )}

      {vehiculos.length === 0 ? (
        <p>No hay vehículos disponibles.</p>
      ) : (
        <div className="container mt-4">
          <div className="row">
            {vehiculos.map(v => (
              <div className="col-md-4 mb-4" key={v.id}>
                <div className="card shadow">

                  {v.imagenUrl && (
                    <img
                      src={v.imagenUrl.startsWith("http") ? v.imagenUrl : `http://localhost:8080${v.imagenUrl}`}
                      className="card-img-top"
                      style={{ height: "200px", objectFit: "cover" }}
                      alt="vehiculo"
                    />
                  )}

                  <div className="card-body">
                    <h5 className="card-title">{v.modelo}</h5>
                    <h6 className="card-subtitle mb-2 text-muted">{v.titulo}</h6>
                    <p className="card-text">{v.descripcion}</p>
                    <p><strong>Año:</strong> {v.anio}</p>
                    <p><strong>Motor:</strong> {v.motor} - <strong>Cilindrada:</strong> {v.cilindrada}</p>
                    <p><strong>Precio Venta USD:</strong> ${v.precioVentaUSD} | <strong>VES:</strong> {v.precioVentaVES}</p>
                    <p><strong>Precio Alquiler USD:</strong> ${v.precioAlquilerUSD} | <strong>VES:</strong> {v.precioAlquilerVES}</p>
                    {v.agencia && (
                      <div style={{ marginTop: "5px" }}>
                        <strong>Agencia:</strong> {v.agencia.nombre} - {v.agencia.ubicacion}
                        <br />
                        <strong>Medios de pago:</strong> {v.agencia.mediosPago}
                      </div>
                    )}

                    <button className="btn btn-primary" onClick={() => handleEdit(v.id)}>Editar</button>
                    <button className="btn btn-danger ms-2" onClick={() => handleDelete(v.id)}>Eliminar</button>
                  </div>

                </div>
              </div>
            ))}
          </div>
        </div>
      )}
    </div>
  );
}