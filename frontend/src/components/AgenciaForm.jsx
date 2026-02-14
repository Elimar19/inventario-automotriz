import { useState, useEffect } from "react";
import axiosClient from "../api/axiosClient";

export default function AgenciaForm({ id, onSaved }) {
  const [agencia, setAgencia] = useState({
    nombre: "",
    ubicacion: "",
    mediosPago: ""
  });
  const [error, setError] = useState("");

  // Cargar datos si es edición
  useEffect(() => {
    if (id) {
      axiosClient.get(`/agencias/${id}`)
        .then(res => setAgencia(res.data))
        .catch(() => setError("Error al cargar la agencia"));
    }
  }, [id]);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setAgencia(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (id) {
        await axiosClient.put(`/agencias/${id}`, agencia);
      } else {
        await axiosClient.post("/agencias", agencia);
      }
      if (onSaved) onSaved(); // callback para recargar lista o cerrar formulario
    } catch (err) {
      console.error(err);
      setError("Error al guardar agencia");
    }
  };

  return (
    <form onSubmit={handleSubmit} style={{ border: "1px solid #ccc", padding: "10px", marginTop: "10px" }}>
      <h2>{id ? "Editar Agencia" : "Crear Agencia"}</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}
      <input
        type="text"
        name="nombre"
        placeholder="Nombre"
        value={agencia.nombre}
        onChange={handleChange}
        required
        style={{ display: "block", marginBottom: "5px" }}
      />
      <input
        type="text"
        name="ubicacion"
        placeholder="Ubicación"
        value={agencia.ubicacion}
        onChange={handleChange}
        required
        style={{ display: "block", marginBottom: "5px" }}
      />
      <input
        type="text"
        name="mediosPago"
        placeholder="Medios de Pago"
        value={agencia.mediosPago}
        onChange={handleChange}
        required
        style={{ display: "block", marginBottom: "5px" }}
      />
      <button type="submit">{id ? "Actualizar" : "Crear"}</button>
      <button type="button" onClick={() => onSaved && onSaved()} style={{ marginLeft: "10px" }}>Cancelar</button>
    </form>
  );
}