package com.tutorialesprogramacionya.proyecto016;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

public class MainActivity extends AppCompatActivity {
    private EditText et1, et2;
    private CheckBox cb1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        cb1 = findViewById(R.id.cb_sd);

        // Lógica del Proyecto 016: Verificar si existe "notas.txt" internamente al iniciar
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
                et1.setText("notas.txt");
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

    public void grabar(View v) {
        String nomarchivo = et1.getText().toString();
        if (nomarchivo.isEmpty()) {
            Toast.makeText(this, "Ingrese un nombre de archivo", Toast.LENGTH_SHORT).show();
            return;
        }
        nomarchivo = nomarchivo.replace('/', '-');
        String contenido = et2.getText().toString();

        if (cb1.isChecked()) {
            // Lógica del Proyecto 018: Grabar en Tarjeta SD (Almacenamiento Externo)
            try {
                File file = new File(getExternalFilesDir(null), nomarchivo);
                OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(file));
                osw.write(contenido);
                osw.flush();
                osw.close();
                Toast.makeText(this, "Grabado en SD correctamente", Toast.LENGTH_SHORT).show();
                et1.setText("");
                et2.setText("");
            } catch (IOException ioe) {
                Toast.makeText(this, "No se pudo grabar en SD", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Lógica del Proyecto 016/017: Grabar en Memoria Interna
            try {
                OutputStreamWriter archivo = new OutputStreamWriter(openFileOutput(
                        nomarchivo, Activity.MODE_PRIVATE));
                archivo.write(contenido);
                archivo.flush();
                archivo.close();
                Toast.makeText(this, "Grabado internamente correctamente", Toast.LENGTH_SHORT).show();
                et1.setText("");
                et2.setText("");
            } catch (IOException e) {
                Toast.makeText(this, "Error al grabar internamente", Toast.LENGTH_SHORT).show();
            }
        }
    }

    public void recuperar(View v) {
        String nomarchivo = et1.getText().toString();
        if (nomarchivo.isEmpty()) {
            Toast.makeText(this, "Ingrese el nombre a recuperar", Toast.LENGTH_SHORT).show();
            return;
        }
        nomarchivo = nomarchivo.replace('/', '-');

        if (cb1.isChecked()) {
            // Lógica del Proyecto 018: Recuperar de Tarjeta SD
            File file = new File(getExternalFilesDir(null), nomarchivo);
            if (file.exists()) {
                try {
                    FileInputStream fIn = new FileInputStream(file);
                    InputStreamReader archivo = new InputStreamReader(fIn);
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
                    Toast.makeText(this, "No se pudo leer de SD", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "No existe el archivo en SD", Toast.LENGTH_SHORT).show();
            }
        } else {
            // Lógica del Proyecto 016/017: Recuperar de Memoria Interna
            String[] archivos = fileList();
            if (existe(archivos, nomarchivo)) {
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
                    Toast.makeText(this, "Error al leer internamente", Toast.LENGTH_SHORT).show();
                }
            } else {
                Toast.makeText(this, "No hay datos grabados internamente", Toast.LENGTH_LONG).show();
                et2.setText("");
            }
        }
    }
}