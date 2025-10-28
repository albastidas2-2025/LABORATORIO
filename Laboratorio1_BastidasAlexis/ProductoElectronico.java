public class ProductoElectronico extends Producto {
    private int mesesGarantia;

    public ProductoElectronico(String nombre, double precio, String codigo, int mesesGarantia) {
        super(nombre, precio, codigo);
        setMesesGarantia(mesesGarantia);
    }

    public int getMesesGarantia() {
        return mesesGarantia;
    }

    public void setMesesGarantia(int mesesGarantia) {
        if (mesesGarantia < 0) {
            throw new IllegalArgumentException("Los meses de garantía no pueden ser negativos.");
        }
        this.mesesGarantia = mesesGarantia;
    }

    @Override
    protected String getDetalleBase() {
        return super.getDetalleBase() + " | Meses de garantía: " + mesesGarantia + " |";
    }
}
