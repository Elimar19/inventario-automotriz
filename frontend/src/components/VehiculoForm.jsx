import { useState, useEffect } from "react";
import axiosClient from "../api/axiosClient";

export default function VehiculoForm({ id, onSaved }) {
  const [vehiculo, setVehiculo] = useState({
    modelo: "",
    descripcion: "",
    anio: "",
    precioVentaUSD: "",
    precioVentaVES: "",
    precioAlquilerUSD: "",
    precioAlquilerVES: "",
    motor: "",
    cilindrada: "",
    titulo: "",
    agenciaId: "",
    imagenUrl: ""
  });
  const [agencias, setAgencias] = useState([]);
  const [error, setError] = useState("");
  const [uploadingImage, setUploadingImage] = useState(false);

  const uploadImage = async (file) => {
    const formData = new FormData();
    formData.append("file", file);

    const res = await fetch(
      "http://localhost:8080/api/files/upload",
      {
        method: "POST",
        body: formData,
        headers: {
          "Authorization": "Basic " + btoa("admin:admin123")
        }
      }
    );

    return await res.text(); // devuelve la URL de la imagen
  };

  // Cargar vehiculo si es edición
  useEffect(() => {
    if (id) {
      axiosClient.get(`/vehiculos/${id}`)
        .then(res => {
          // Convertir agencia a solo id para el select
          setVehiculo({
            ...res.data,
            agenciaId: res.data.agencia?.id || ""
          });
        })
        .catch(() => setError("Error al cargar el vehículo"));
    }
  }, [id]);

  // Cargar todas las agencias para el select
  useEffect(() => {
    axiosClient.get("/agencias")
      .then(res => setAgencias(res.data))
      .catch(() => setError("Error al cargar agencias"));
  }, []);

  const handleChange = (e) => {
    const { name, value } = e.target;
    setVehiculo(prev => ({ ...prev, [name]: value }));
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      const payload = {
        ...vehiculo,
        anio: vehiculo.anio ? parseInt(vehiculo.anio) : 0,
        precioVentaUSD: vehiculo.precioVentaUSD ? parseFloat(vehiculo.precioVentaUSD) : 0,
        precioVentaVES: vehiculo.precioVentaVES ? parseFloat(vehiculo.precioVentaVES) : 0,
        precioAlquilerUSD: vehiculo.precioAlquilerUSD ? parseFloat(vehiculo.precioAlquilerUSD) : 0,
        precioAlquilerVES: vehiculo.precioAlquilerVES ? parseFloat(vehiculo.precioAlquilerVES) : 0,
        agencia: { id: vehiculo.agenciaId ? parseInt(vehiculo.agenciaId) : null }
      };

      if (id) {
        await axiosClient.put(`/vehiculos/${id}`, payload);
      } else {
        await axiosClient.post("/vehiculos", payload);
      }

      if (onSaved) onSaved();
    } catch (err) {
      console.error(err);
      if (err.response && err.response.data) {
        // Si el backend devuelve un mensaje directo
        if (typeof err.response.data === 'string') {
          setError(err.response.data);
        } else if (err.response.data.message) {
          setError(err.response.data.message);
        } else {
          setError("Error al guardar: Verifique los datos");
        }
      } else {
        setError("Error al conectar con el servidor");
      }
    }
  };

  return (
    <form onSubmit={handleSubmit} style={{ border: "1px solid #ccc", padding: "10px", marginTop: "10px" }}>
      <h2>{id ? "Editar Vehículo" : "Crear Vehículo"}</h2>
      {error && <p style={{ color: "red" }}>{error}</p>}

      <input type="text" name="modelo" placeholder="Modelo" value={vehiculo.modelo} onChange={handleChange} required style={{ display: "block", marginBottom: "5px" }} />
      <input type="text" name="descripcion" placeholder="Descripción" value={vehiculo.descripcion} onChange={handleChange} required style={{ display: "block", marginBottom: "5px" }} />
      <input type="number" name="anio" placeholder="Año" value={vehiculo.anio} onChange={handleChange} required style={{ display: "block", marginBottom: "5px" }} />
      <input type="number" name="precioVentaUSD" placeholder="Precio Venta USD" value={vehiculo.precioVentaUSD} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="number" name="precioVentaVES" placeholder="Precio Venta VES" value={vehiculo.precioVentaVES} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="number" name="precioAlquilerUSD" placeholder="Precio Alquiler USD" value={vehiculo.precioAlquilerUSD} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="number" name="precioAlquilerVES" placeholder="Precio Alquiler VES" value={vehiculo.precioAlquilerVES} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="text" name="motor" placeholder="Motor" value={vehiculo.motor} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="text" name="cilindrada" placeholder="Cilindrada" value={vehiculo.cilindrada} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="text" name="titulo" placeholder="Título" value={vehiculo.titulo} onChange={handleChange} style={{ display: "block", marginBottom: "5px" }} />
      <input type="file"
        className="form-control mb-2"
        accept="image/*"
        disabled={uploadingImage}
        onChange={async e => {
          const file = e.target.files[0];
          if (!file) return;

          try {
            setUploadingImage(true);
            setError("");
            const url = await uploadImage(file);
            setVehiculo(prev => ({ ...prev, imagenUrl: url }));
          } catch (err) {
            console.error("Error uploading image:", err);
            setError("Error al subir la imagen. Intenta de nuevo.");
          } finally {
            setUploadingImage(false);
          }
        }}
      />
      {uploadingImage && <p style={{ color: "blue", fontSize: "12px" }}>Subiendo imagen...</p>}

      <select name="agenciaId" value={vehiculo.agenciaId} onChange={handleChange} required style={{ display: "block", marginBottom: "5px" }}>
        <option value="">Selecciona una Agencia</option>
        {agencias.map(a => (
          <option key={a.id} value={a.id}>{a.nombre}</option>
        ))}
      </select>

      <button type="submit" disabled={uploadingImage}>
        {uploadingImage ? "Subiendo imagen..." : (id ? "Actualizar" : "Crear")}
      </button>
      <button type="button" onClick={() => onSaved && onSaved()} style={{ marginLeft: "10px" }}>Cancelar</button>
    </form>
  );
}