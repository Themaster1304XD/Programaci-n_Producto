
import java.util.ArrayList;

public class Producto_Programacion_IV_CICLO {

  
    public static void main(String[] args) {
        System.out.println("SISTEMA DE INVENTARIO MINISUPER FAVISA");
        System.out.println("Sede: Nuevo Chimbote");
        System.out.println(" ");
        
        Inventario miInventario = new Inventario();
        
        //Registro de proveedores
        Proveedor provLocal = new Proveedor("P001", "Distribuidora del Norte", "10203040501", "987654321", "Av. Pacifico");
        Proveedor provExpress = new Proveedor("P002", "Abarrotes Santa Rosa", "10987654321" );
        Proveedor provSanJuan = new Proveedor("P003", "Distribuidora San Juan S.A.C.", "20123456789", "987654323", "Av. Industrial 456, Chimbote");
        
        //Registro de categorias
        Categoria catAbarrotes = new Categoria("CAT-01", "Abarrotes","Pastas, aceites y productos de primera necesidad");
        Categoria catFrescos = new Categoria("CAT-02", "Frescos", "Huevos y consumo diario");

        //Registro de productos
        Producto fideos = new Producto(1, "Fideos Anita", "Paquete 500g", "Paquete", 50, "Optimo", 2.50, 3.50, catAbarrotes);
        Producto huevos = new Producto(2, "Huevos La Calera", "Plancha x30", "Plancha", 20, "Optimo", 12.00, 15.00, catFrescos);
        Producto aceite = new Producto(3, "Aceite vegetal 1L", "Botella de aceite vegetal de 1 litro", "Botella", 50, "Optimo", 7.50, 9.50, catAbarrotes);
        
        miInventario.registrarProducto(fideos);
        miInventario.registrarProducto(huevos);
        miInventario.registrarProducto(aceite);
        
        System.out.println("\n INVENTARIO INICIAL");
        miInventario.mostrarInventario();
        
        //CASOS DE BUSQUEDA
        //Caso 1: Busqueda de producto por codigo
        System.out.println("\n BUSQUEDA POR CODIGO");
        Producto productoCodigo = miInventario.buscarProducto(1);
        if(productoCodigo != null){
            productoCodigo.mostrarDatos();
        }else{
            System.out.println("Producto no encontrado");
        }
        
        //Caso 2: Busqueda de producto por nombre
        System.out.println("\n BUSQUEDA POR NOMBRE");
        Producto productoNombre = miInventario.buscarProducto("fideos anita");
        if(productoNombre != null){
            productoNombre.mostrarDatos();
        }else{
            System.out.println("Producto no encontrado");
        }

        //Caso 3: Busqueda de producto inexistente
        System.out.println("\n BUSQUEDA DE PRODUCTO INEXISTENTE");
        Producto productoInexistente = miInventario.buscarProducto("Arroz");
        if(productoInexistente != null){
            productoInexistente.mostrarDatos();
        }else{
            System.out.println("Producto no encontrado");
        }
        
        //Entrada de mercaderia (entrada de fideos)
        System.out.println("\n REGISTRANDO ENTRADA DE MERCADERIA");
        EntradaInventario entrada = new EntradaInventario(101, "23/10/2026", 10, fideos, provLocal, "Optimo");
        entrada.procesarEntrada();
        miInventario.registrarMovimiento(entrada);
        
        //Control de calidad de mercaderia defectuosa
        System.out.println("\n CONTROL DE CALIDAD EN RECEPCION");
        EntradaInventario entradaDefectuosa = new EntradaInventario(102, "23/10/2026", 4, fideos, provLocal, "Defectuoso");
        System.out.println("Stock anterior: " + fideos.getStock());
        entradaDefectuosa.procesarEntrada();
        miInventario.registrarMovimiento(entradaDefectuosa);
        System.out.println("Stock posterior: " + fideos.getStock());
        
        //Un cliente compra huevos (Salida de stock)
        System.out.println("\n REGISTRANDO VENTA (SALIDA)");
        SalidaInventario salida = new SalidaInventario(201, 2, "23/10/2026", huevos);
        salida.ejecutarSalida();
        miInventario.registrarMovimiento(salida);
        
        //Se encuentra mercadería dañada (Merma)
        System.out.println("\n REGISTRANDO MERMA");
        Merma mermaHuevos = new Merma(301, "23/10/2026", 1, huevos, "Huevos rotos en el mostrador");
        mermaHuevos.apartarProducto();
        miInventario.registrarMovimiento(mermaHuevos); 
        
        //Prueba de error controlado con try-catch
        System.out.println("\nPRUEBA DE VALIDACION (ERROR CONTROLADO)");
        try{
            SalidaInventario salidaInvalida = new SalidaInventario(202, 999, "28/11/2026", huevos);
            salidaInvalida.ejecutarSalida();
        } catch (IllegalArgumentException e){
            System.out.println("Error controlado correctamente: " + e.getMessage());
        }
        
        //Demostracion de interfaces
        System.out.println("\n VALIDACION Y GENERACION DE REPORTES");
        Reportable[] registros = {entrada, salida};
        for(Reportable registro : registros){
            Validable validacion = registro;
            System.out.println("-".repeat(50));
            if(validacion.validarRegistro()){
                System.out.println("Registro valido");
                System.out.println(registro.generarReporte());
            }else{
                System.out.println("Registro invalido");
            }
        }
        
        //Demostracion de polimorfismo y casting
        System.out.println("\n POLIMORFISMO Y CASTING");
        ArrayList<Movimiento> movimientos = new ArrayList<>();
        movimientos.add(new EntradaInventario(103, "21/12/2026", 20, aceite,provSanJuan, "Optimo"));
        movimientos.add(new SalidaInventario(203, "21/12/2026", 5, aceite,"Area de ventas"));
        movimientos.add(new Merma(302, "21/12/2026", 2, aceite,"Productos danados durante el almacenamiento"));
        for(Movimiento movimiento : movimientos){
            int stockAntes = movimiento.getProducto().getStock();
            System.out.println("-".repeat(50));
            System.out.println("Movimiento: " + movimiento.getClass().getSimpleName());
            System.out.println("Stock anterior: " + stockAntes);
            movimiento.procesar();
            miInventario.registrarMovimiento(movimiento);
            //Downcasting seguro
            if(movimiento instanceof EntradaInventario){
                EntradaInventario entradaAceite = (EntradaInventario) movimiento;
                System.out.println("Proveedor: " + entradaAceite.getProveedor().getNombreEmpresa());
            }
            System.out.println();
        }

        //Datos de proveedores
        System.out.println("\n DATOS DE PROVEEDORES");
        provLocal.mostrarDatos();
        System.out.println();
        provExpress.mostrarDatos();
        System.out.println();
        provSanJuan.mostrarDatos();
        System.out.println();
        
        //Historial completo de movimientos
        System.out.println("\n HISTORIAL DE MOVIMIENTOS");
        miInventario.mostrarHistorialMovimientos();

        //Inventario final
        System.out.println("\n INVENTARIO FINAL");
        miInventario.mostrarInventario();
    }
}