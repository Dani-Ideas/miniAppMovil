package com.tutorialesprogramacionya.proyecto016;

import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * MainActivity handles UI logic and coordinates data persistence tasks.
 * Refactored to use ArticleDao for DB operations and FileUtils for file logic,
 * running I/O tasks on background threads.
 */
public class MainActivity extends AppCompatActivity {
    private static final String DEFAULT_NOTES_FILE = "notas.txt";

    private EditText et1, et2, et3;
    private CheckBox cb1;
    private ArticleDao articleDao;
    
    // Executor for background tasks to keep the UI responsive
    private final ExecutorService backgroundExecutor = Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Bind Views
        et1 = findViewById(R.id.et1);
        et2 = findViewById(R.id.et2);
        et3 = findViewById(R.id.et3);
        cb1 = findViewById(R.id.cb_sd);

        // Initialize DAO
        articleDao = new ArticleDao(this);

        // Proyecto 016 logic: Async load default notes on startup
        autoLoadNotes();
    }

    private void autoLoadNotes() {
        backgroundExecutor.execute(() -> {
            String[] files = fileList();
            boolean found = false;
            for (String file : files) {
                if (DEFAULT_NOTES_FILE.equals(file)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                try (FileInputStream fIn = openFileInput(DEFAULT_NOTES_FILE)) {
                    String content = FileUtils.readStreamToString(fIn);
                    runOnUiThread(() -> {
                        et1.setText(DEFAULT_NOTES_FILE);
                        et2.setText(content);
                    });
                } catch (IOException e) {
                    // Fail silently as per requirement
                }
            }
        });
    }

    // --- DATABASE OPERATIONS (Using DAO + Background thread) ---

    public void alta(View v) {
        String code = et1.getText().toString();
        String description = et2.getText().toString();
        String price = et3.getText().toString();

        if (code.isEmpty()) {
            showToast("Ingrese el código");
            return;
        }

        backgroundExecutor.execute(() -> {
            long result = articleDao.insert(code, description, price);
            runOnUiThread(() -> {
                if (result != -1) {
                    clearInputFields();
                    showToast("Se cargaron los datos del artículo");
                } else {
                    showToast("Error al insertar el artículo");
                }
            });
        });
    }

    public void consultaporcodigo(View v) {
        String code = et1.getText().toString();
        if (code.isEmpty()) {
            showToast("Debe ingresar el código");
            return;
        }

        backgroundExecutor.execute(() -> {
            ArticleDao.Article article = articleDao.findByCode(code);
            runOnUiThread(() -> {
                if (article != null) {
                    et2.setText(article.description);
                    et3.setText(article.price);
                } else {
                    showToast("No existe un artículo con dicho código");
                }
            });
        });
    }

    public void consultapordescripcion(View v) {
        String description = et2.getText().toString();
        if (description.isEmpty()) {
            showToast("Debe ingresar la descripción");
            return;
        }

        backgroundExecutor.execute(() -> {
            ArticleDao.Article article = articleDao.findByDescription(description);
            runOnUiThread(() -> {
                if (article != null) {
                    et1.setText(article.code);
                    et3.setText(article.price);
                } else {
                    showToast("No existe un artículo con dicha descripción");
                }
            });
        });
    }

    public void bajaporcodigo(View v) {
        String code = et1.getText().toString();
        if (code.isEmpty()) {
            showToast("Debe ingresar el código");
            return;
        }

        backgroundExecutor.execute(() -> {
            int deletedCount = articleDao.deleteByCode(code);
            runOnUiThread(() -> {
                if (deletedCount == 1) {
                    clearInputFields();
                    showToast("Se borró el artículo con dicho código");
                } else {
                    showToast("No existe un artículo con dicho código");
                }
            });
        });
    }

    public void modificacion(View v) {
        String code = et1.getText().toString();
        String description = et2.getText().toString();
        String price = et3.getText().toString();

        if (code.isEmpty()) {
            showToast("Ingrese el código");
            return;
        }

        backgroundExecutor.execute(() -> {
            int updatedCount = articleDao.update(code, description, price);
            runOnUiThread(() -> {
                if (updatedCount == 1) {
                    showToast("Se modificaron los datos");
                } else {
                    showToast("No existe un artículo con el código ingresado");
                }
            });
        });
    }

    // --- FILE OPERATIONS (Using FileUtils + Background thread) ---

    public void grabar(View v) {
        String fileName = FileUtils.sanitizeFilename(et1.getText().toString());
        String content = et2.getText().toString();

        if (fileName.isEmpty()) {
            showToast("Ingrese nombre de archivo");
            return;
        }

        backgroundExecutor.execute(() -> {
            try {
                if (cb1.isChecked()) {
                    // Save to External SD Card path
                    File file = new File(getExternalFilesDir(null), fileName);
                    try (FileOutputStream fOut = new FileOutputStream(file);
                         OutputStreamWriter osw = new OutputStreamWriter(fOut)) {
                        osw.write(content);
                        osw.flush();
                    }
                    runOnUiThread(() -> showToast("Grabado en SD correctamente"));
                } else {
                    // Save to Internal Storage
                    try (FileOutputStream fOut = openFileOutput(fileName, Activity.MODE_PRIVATE);
                         OutputStreamWriter osw = new OutputStreamWriter(fOut)) {
                        osw.write(content);
                        osw.flush();
                    }
                    runOnUiThread(() -> showToast("Grabado internamente correctamente"));
                }
            } catch (IOException e) {
                runOnUiThread(() -> showToast("Error al grabar el archivo"));
            }
        });
    }

    public void recuperar(View v) {
        String fileName = FileUtils.sanitizeFilename(et1.getText().toString());
        if (fileName.isEmpty()) return;

        backgroundExecutor.execute(() -> {
            try {
                if (cb1.isChecked()) {
                    // Load from SD Card path
                    File file = new File(getExternalFilesDir(null), fileName);
                    if (file.exists()) {
                        try (FileInputStream fIn = new FileInputStream(file)) {
                            String content = FileUtils.readStreamToString(fIn);
                            runOnUiThread(() -> et2.setText(content));
                        }
                    } else {
                        runOnUiThread(() -> showToast("No existe el archivo en SD"));
                    }
                } else {
                    // Load from Internal Storage
                    String[] files = fileList();
                    boolean existsLocally = false;
                    for (String f : files) if (fileName.equals(f)) { existsLocally = true; break; }

                    if (existsLocally) {
                        try (FileInputStream fIn = openFileInput(fileName)) {
                            String content = FileUtils.readStreamToString(fIn);
                            runOnUiThread(() -> et2.setText(content));
                        }
                    } else {
                        runOnUiThread(() -> showToast("No existe el archivo internamente"));
                    }
                }
            } catch (IOException e) {
                runOnUiThread(() -> showToast("Error al leer el archivo"));
            }
        });
    }

    private void clearInputFields() {
        et1.setText("");
        et2.setText("");
        et3.setText("");
    }

    private void showToast(final String message) {
        runOnUiThread(() -> Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show());
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Prevent memory leaks by shutting down the background executor
        backgroundExecutor.shutdown();
    }
}
