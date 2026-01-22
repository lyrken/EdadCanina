package com.example.edadcanina; // <--- Paquete actualizado

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Toast;
// Importamos la clase de enlace (Binding) generada automáticamente con el nuevo paquete
import com.example.edadcanina.databinding.ActivityMainBinding;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 1. Configurar el Binding
        ActivityMainBinding binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Log.d("MainActivity", "ActivityCreate");

        // 2. Evento Click del Botón
        binding.buttoncal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtener el texto de la caja de edad
                String age = binding.ageEdit.getText().toString();

                if (!age.isEmpty()) {
                    // 3. Realizar el cálculo
                    int ageInt = Integer.parseInt(age);
                    int result = ageInt * 7;

                    // 4. Mostrar el resultado
                    String resultString = "Si fueras perro, tu edad sería " + result + " años";
                    binding.resultText.setText(resultString);
                } else {
                    // 5. Manejo de error
                    Log.d("MainActivity", "el campo edad está vacío");
                    Toast.makeText(MainActivity.this, "Debes insertar una edad", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}