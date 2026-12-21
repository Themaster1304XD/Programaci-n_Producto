public class Merma extends Movimiento{
    private String motivoRechazo;
    
    public Merma(int codigo, String fecha, int cantidad, Producto producto, String motivoRechazo) {
        super(codigo, fecha, cantidad, producto);
        setMotivoRechazo(motivoRechazo);
    }
    public String getMotivoRechazo(){
         return motivoRechazo;
    }
    public void setMotivoRechazo(String motivoRechazo){
        if(motivoRechazo == null || motivoRechazo.trim().isEmpty()){
            throw new IllegalArgumentException("El motivo de rechazo no puede estar vacio");
        }
        this.motivoRechazo = motivoRechazo;
    }
    public void apartarProducto(){
        if (producto == null){
            throw new IllegalArgumentException("La merma no tiene un producto asociado");
        }
        if(getCantidad() <= 0){
            throw new IllegalArgumentException("La cantidad de merma debe ser mayor a cero");
        }
        if(getCantidad() > producto.getStock()){
            throw new IllegalArgumentException("La cantidad de merma supera el stock disponible");
        }
        int nuevoStock = producto.getStock() - getCantidad();
        producto.setStock(nuevoStock);
        System.out.println("Merma registrada exitosamente");
        System.out.println("Producto: " + producto.getNombre());
        System.out.println("Cantidad descartada: " + getCantidad());
        System.out.println("Motivo: " + motivoRechazo);
        System.out.println("Stock actualizado: " + producto.getStock());
    }
    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Tipo : Merma");
        System.out.println("Motivo de rechazo: " +motivoRechazo);
    }
    @Override
    public void procesar(){
        apartarProducto();
    }
} 
