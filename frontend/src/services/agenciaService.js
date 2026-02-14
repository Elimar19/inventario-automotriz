import axiosClient from "../api/axiosClient";

export const getAgencias = () =>
  axiosClient.get("/agencias");

export const crearAgencia = (data) =>
  axiosClient.post("/agencias", data);

export const eliminarAgencia = (id) =>
  axiosClient.delete(`/agencias/${id}`);
