import Navbar from "../components/Navbar";

export default function Home() {
  return (
    <>
      <Navbar />

      <div className="container mt-5">
        <div className="p-5 mb-4 bg-light rounded shadow">
          <h1 className="display-5 fw-bold">
            Inventario Automotriz
          </h1>
          <p className="lead">
            Gestiona vehículos y agencias fácilmente.
          </p>
        </div>
      </div>
    </>
  );
}