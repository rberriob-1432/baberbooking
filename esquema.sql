-- ============================================
-- BARBERBOOKING
-- PostgreSQL 18
-- Esquema relacional
-- ============================================

-- ============================================
-- 1. TABLA CLIENTES
-- ============================================

CREATE TABLE clientes (
                          id UUID PRIMARY KEY,
                          nombre VARCHAR(150) NOT NULL,
                          telefono VARCHAR(30) NOT NULL,
                          email VARCHAR(255) NOT NULL
);

-- ============================================
-- 2. TABLA BARBEROS
-- ============================================

CREATE TABLE barberos (
                          id UUID PRIMARY KEY,
                          nombre VARCHAR(150) NOT NULL,
                          telefono VARCHAR(30) NOT NULL
);

-- ============================================
-- 3. TABLA CITAS
-- ============================================

CREATE TABLE citas (
                       id UUID PRIMARY KEY,

                       cliente_id UUID NOT NULL,
                       barbero_id UUID NOT NULL,

                       fecha_hora TIMESTAMP NOT NULL,

                       estado VARCHAR(20) NOT NULL DEFAULT 'PROGRAMADA',

    -- Restricción de estados válidos
                       CONSTRAINT chk_citas_estado
                           CHECK (estado IN ('PROGRAMADA', 'CANCELADA', 'COMPLETADA')),

    -- Relación con clientes
                       CONSTRAINT fk_citas_cliente
                           FOREIGN KEY (cliente_id)
                               REFERENCES clientes(id)
                               ON DELETE RESTRICT,

    -- Relación con barberos
                       CONSTRAINT fk_citas_barbero
                           FOREIGN KEY (barbero_id)
                               REFERENCES barberos(id)
                               ON DELETE RESTRICT
);

-- ============================================
-- 4. ÍNDICES
-- ============================================

CREATE INDEX idx_citas_cliente_id
    ON citas(cliente_id);

CREATE INDEX idx_citas_barbero_id
    ON citas(barbero_id);

CREATE INDEX idx_citas_fecha_hora
    ON citas(fecha_hora);

CREATE INDEX idx_citas_estado
    ON citas(estado);

-- ============================================
-- 5. PREVENIR CITAS DUPLICADAS ACTIVAS
-- PARA EL MISMO BARBERO Y HORARIO
-- ============================================

CREATE UNIQUE INDEX uq_citas_barbero_fecha_programada
    ON citas(barbero_id, fecha_hora)
    WHERE estado = 'PROGRAMADA';

-- ============================================
-- FIN DEL SCRIPT
-- ============================================
