package main.java.org.example;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        Pedido p1 = new Pedido(1L, LocalDate.now(), Estado.PENDIENTE,150.99);
        Usuario u1 = new Usuario(1L,"juan","perez","juanperez@gmail.com","2612585050","123456",Rol.USUARIO);
        u1.addPedidos(p1);
        Pedido p2 = new Pedido(2L, LocalDate.now(), Estado.PENDIENTE,207.57);
        u1.addPedidos(p2);
        Pedido p3 = new Pedido(1L, LocalDate.now(), Estado.PENDIENTE,150.99);
        u1.addPedidos(p3);
        System.out.println("Mostrar los pedidos del usuario 1");
        for (Pedido pedido: u1.getPedidos()) {
            System.out.println(pedido);
        }
    }
}