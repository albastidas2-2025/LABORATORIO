public class ProductoAlimenticio extends Producto {
    private String fechaCaducidad;

    public ProductoAlimenticio(String nombre, double precio, String codigo, String fechaCaducidad)
            throws InventarioException {
        super(nombre, precio, codigo);
        setFechaCaducidad(fechaCaducidad);
    }

    public String getFechaCaducidad() {
        return fechaCaducidad;
    }

    public void setFechaCaducidad(String fechaCaducidad) throws InventarioException {
        // Validación simulada: fechas "anteriores o iguales" a 2024-01-01
        if (fechaCaducidad.compareTo("2024-01-01") <= 0) {
            throw new InventarioException("El producto está caducado.");
        }
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    protected String getDetalleBase() {
        return super.getDetalleBase() + " | Fecha de caducidad: " + fechaCaducidad + " |";
    }
}
