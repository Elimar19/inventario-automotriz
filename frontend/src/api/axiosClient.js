import axios from "axios";

const axiosClient = axios.create({
  baseURL: "http://localhost:8080",
  headers: {
    "Content-Type": "application/json",
    "Authorization": "Basic " + btoa("admin:admin123") // admin:admin123
  },
});

export default axiosClient;
