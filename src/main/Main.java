package main;

import models.Producto;
import models.Salon;
import models.Servicio;

public class Main {
    public static void main(String[] args) {
        Producto cafe = new Producto();
        cafe.setNombre("CAFE");
        cafe.setPrecio(500);
        cafe.setCantidad(5);

        System.out.println(cafe);

        Producto carne = new Producto();
        carne.setNombre("RES");
        carne.setPrecio(150);
        carne.setCantidad(5);
        System.out.println(carne);

        Salon seccion = new Salon();
        seccion.setNumero_salon("B-104");
        seccion.setCapacidad(35);
        seccion.setProyector(true);
        System.out.println(seccion);

        Producto agua = new Servicio("agua", 120, "Mes Marzo", "Potable");

        System.out.println(agua);
    }


}
