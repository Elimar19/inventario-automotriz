import axiosClient from "../api/axiosClient";

export const getVehiculos = () => axiosClient.get("/vehiculos");

export const getVehiculo = (id) =>
  axiosClient.get(`/vehiculos/${id}`);

export const crearVehiculo = (data) =>
  axiosClient.post("/vehiculos", data);

export const actualizarVehiculo = (id, data) =>
  axiosClient.put(`/vehiculos/${id}`, data);

export const eliminarVehiculo = (id) =>
  axiosClient.delete(`/vehiculos/${id}`);
