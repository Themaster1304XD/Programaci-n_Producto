public class Producto_Programacion_IV_CICLO {

  
    public static void main(String[] args) {
        System.out.println("SISTEMA DE INVENTARIO MINISUPER FAVISA");
        System.out.println("Sede: Nuevo Chimbote");
        System.out.println(" ");
        
        Inventario miInventario = new Inventario();
        
        Proveedor provLocal = new Proveedor("P001", "Distribuidora del Norte", "10203040501", "987654321", "Av. Pacifico");
        Proveedor provExpress = new Proveedor("P002", "Abarrotes Santa Rosa", "10987654321" );
        
        Categoria catAbarrotes = new Categoria("CAT-01", "Abarrotes", "Pastas y productos secos");
        Categoria catFrescos = new Categoria("CAT-02", "Frescos", "Huevos y consumo diario");

        Producto fideos = new Producto(1, "Fideos Anita", "Paquete 500g", "Paquete", 50, "Optimo", 2.50, 3.50, catAbarrotes);
        Producto huevos = new Producto(2, "Huevos La Calera", "Plancha x30", "Plancha", 20, "Optimo", 12.00, 15.00, catFrescos);
        
        miInventario.registrarProducto(fideos);
        miInventario.registrarProducto(huevos);
        
        
        System.out.println("\n INVENTARIO INICIAL");
        miInventario.mostrarInventario();
        
        //Caso 1: Entrada de mercaderia (entrada de fideos)
        System.out.println("\n REGISTRANDO ENTRADA DE MERCADERIA");
        EntradaInventario entrada = new EntradaInventario(101, "23/10/2026", 10, fideos, provLocal, "Optimo");
        entrada.procesarEntrada();
        miInventario.registrarMovimiento(entrada);
        System.out.println("Se ingresaron " + entrada.getCantidad() + " unidades de " + fideos.getNombre());
        
        //CASO 2: Un cliente compra huevos (Salida de stock)
        System.out.println("\n REGISTRANDO VENTA (SALIDA)");
        SalidaInventario salida = new SalidaInventario(201, 2, "23/10/2026", huevos);
        salida.ejecutarSalida();
        miInventario.registrarMovimiento(salida);
        
        //Caso 3: Se encuentra mercadería dañada (Merma)
        System.out.println("\n REGISTRANDO MERMA");
        Merma mermaHuevos = new Merma(301, "23/10/2026", 1, huevos, "Huevos rotos en el mostrador");
        mermaHuevos.apartarProducto();
        miInventario.registrarMovimiento(mermaHuevos); 
        System.out.println("Motivo del descarte: " + mermaHuevos.getMotivoRechazo());
        
        //Caso 4: Prueba de error controlado con try-catch
        System.out.println("\nPRUEBA DE VALIDACION (ERROR CONTROLADO)");
        try{
            SalidaInventario salidaInvalida = new SalidaInventario(202, 999, "28/11/2026", huevos);
            salidaInvalida.ejecutarSalida();
        } catch (IllegalArgumentException e){
            System.out.println("Error controlado correctamente: " + e.getMessage());
        }
        
        System.out.println("\nHISTORIAL DE MOVIMIENTOS");
        miInventario.mostrarHistorialMovimientos();
        
        System.out.println("\nINVENTARIO FINAL AL CIERRE DEL DIA ");
        miInventario.mostrarInventario();
        
        System.out.println("\nDATOS DE PROVEEDORES");
        provLocal.mostrarDatos();
        System.out.println("\n");
        provExpress.mostrarDatos();
    }
    
}
