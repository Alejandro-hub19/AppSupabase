package ec.edu.uteq.alumnos;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.AuthFailureError;
import com.android.volley.NoConnectionError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.TimeoutError;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    private TextView tvAlumnos;
    private RequestQueue queue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        // Evita que el contenido quede debajo de la barra de estado y de navegación
        final View root = findViewById(R.id.root);
        final int pad = root.getPaddingLeft();
        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(pad + bars.left, pad + bars.top, pad + bars.right, pad + bars.bottom);
            return insets;
        });
        tvAlumnos = findViewById(R.id.tvAlumnos);
        queue = Volley.newRequestQueue(this);
        findViewById(R.id.btnActualizar).setOnClickListener(v -> cargarAlumnos());
        cargarAlumnos();
    }

    private void cargarAlumnos() {
        tvAlumnos.setText("Cargando alumnos...");
        if (BuildConfig.SUPABASE_URL.isEmpty() || BuildConfig.SUPABASE_KEY.isEmpty()) {
            tvAlumnos.setText("Falta configurar SUPABASE_URL y SUPABASE_KEY en local.properties.");
            return;
        }

        String url = BuildConfig.SUPABASE_URL + "/rest/v1/alumnos?select=*&order=id.asc";

        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET, url, null,
                response -> mostrarAlumnos(response),
                error -> tvAlumnos.setText(describirError(error))
        ) {
            @Override
            public Map<String, String> getHeaders() throws AuthFailureError {
                Map<String, String> headers = new HashMap<>();
                headers.put("apikey", BuildConfig.SUPABASE_KEY);
                headers.put("Authorization", "Bearer " + BuildConfig.SUPABASE_KEY);
                headers.put("Accept", "application/json");
                return headers;
            }
        };

        queue.add(request);
    }

    /** Procesa el arreglo JSON con JSONArray/JSONObject y lo muestra en el TextView. */
    private void mostrarAlumnos(JSONArray arreglo) {
        if (arreglo.length() == 0) {
            tvAlumnos.setText("No hay alumnos registrados.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        try {
            for (int i = 0; i < arreglo.length(); i++) {
                JSONObject alumno = arreglo.getJSONObject(i);
                sb.append("Nombre: ")
                  .append(alumno.optString("nombres")).append("\n")
                  .append("Paralelo: ").append(alumno.optString("paralelo")).append("\n")
                  .append("Correo: ").append(alumno.optString("correo")).append("\n")
                  .append("Teléfono: ").append(alumno.optString("telefono")).append("\n\n");
            }
            tvAlumnos.setText(sb.toString());
        } catch (JSONException e) {
            tvAlumnos.setText("Error al procesar el JSON recibido: " + e.getMessage());
        }
    }

    private String describirError(VolleyError error) {
        if (error instanceof NoConnectionError) {
            return "Error de conexión: verifica tu acceso a Internet.";
        }
        if (error instanceof TimeoutError) {
            return "Tiempo de espera agotado al contactar con el servidor.";
        }
        if (error.networkResponse != null) {
            String cuerpo = new String(error.networkResponse.data, StandardCharsets.UTF_8);
            return "Error de la API (HTTP " + error.networkResponse.statusCode + "):\n" + cuerpo;
        }
        return "Error inesperado: " + error.getMessage();
    }
}
