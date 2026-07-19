CREATE DATABASE IF NOT EXISTS bd_sgid_epsel;
USE bd_sgid_epsel;

CREATE TABLE IF NOT EXISTS usuario (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    rol VARCHAR(50) NOT NULL,
    estado VARCHAR(50) DEFAULT 'Pendiente',
    fecha_creacion TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insertar algunos usuarios de prueba (Opcional)
INSERT INTO usuario (nombre, correo, password, rol, estado) VALUES 
('Administrador', 'admin@epsel.com.pe', '123456', 'admin', 'Válido'),
('Juan Perez', 'usuario@epsel.com.pe', '123456', 'usuario', 'Válido'),
('Empleado', 'empleado@epsel.com.pe', '123456', 'empleado', 'Válido')
ON DUPLICATE KEY UPDATE correo=correo;
