# SouvenirJavaBE

# Es una aplicación que manejará la venta de Souvenir.

# Se hizo un menú con 8 opciones:
# 1 - Agregar producto: con tres datos básicos y uno automático que es el ID.
# 2 - Listar Productos: Lista todos los productos si es que existen.
# 3 - Buscar por Id: se utiliza únicamente para buscar por ID de producto.
# 4 - Buscar por Nombre: se da la posibilidad también de buscar por nombre en otra opción de menú.
# 5 - Actualizar producto: Se permiten modificar todos los datos a excepción del ID por supuesto. También se puede modificar el nombre porque se pensó que el usuario pudo haberse equivocado al momento de crear. De igual manera en un futuro se restringirá esta posibilidad ya que si el usuario se equivocó en el nombre, debería borrar el producto y volverlo a crear.
# 6 - Eliminar por ID: es para asegurarse que borre un solo producto.
# 7 - Crear Pedido: aún no se implementó la función.
# 8 - Listar Pedido: pendiente una vez que se cree un pedido. Función no implementada.
# 0 - Opción para salir del sistema.

# En todos los casos se validaron el ingreso de valores, tanto para string como para núméricos.
# Se dividieron las excepciones en dos clases, una que valida si encontró el producto por nombre y el otro que valida si encontró el producto por ID.