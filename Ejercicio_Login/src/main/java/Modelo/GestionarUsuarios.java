/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.io.*;
import java.util.ArrayList;

public class GestionarUsuarios {

    private final String rutaArchivo;
    private ArrayList<Usuario> usuarios;

    public GestionarUsuarios(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.usuarios = leerArchivo();
    }

    public void agregar(Usuario u) {
        usuarios.add(u);
        guardarArchivo();
    }

    public ArrayList<Usuario> getUsuarios() {
        return new ArrayList<>(usuarios);
    }

    public Usuario buscarPorCorreoYPassword(String correo, String password) {
        for (Usuario u : usuarios) {
            if (u.getCorreo().equals(correo) && u.getPassword().equals(password)) {
                return u;
            }
        }
        return null;
    }

    private void guardarArchivo() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(rutaArchivo, false))) {
            for (Usuario u : usuarios) {
                bw.write(String.join(",",
                        u.getId(),
                        u.getNombre(),
                        u.getCorreo(),
                        u.getPassword(),
                        u.getRol()));
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private ArrayList<Usuario> leerArchivo() {
        ArrayList<Usuario> lista = new ArrayList<>();
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] c = linea.split(",");
                if (c.length >= 5) {
                    lista.add(new Usuario(c[0], c[1], c[2], c[3], c[4]));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return lista;
    }
}
