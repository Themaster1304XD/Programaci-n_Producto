
import java.util.ArrayList;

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
        
        //Caso 5: Demostracion de polimorfismo y casting
        System.out.println("\nPOLIMORFISMO Y CASTING");
        Categoria categoria5 = new Categoria("CAT-05", "Abarrotes", "Productos alimenticios de consumo básico y de primera necesidad");
        Producto producto5 = new Producto(5, "Aceite vegetal 1L", "Botella de aceite vegetal comestible de 1 litro", "botella", 50, "Optimo", 7.50, 9.50, categoria5);
        Proveedor proveedor5 = new Proveedor("P005", "Distribuidora de Abarrotes San Juan S.A.C.", "20123456789", "987654321", "Av. Circunvalación 456, Juliaca");        
        
        ArrayList<Movimiento> movimientos = new ArrayList<>();
        movimientos.add(new EntradaInventario(501, "21/12/2026", 20, producto5, proveedor5, "Optimo"));
        movimientos.add(new SalidaInventario(502, "21/12/2026", 5, producto5, "Area de ventas"));
        movimientos.add(new Merma(503, "21/12/2026", 2, producto5, "Productos danados durante el almacenamiento"));
        
        for (Movimiento movimiento : movimientos){
            int stockAntes = producto5.getStock();
            System.out.println("-".repeat(50));
            System.out.println("Movimiento: " + movimiento.getClass().getSimpleName());
            System.out.println("-".repeat(50));
            
            movimiento.procesar();
            System.out.println("Stock antes: " + stockAntes);
            System.out.println("Stock despues: " + producto5.getStock());
                
            if (movimiento instanceof EntradaInventario){
                EntradaInventario entrada5 = (EntradaInventario) movimiento;
                System.out.println("Proveedor: " + entrada5.getProveedor().getNombreEmpresa());
            }else if (movimiento instanceof SalidaInventario){
                SalidaInventario salida5 = (SalidaInventario) movimiento;
                System.out.println("Destino: " + salida5.getDestino());
            }else if (movimiento instanceof Merma){
                Merma merma5 = (Merma) movimiento;
                System.out.println("Motivo de rechazo: " + merma5.getMotivoRechazo());
            }
            
            System.out.println();
        }
    }
    
}
