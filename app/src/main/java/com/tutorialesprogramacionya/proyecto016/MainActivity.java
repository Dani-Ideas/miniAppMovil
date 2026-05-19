package com.tutorialesprogramacionya.proyecto016;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class MainActivity extends AppCompatActivity {
    private EditText et1, et2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);

        // Comportamiento del Problema 1: 
        // Al iniciar, verifica si existe "notas.txt" y lo carga automáticamente.
        String[] archivos = fileList();
        if (existe(archivos, "notas.txt")) {
            try {
                InputStreamReader archivo = new InputStreamReader(openFileInput("notas.txt"));
                BufferedReader br = new BufferedReader(archivo);
                String linea = br.readLine();
                StringBuilder todo = new StringBuilder();
                while (linea != null) {
                    todo.append(linea).append("\n");
                    linea = br.readLine();
                }
                br.close();
                archivo.close();
                et1.setText("notas.txt"); // Muestra el nombre del archivo cargado
                et2.setText(todo.toString());
            } catch (IOException e) {
            }
        }
    }

    private boolean existe(String[] archivos, String archbusca) {
        for (int f = 0; f < archivos.length; f++)
            if (archbusca.equals(archivos[f]))
                return true;
        return false;
    }

    // Comportamiento del Problema 2: Grabar con nombre personalizado
    public void grabar(View v) {
        String nomarchivo = et1.getText().toString();
        if (nomarchivo.isEmpty()) {
            Toast.makeText(this, "Ingrese un nombre de archivo o fecha", Toast.LENGTH_SHORT).show();
            return;
        }
        nomarchivo = nomarchivo.replace('/', '-');
        try {
            OutputStreamWriter archivo = new OutputStreamWriter(openFileOutput(
                    nomarchivo, Activity.MODE_PRIVATE));
            archivo.write(et2.getText().toString());
            archivo.flush();
            archivo.close();
        } catch (IOException e) {
            Toast.makeText(this, "Error al grabar", Toast.LENGTH_SHORT).show();
        }
        Toast.makeText(this, "Los datos fueron grabados", Toast.LENGTH_SHORT).show();
        et1.setText("");
        et2.setText("");
    }

    // Comportamiento del Problema 2: Recuperar con nombre personalizado
    public void recuperar(View v) {
        String nomarchivo = et1.getText().toString();
        if (nomarchivo.isEmpty()) {
            Toast.makeText(this, "Ingrese el nombre a recuperar", Toast.LENGTH_SHORT).show();
            return;
        }
        nomarchivo = nomarchivo.replace('/', '-');
        boolean enco = false;
        String[] archivos = fileList();
        for (int f = 0; f < archivos.length; f++)
            if (nomarchivo.equals(archivos[f]))
                enco = true;

        if (enco) {
            try {
                InputStreamReader archivo = new InputStreamReader(openFileInput(nomarchivo));
                BufferedReader br = new BufferedReader(archivo);
                String linea = br.readLine();
                StringBuilder todo = new StringBuilder();
                while (linea != null) {
                    todo.append(linea).append("\n");
                    linea = br.readLine();
                }
                br.close();
                archivo.close();
                et2.setText(todo.toString());
            } catch (IOException e) {
                Toast.makeText(this, "Error al leer el archivo", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "No hay datos grabados para dicho nombre/fecha", Toast.LENGTH_LONG).show();
            et2.setText("");
        }
    }
}