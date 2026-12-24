
package controller;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import model.Cliente;
import model.Empleado;
import model.Venta;

/**
 *
 * @author PAUL
 */
public class Controlador{
    public ArrayList<Cliente> listaClientes;
    public ArrayList<Empleado> listaMeseros;
    public ArrayList<Empleado> listaCocineros;
    public ArrayList<Empleado> listaCajeros;
    public ArrayList<Venta> listaVenta;
    public double Capital;

    public Controlador() {
        this.listaClientes = new ArrayList<>();
        listaClientes.add(new Cliente(1298,86.5,"Pepito","Alejandrito","87235167","98064123","pepitoAlejandro@.com"));
        Capital = 86.5;
        this.listaMeseros = new ArrayList<>();
        listaMeseros.add(new Empleado(1201,1200, "Mesero", "Elme", "Sero", "56432781","987064123","elmesero@gmail.com"));
        listaMeseros.add(new Empleado(1601,1200, "Mesero", "Lame", "Sera", "57532781","987014123","lamesera@gmail.com"));
        this.listaCocineros = new ArrayList<>();
        listaCocineros.add(new Empleado(7598,1200,"Cocinero", "Laco","Cinera","34162570","987043251","lacocinera@gmail.com"));
        listaCocineros.add(new Empleado(7508,1200,"Cocinero", "Elco","Cinero","34100570","987041151","elcocinero@gmail.com"));
        this.listaCajeros = new ArrayList<>();
        listaCajeros.add(new Empleado(9012,1200,"Cajero","Laca","Jera","87091232","934178203","lacajera@gmail.com"));
        listaCajeros.add(new Empleado(9992,1200,"Cajero","Elca","Jero","99091232","998778203","elcajero@gmail.com"));
        this.listaVenta = new ArrayList<>(); 

    }
    public void agregarAlistaCliente(Cliente e){
        listaClientes.add(e);
    }
    public void agregarAlistaMeseros(Empleado e){
        listaMeseros.add(e);
    }
    public void agregarAlistaCocineros(Empleado e){
        listaCocineros.add(e);
    }
    public void agregarAlistaCajeros(Empleado e){
        listaCajeros.add(e);
    }
    public void agregarAlistaVenta(Venta e){
        listaVenta.add(e);
    }

    public double getCapital() {
        return Capital;
    }

    public void setCapital(double Capital) {
        this.Capital = this.Capital + Capital;
    }
    public ArrayList<Empleado> listaEmpleadoUnificado() {
    ArrayList<Empleado> lista = new ArrayList<>();
    lista.addAll(listaMeseros);
    lista.addAll(listaCocineros);
    lista.addAll(listaCajeros);
    return lista;
    }

    public void exportarHistorialVentas() {
        if (listaVenta == null || listaVenta.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay ventas registradas para exportar.");
            return;
        }
        JFileChooser explorador = new JFileChooser();
        explorador.setDialogTitle("Guardar historial de ventas");
        int seleccion = explorador.showSaveDialog(null);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File archivo = explorador.getSelectedFile();
            if (!archivo.getName().toLowerCase().endsWith(".txt")) {
                archivo = new File(archivo.getAbsolutePath() + ".txt");
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
                DateTimeFormatter formatoFecha = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
                writer.write("===== HISTORIAL DE VENTAS =====");
                writer.newLine();
                writer.newLine();
                for (Venta venta : listaVenta) {
                    writer.write("Fecha: " + venta.getFecha().format(formatoFecha));
                    writer.newLine();
                    writer.write("Productos:");
                    writer.newLine();
                    for (ArrayList<String> lista : venta.getVentas()) {
                        for (String item : lista) {
                            writer.write(" - " + item);
                            writer.newLine();
                        }
                    }
                    writer.write("---------------------------------------");
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(null, "Historial exportado correctamente a:\n" + archivo.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error\nHubieron fallas: " + e.getMessage());
            }
        }
    }
    
    public void exportarEmpleados(){
        ArrayList<Empleado> todos = new ArrayList<>();
        todos.addAll(listaMeseros);
        todos.addAll(listaCocineros);
        todos.addAll(listaCajeros);
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Guardar empleados");
        int seleccion = fileChooser.showSaveDialog(null);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            if (!archivo.getName().toLowerCase().endsWith(".txt")) {
                archivo = new File(archivo.getAbsolutePath() + ".txt");
            }
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
                writer.write("===== LISTA DE EMPLEADOS =====");
                writer.newLine();
                writer.newLine();
                for (Empleado e : todos) {
                    writer.write(e.getID()+";"+e.getNombre()+";"+e.getApellido()+";"+e.getDNI()+";"+e.getTelefono()+";"+e.getEmail()+";"+e.getTipo()+";"+e.getSueldo()+";"+e.getAtendidos());
                    writer.newLine();
                }
                JOptionPane.showMessageDialog(null, "Empleados exportados correctamente a:\n" + archivo.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error al exportar empleados: " + e.getMessage());
            }
        }
    }
    
    public void importarEmpleados() {
        JFileChooser fileChooser = new JFileChooser();fileChooser.setDialogTitle("Selecciona archivo de empleados");
        int seleccion = fileChooser.showOpenDialog(null);
        if (seleccion == JFileChooser.APPROVE_OPTION) {
            File archivo = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
                String linea;
                linea = reader.readLine();
                if (linea != null && linea.startsWith("====")) {
                    linea = reader.readLine();
                }
                while (linea != null) {
                    if (!linea.trim().isEmpty()) {
                        String[] partes = linea.split(";");
                        if (partes.length < 10) {
                            
                            Empleado emp = new Empleado(Integer.parseInt(partes[0]),Double.parseDouble(partes[7]),partes[6],partes[1],partes[2],partes[3],partes[4],partes[5]);
                            emp.setAtendidos(Integer.parseInt(partes[8]));
                        switch (emp.getTipo().toLowerCase()) {
                            case "mesero":
                            case "meseros":
                                listaMeseros.add(emp);
                                break;
                            case "cocinero":
                            case "cocineros":
                                listaCocineros.add(emp);
                                break;
                            case "cajero":
                            case "cajeros":
                                listaCajeros.add(emp);
                                break;
                            default:
                                System.out.println("Tipo desconocido: " + emp.getTipo());
                                break;
                        }
                    }
                }
                    linea = reader.readLine();
                }
                JOptionPane.showMessageDialog(null, "Empleados importados correctamente desde:\n" + archivo.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, "Error\nHubieron fallas: " + e.getMessage());
            }
        }
    }
    
}
