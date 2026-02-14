import axiosClient from "./axiosClient"; 

export const uploadImage = async (file) => {
  try {
    const formData = new FormData();
    formData.append("file", file);

    // POST al endpoint de upload
    const res = await axiosClient.post("/api/files/upload", formData, {
      headers: {
        "Content-Type": "multipart/form-data", // importante para subir archivos
      },
      withCredentials: true // solo si backend tiene allowCredentials
    });

    // Backend devuelve { imagenUrl: "/uploads/..." }
    return res.data.imagenUrl;
  } catch (error) {
    console.error("Error subiendo la imagen:", error);
    throw error;
  }
};