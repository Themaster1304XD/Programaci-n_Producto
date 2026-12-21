public class SalidaInventario extends Movimiento implements Reportable {
    
    private String destino;
    
    public SalidaInventario(int codigo, String fecha, int cantidad, Producto producto, String destino){
        super(codigo,fecha,cantidad,producto);
        setDestino(destino);
    }
    
    public SalidaInventario(int codigo, int cantidad, String fecha, Producto producto){
        this(codigo,fecha, cantidad, producto, "Zona de ventas");
    }

    public void ejecutarSalida(){
        if(this.producto==null){
            throw new IllegalArgumentException("El movimiento de salida no tiene producto asociado");
        }
        if(this.cantidad<=0){
            throw new IllegalArgumentException("La cantidad de salida debe ser mayor a cero");
        }
        if(this.cantidad>this.producto.getStock()){
            throw new IllegalArgumentException("Error: Cantidad solicitada supera el stock disponible");
        }
        int nuevoStock=producto.getStock()-this.cantidad;
        this.producto.setStock(nuevoStock);
        System.out.println("Salida de inventario exitosa");
        System.out.println("Producto: "+producto.getNombre());
        System.out.println("Cantidad retirada: "+this.cantidad);
        System.out.println("Destino: "+ destino);
        System.out.println("Stock actualizado: " + producto.getStock());
    }
    
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("-> Tipo: Salida");
        System.out.println("Destino: "+ destino);
    }
    public String getDestino(){
        return destino;
    }
    public void setDestino(String destino){
        if(destino==null||destino.trim().isEmpty()){
            throw new IllegalArgumentException("El destino de la salida no puede estar vacio");
        }
        this.destino = destino.trim();
    }
    @Override
    public void procesar(){
        ejecutarSalida();
    }
    @Override
    public boolean validarRegistro(){
        return producto!=null && cantidad>0 && destino!=null && !destino.trim().isEmpty();
    }
    @Override 
    public String generarReporte(){
        String destinoSeguro="N/A";
        if(destino!=null && !destino.trim().isEmpty()){
            destinoSeguro=destino.trim();
        }
        return "Reporte Salida#"+codigo+" - Fecha: "+fecha+" - Destino: "+destinoSeguro+" - Cantidad: "+cantidad;
    }
}
