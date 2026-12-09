-- =====================================================================
-- Trebol · Datos de ejemplo (SCRUM-19)
-- Categorías y productos de muestra para desarrollo y pruebas.
-- No incluye clientes, pedidos ni usuarios administradores.
-- =====================================================================

INSERT INTO categoria (nombre, descripcion) VALUES
    ('Ropa',         'Prendas de vestir para adulto e infantil'),
    ('Calzado',      'Zapatos, zapatillas y zapatillas de casa'),
    ('Textil hogar', 'Sábanas, toallas, mantas y edredones');

INSERT INTO producto (nombre, descripcion, precio, stock, categoria_id) VALUES
    ('Pijama algodón manga larga', 'Pijama de algodón para adulto, dos piezas',          24.95, 12, (SELECT id FROM categoria WHERE nombre = 'Ropa')),
    ('Camiseta básica',            'Camiseta de algodón de manga corta',                  9.90, 30, (SELECT id FROM categoria WHERE nombre = 'Ropa')),
    ('Bata polar',                 'Bata de forro polar con cinturón',                   29.90,  0, (SELECT id FROM categoria WHERE nombre = 'Ropa')),
    ('Zapatilla de casa',          'Zapatilla de casa con suela antideslizante',         14.50,  8, (SELECT id FROM categoria WHERE nombre = 'Calzado')),
    ('Deportiva running',          'Zapatilla deportiva ligera',                         49.00,  5, (SELECT id FROM categoria WHERE nombre = 'Calzado')),
    ('Juego de sábanas 135',       'Juego de sábanas de algodón para cama de 135 cm',    34.90, 10, (SELECT id FROM categoria WHERE nombre = 'Textil hogar')),
    ('Toalla de baño',             'Toalla de rizo 100% algodón, 70x140 cm',             12.00, 20, (SELECT id FROM categoria WHERE nombre = 'Textil hogar')),
    ('Edredón nórdico 150',        'Edredón nórdico para cama de 150 cm',                59.90,  3, (SELECT id FROM categoria WHERE nombre = 'Textil hogar'));

INSERT INTO producto_talla (producto_id, talla)
SELECT p.id, t.talla
FROM producto p
JOIN (VALUES
    ('Pijama algodón manga larga', 'S'), ('Pijama algodón manga larga', 'M'), ('Pijama algodón manga larga', 'L'),
    ('Camiseta básica', 'S'), ('Camiseta básica', 'M'), ('Camiseta básica', 'L'), ('Camiseta básica', 'XL'),
    ('Bata polar', 'M'), ('Bata polar', 'L'),
    ('Zapatilla de casa', '38'), ('Zapatilla de casa', '40'), ('Zapatilla de casa', '42'),
    ('Deportiva running', '40'), ('Deportiva running', '41'), ('Deportiva running', '42'), ('Deportiva running', '43')
) AS t(producto, talla) ON t.producto = p.nombre;
