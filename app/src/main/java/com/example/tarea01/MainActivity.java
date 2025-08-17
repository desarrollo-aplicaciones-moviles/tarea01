package com.example.tarea01;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private EditText inputNumero;
    private Button btnCalcular;
    private TextView txtResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        inputNumero = findViewById(R.id.inputNumero);
        btnCalcular = findViewById(R.id.btnCalcular);
        txtResultado = findViewById(R.id.txtResultado);

        btnCalcular.setOnClickListener(view -> {
            String valor = inputNumero.getText().toString().trim();

            if (valor.isEmpty()) {
                Toast.makeText(MainActivity.this,
                        "Ingrese un número", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double numero = Double.parseDouble(valor);
                if (numero < 0) {
                    Toast.makeText(MainActivity.this,"No se puede calcular la raíz cuadrada de un número negativo",Toast.LENGTH_SHORT).show();
                } else {
                    double raiz_cuadrada = Math.sqrt(numero);
                    String resultado = String.format("%.2f", raiz_cuadrada);
                    txtResultado.setText("Resultado: " + raiz_cuadrada);
                }

            } catch (NumberFormatException e) {
                Toast.makeText(MainActivity.this,
                        "Entrada inválida. Solo se permiten números",
                        Toast.LENGTH_SHORT).show();
            }
        });

    }
}