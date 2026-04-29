/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.class_pedido;

import java.util.ArrayList;
/**
 *
 * @author Cosmo 2
 */
// Commit 2: Implementación de lógica de agregado y cálculo de total
public class Pedido {
    private int Pedido;
    private ArrayList<Plato> listaPlatos;

    public Pedido(int idPedido) {
        this.Pedido = idPedido;
        listaPlatos = new ArrayList<>();
    }


    private boolean existePlato(String nombre) {
        for (Plato p : listaPlatos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return true;
            }
        }
        return false;
    }

    // Agregar plato
    public void agregarPlato(String nombre, double precio, int cantidad) {

        if (nombre.isEmpty() || precio <= 0 || cantidad <= 0) {
            System.out.println("Datos inválidos.");
            return;
        }

        if (existePlato(nombre)) {
            System.out.println("El plato ya existe.");
            return;
        }

        listaPlatos.add(new Plato(nombre, precio, cantidad));
        System.out.println("Plato agregado.");
    }

   
    public double calcularTotal() {
        if (listaPlatos.isEmpty()) {
            System.out.println("Pedido vacío.");
            return 0;
        }

        double total = 0;
        for (Plato p : listaPlatos) {
            total += p.getSubtotal();
        }
        return total;
    }

 
    public void mostrarResumen() {
        for (Plato p : listaPlatos) {
            System.out.println(p.getNombre() + " x" + p.getCantidad()
                    + " = " + p.getSubtotal());
        }
        System.out.println("TOTAL: " + calcularTotal());
    }


    public void eliminarPlato(String nombre) {
        listaPlatos.removeIf(p -> p.getNombre().equalsIgnoreCase(nombre));
    }

 
    public static void main(String[] args) {
        Pedido p = new Pedido(1);

        p.agregarPlato("Ceviche", 30, 2);
        p.agregarPlato("Inka Cola", 5, 3);

        p.mostrarResumen();
    }
}

