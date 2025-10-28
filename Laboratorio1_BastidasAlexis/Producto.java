public class Producto {
    // Atributos
    private String nombre;
    private double precio;
    private String codigo;
    private static int contadorProductos = 0;

    // Constructor
    public Producto(String nombre, double precio, String codigo){
        setNombre(nombre);   // usa setter con validación
        setPrecio(precio);   // usa setter con validación
        this.codigo = codigo;
        contadorProductos++;
    }

    // Getters
    public String getNombre(){
        return nombre;
    }

    public double getPrecio(){
        return precio;
    }

    public String getCodigo(){
        return codigo;
    }

    public static int getContadorProductos(){
        return contadorProductos;
    }

    // Setters con validaciones
    public void setNombre(String nombre){
        if(nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre es requerido.");
        }
        this.nombre = nombre;
    }

    public void setPrecio(double precio){
        if(precio < 0){
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
        this.precio = precio;
    }

    public void setCodigo(String codigo){
        this.codigo = codigo;
    }

    // Método protegido para subclases
    protected String getDetalleBase() {
        return " |Código: " + codigo + " | Nombre: " + nombre + " | Precio: $" + precio + " |";
    }
}