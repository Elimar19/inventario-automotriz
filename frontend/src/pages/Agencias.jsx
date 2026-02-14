import { useEffect, useState } from "react";
import axiosClient from "../api/axiosClient";
import AgenciaForm from "../components/AgenciaForm";
import Menu from "../components/Navbar";

export default function Agencias() {
  const [agencias, setAgencias] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [showForm, setShowForm] = useState(false);
  const [editingId, setEditingId] = useState(null); // Nueva: para identificar el id a editar

  const cargarAgencias = async () => {
    try {
      const res = await axiosClient.get("/agencias");
      setAgencias(res.data);
    } catch (err) {
      console.error("Error al cargar agencias:", err);
      setError("No se pudieron cargar las agencias.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    cargarAgencias();
  }, []);

  // Función nueva: editar
  const handleEdit = (id) => {
    setEditingId(id);
    setShowForm(true);
  };

  // Función nueva: eliminar
  const handleDelete = async (id) => {
    if (!window.confirm("¿Seguro que quieres eliminar esta agencia?")) return;
    try {
      await axiosClient.delete(`/agencias/${id}`);
      cargarAgencias();
    } catch (err) {
      console.error(err);
      alert("Error al eliminar agencia");
    }
  };

  if (loading) return <p>Cargando agencias...</p>;
  if (error) return <p>{error}</p>;

  return (
    <div>
      <Menu />
      <h1>Agencias</h1>

      {/* Botón para mostrar el formulario */}
      <button onClick={() => { setEditingId(null); setShowForm(true); }}>Crear Agencia</button>

      {/* Formulario para crear/editar */}
      {showForm && (
        <AgenciaForm
          id={editingId} // Ahora le pasamos el id para edición
          onSaved={() => {
            setShowForm(false);
            cargarAgencias();
          }}
        />
      )}

      {agencias.length === 0 ? (
        <p>No hay agencias disponibles.</p>
      ) : (
        agencias.map((a) => (
          <div
            key={a.id}
            style={{ border: "1px solid #ccc", marginBottom: "10px", padding: "10px" }}
          >
            <h3>{a.nombre}</h3>
            <p><strong>Ubicación:</strong> {a.ubicacion}</p>
            <p><strong>Medios de Pago:</strong> {a.mediosPago}</p>

            {/* Botones de acción */}
            <button onClick={() => handleEdit(a.id)}>Editar</button>
            <button onClick={() => handleDelete(a.id)} style={{ marginLeft: "10px" }}>Eliminar</button>
          </div>
        ))
      )}
    </div>
  );
}