SET NAMES utf8mb4;

CREATE TABLE IF NOT EXISTS producto (
  codigo VARCHAR(10) PRIMARY KEY,
  nombre VARCHAR(60) NOT NULL,
  categoria VARCHAR(40) NOT NULL,
  marca VARCHAR(40) NOT NULL,
  cantidad INT NOT NULL,
  precio DECIMAL(8,2) NOT NULL,
  unidad VARCHAR(30) NOT NULL,
  stock_minimo INT NOT NULL,
  fecha_vencimiento DATE NULL
);

INSERT INTO producto VALUES
  ('P001', 'Leche', 'Lácteos', 'Vita', 3, 1.0, 'funda 1L', 5, '2027-01-15'),
  ('P002', 'Queso fresco', 'Lácteos', 'El Ordeño', 8, 2.5, '500g', 3, '2027-01-05'),
  ('P003', 'Yogurt', 'Lácteos', 'Tony', 12, 1.75, 'botella 1L', 4, '2027-01-20'),
  ('P004', 'Mantequilla', 'Lácteos', 'Reina', 6, 1.2, '250g', 2, '2027-03-10'),
  ('P005', 'Jugo de naranja', 'Bebidas', 'Del Valle', 10, 0.8, 'caja 250ml', 5, '2027-04-12'),
  ('P006', 'Gaseosa', 'Bebidas', 'Coca-Cola', 24, 1.5, 'botella 1.35L', 10, '2027-06-30'),
  ('P007', 'Agua', 'Bebidas', 'Tesalia', 30, 0.5, 'botella 500ml', 12, NULL),
  ('P008', 'Pony Malta', 'Bebidas', 'Pony Malta', 15, 0.9, 'botella 300ml', 6, '2027-05-18'),
  ('P009', 'Salchicha', 'Embutidos', 'Plumrose', 7, 2.8, 'paquete 400g', 3, '2027-01-25'),
  ('P010', 'Jamón', 'Embutidos', 'Plumrose', 5, 3.2, 'paquete 250g', 2, '2027-01-18'),
  ('P011', 'Mortadela', 'Embutidos', 'Plumrose', 9, 2.1, 'paquete 300g', 3, '2027-02-02'),
  ('P012', 'Arroz', 'Granos y abarrotes', 'Gustadina', 40, 1.1, 'funda 1kg', 15, '2027-09-01'),
  ('P013', 'Azúcar', 'Granos y abarrotes', 'San Carlos', 35, 1.0, 'funda 1kg', 12, NULL),
  ('P014', 'Aceite', 'Granos y abarrotes', 'La Favorita', 14, 2.6, 'botella 1L', 5, '2027-08-20'),
  ('P015', 'Fideo', 'Granos y abarrotes', 'Oriental', 20, 0.85, 'funda 400g', 8, '2027-07-14'),
  ('P016', 'Huevos', 'Granos y abarrotes', 'Granja local', 18, 0.2, 'unidad', 30, '2026-12-28'),
  ('P017', 'Pan', 'Panadería', 'Panadería del barrio', 50, 0.15, 'unidad', 20, '2026-12-11'),
  ('P018', 'Papas fritas', 'Snacks', 'Ruffles', 16, 0.6, 'funda 35g', 8, '2027-03-22'),
  ('P019', 'Galletas', 'Snacks', 'Ricas', 22, 0.4, 'paquete', 10, '2027-05-05'),
  ('P020', 'Papel higiénico', 'Aseo', 'Familia', 11, 0.95, 'rollo', 6, NULL);
