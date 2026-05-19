package com.tutorialesprogramacionya.proyecto016;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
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
    private EditText et1, et2, et3;
    private CheckBox cb1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);
        cb1 = findViewById(R.id.cb_sd);

        // Proyecto 016: Carga automática de 'notas.txt' al iniciar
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
                // Error de lectura silencioso
            }
        }
    }

    private boolean existe(String[] archivos, String archbusca) {
        for (int f = 0; f < archivos.length; f++)
            if (archbusca.equals(archivos[f]))
                return true;
        return false;
    }

    // --- MÉTODOS DE BASE DE DATOS (Proyecto 019) ---

    public void alta(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase bd = admin.getWritableDatabase();
        String cod = et1.getText().toString();
        String descri = et2.getText().toString();
        String pre = et3.getText().toString();
        
        if (cod.isEmpty()) {
            Toast.makeText(this, "Ingrese el código", Toast.LENGTH_SHORT).show();
            bd.close();
            return;
        }

        ContentValues registro = new ContentValues();
        registro.put("codigo", cod);
        registro.put("descripcion", descri);
        registro.put("precio", pre);
        
        bd.insert("articulos", null, registro);
        bd.close();
        
        et1.setText("");
        et2.setText("");
        et3.setText("");
        Toast.makeText(this, "Se cargaron los datos del artículo", Toast.LENGTH_SHORT).show();
    }

    public void consultaporcodigo(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase bd = admin.getWritableDatabase();
        String cod = et1.getText().toString();
        
        if (cod.isEmpty()) {
            Toast.makeText(this, "Debe ingresar el código", Toast.LENGTH_SHORT).show();
            bd.close();
            return;
        }

        Cursor fila = bd.rawQuery("select descripcion,precio from articulos where codigo=" + cod, null);
        if (fila.moveToFirst()) {
            et2.setText(fila.getString(0));
            et3.setText(fila.getString(1));
        } else {
            Toast.makeText(this, "No existe un artículo con dicho código", Toast.LENGTH_SHORT).show();
        }
        bd.close();
    }

    public void consultapordescripcion(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase bd = admin.getWritableDatabase();
        String descri = et2.getText().toString();
        
        if (descri.isEmpty()) {
            Toast.makeText(this, "Debe ingresar la descripción", Toast.LENGTH_SHORT).show();
            bd.close();
            return;
        }

        Cursor fila = bd.rawQuery("select codigo,precio from articulos where descripcion='" + descri + "'", null);
        if (fila.moveToFirst()) {
            et1.setText(fila.getString(0));
            et3.setText(fila.getString(1));
        } else {
            Toast.makeText(this, "No existe un artículo con dicha descripción", Toast.LENGTH_SHORT).show();
        }
        bd.close();
    }

    public void bajaporcodigo(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase bd = admin.getWritableDatabase();
        String cod = et1.getText().toString();
        
        if (cod.isEmpty()) {
            Toast.makeText(this, "Debe ingresar el código", Toast.LENGTH_SHORT).show();
            bd.close();
            return;
        }

        int cant = bd.delete("articulos", "codigo=" + cod, null);
        bd.close();
        
        et1.setText("");
        et2.setText("");
        et3.setText("");
        if (cant == 1) {
            Toast.makeText(this, "Se borró el artículo con dicho código", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No existe un artículo con dicho código", Toast.LENGTH_SHORT).show();
        }
    }

    public void modificacion(View v) {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this, "administracion", null, 1);
        SQLiteDatabase bd = admin.getWritableDatabase();
        String cod = et1.getText().toString();
        String descri = et2.getText().toString();
        String pre = et3.getText().toString();
        
        if (cod.isEmpty()) {
            Toast.makeText(this, "Ingrese el código", Toast.LENGTH_SHORT).show();
            bd.close();
            return;
        }

        ContentValues registro = new ContentValues();
        registro.put("codigo", cod);
        registro.put("descripcion", descri);
        registro.put("precio", pre);
        
        int cant = bd.update("articulos", registro, "codigo=" + cod, null);
        bd.close();
        
        if (cant == 1) {
            Toast.makeText(this, "Se modificaron los datos", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "No existe un artículo con el código ingresado", Toast.LENGTH_SHORT).show();
        }
    }

    // --- MÉTODOS DE ARCHIVOS (Proyectos 016, 017, 018) ---

    public void grabar(View v) {
        String nomarchivo = et1.getText().toString().replace('/', '-');
        String contenido = et2.getText().toString();
        
        if (nomarchivo.isEmpty()) {
            Toast.makeText(this, "Ingrese nombre de archivo", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            if (cb1.isChecked()) {
                File file = new File(getExternalFilesDir(null), nomarchivo);
                OutputStreamWriter osw = new OutputStreamWriter(new FileOutputStream(file));
                osw.write(contenido);
                osw.flush();
                osw.close();
                Toast.makeText(this, "Grabado en SD correctamente", Toast.LENGTH_SHORT).show();
            } else {
                OutputStreamWriter archivo = new OutputStreamWriter(openFileOutput(nomarchivo, Activity.MODE_PRIVATE));
                archivo.write(contenido);
                archivo.flush();
                archivo.close();
                Toast.makeText(this, "Grabado internamente correctamente", Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            Toast.makeText(this, "Error al grabar", Toast.LENGTH_SHORT).show();
        }
    }

    public void recuperar(View v) {
        String nomarchivo = et1.getText().toString().replace('/', '-');
        if (nomarchivo.isEmpty()) return;

        try {
            if (cb1.isChecked()) {
                File file = new File(getExternalFilesDir(null), nomarchivo);
                if (file.exists()) {
                    FileInputStream fIn = new FileInputStream(file);
                    leerStream(fIn);
                } else {
                    Toast.makeText(this, "No existe en SD", Toast.LENGTH_SHORT).show();
                }
            } else {
                String[] archivos = fileList();
                if (existe(archivos, nomarchivo)) {
                    FileInputStream fIn = openFileInput(nomarchivo);
                    leerStream(fIn);
                } else {
                    Toast.makeText(this, "No existe internamente", Toast.LENGTH_SHORT).show();
                }
            }
        } catch (IOException e) {
            Toast.makeText(this, "Error al leer", Toast.LENGTH_SHORT).show();
        }
    }

    private void leerStream(FileInputStream fIn) throws IOException {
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
    }
}