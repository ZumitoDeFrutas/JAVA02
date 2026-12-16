package bamo.dominio;

public class Producto{
    //Atributos
    private String codigo;
    private String nombre;
    private String categoria;
    private String marca;
    private int cantidad;
    private double precio;
    private String unidad;
    private int stockMinimo;
    private String fechaVencimiento;

    //Constructor
    public Producto(String codigo, String nombre, String categoria, String marca, int cantidad, double precio, String unidad,  int stockMinimo, String fechaVencimiento){
        this.codigo = codigo;
        this.nombre = nombre;
        this.categoria = categoria;
        this.marca = marca;
        this.cantidad = cantidad;
        this.precio = precio;
        this.unidad = unidad;
        this.stockMinimo = stockMinimo;
        this.fechaVencimiento = fechaVencimiento;
    }

    //Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getCategoria() { return categoria; }
    public String getMarca() { return marca; }
    public int getCantidad() { return cantidad; }
    public double getPrecio() { return precio; }
    public String getUnidad() { return unidad; }
    public int getStockMinimo() { return stockMinimo; }
    public String getFechaVencimiento() { return fechaVencimiento; }
}
