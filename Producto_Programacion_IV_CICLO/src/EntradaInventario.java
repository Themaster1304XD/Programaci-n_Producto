public class EntradaInventario extends Movimiento implements Reportable{
    private Proveedor proveedor;
    private String estadoVerificado;
    
    public EntradaInventario(int codigo, String fecha, int cantidad, Producto producto, Proveedor proveedor, String estadoVerificado) {
        super(codigo, fecha, cantidad, producto);
        setProveedor(proveedor);
        setEstadoVerificado(estadoVerificado);
    }
    public Proveedor getProveedor(){
        return proveedor;
    }
    public void setProveedor(Proveedor proveedor) {
        if (proveedor == null) {
             throw new IllegalArgumentException("Proveedor no puede estar vacio");
        }
        this.proveedor=proveedor;
    }
    public String getEstadoVerificado(){
        return estadoVerificado;
    }
    public void setEstadoVerificado(String estadoVerificado) {
        if(estadoVerificado!= null && (estadoVerificado.equals("Optimo") || estadoVerificado.equals("Defectuoso") || estadoVerificado.equals("Merma"))) {
            this.estadoVerificado = estadoVerificado;
        } else {
            throw new IllegalArgumentException("Estado no valido. Use: Optimo, Defectuoso o Merma");
        }
    }
    public void procesarEntrada(){
        if (producto == null){
            throw new IllegalArgumentException("La entrada no tiene un producto asociado");
        }
        
        if("Optimo".equalsIgnoreCase(estadoVerificado)){
            producto.setStock(producto.getStock() + getCantidad());
            System.out.println("Entrada registrada exitosamente");
            System.out.println("Producto: " + producto.getNombre());
            System.out.println("Cantidad ingresada: " + getCantidad());
            System.out.println("Stock actualizado: " + producto.getStock());
        }else{
            System.out.println("Mercaderia rechazada en recepcion");
            System.out.println("Producto: " + producto.getNombre());
            System.out.println("Cantidad rechazada: " + getCantidad());
            System.out.println("Estado: " + estadoVerificado);
            System.out.println("Stock sin modificaciones: " + producto.getStock());
            
        }
    }
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Tipo: Entrada");
        System.out.println("Proveedor: " + proveedor.getNombreEmpresa());
        System.out.println("Estado verificado: " + estadoVerificado);
        
        if("Optimo".equalsIgnoreCase(estadoVerificado)){
            System.out.println("Resultado: Mercaderia aceptada");
        }else{
            System.out.println("Resultado: Mercaderia rechazada");
        }
    }
    @Override
    public void procesar(){
        procesarEntrada();
    }
    @Override
    public boolean validarRegistro(){
        return producto!=null && proveedor !=null && cantidad>0 && estadoVerificado!=null;
    }
    @Override
    public String generarReporte(){
        String nombreProveedor="N/A";
        if(proveedor!=null){
            nombreProveedor=proveedor.getNombreEmpresa();
        }
        String estado="N/A";
        if(estadoVerificado!=null){
            estado=estadoVerificado;
        }
        return "Reporte Entrada #"+codigo+" - Fecha: "+fecha+" - Proveedor: "+nombreProveedor+ " - Estado: "+estado+ " - Cantidad: "+cantidad;
    }
}
