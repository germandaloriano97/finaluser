# Microservicio Usuarios

Definicion de las principales funcionales del microservicio

## Atributos

- **id(long)**: es una llave primaria para la identificacion de cada producto
- **name(String(50))**: representa el nombre del producto que debe tener una lingitud maxima de 50
- **description(String(100))**: representa la descripcion del producto con longitud maxima de 100
- **price(Double(1000))**: representa el precio del producto, longitud maxima 150
- **quantity(long(200))**: representa la cantidad de productos, longitud maxima 200

## Requerimiento funcionales

- **crear producto**: permite insertar producto en base de datos
- **buscar producto nombre**: permite buscar un producto por nombre
- **actualizar usuario**: permite actualizar producto por id
- **obtener todos los productos**: mostrar todos los productos de la base de datos
- **buscar producto id**: permite buscar un producto por id
- **eliminar producto**: permite eliminar producto por id