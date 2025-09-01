package com.example.calculadora;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText edtCaja1, edtCaja2;
    TextView txtResultado;
    AppCompatButton btnCalcular;
    Spinner spnOperacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edtCaja1 = findViewById(R.id.edtCaja1);
        edtCaja2 = findViewById(R.id.edtCaja2);
        txtResultado = findViewById(R.id.txtResultado);
        btnCalcular = findViewById(R.id.btnCalcular);
        spnOperacion = findViewById(R.id.spnOperacion);

        btnCalcular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String val1 = edtCaja1.getText().toString();
                String val2 = edtCaja2.getText().toString();

                if(val1.isEmpty() || val2.isEmpty()){
                    Toast.makeText(MainActivity.this, "Por favor digita todos los campos", Toast.LENGTH_LONG).show();
                }

                String op = spnOperacion.getSelectedItem().toString();
                double resultado;
                double a = Double.parseDouble(val1);
                double b = Double.parseDouble(val2);
                switch (op) {
                    case "+":
                        resultado = a+b;
                        break;
                    case "-":
                        resultado = a-b;
                        break;
                    case "×":
                        resultado = a * b;
                        break;
                    case "÷":
                        if (b == 0) {
                            Toast.makeText(MainActivity.this, "No se puede dividir por 0", Toast.LENGTH_LONG).show();
                            txtResultado.setText("∞");
                            return;
                        }
                        resultado = a / b;
                        break;
                    default:
                        Toast.makeText(MainActivity.this, "Operación no soportada", Toast.LENGTH_LONG).show();
                        return;
                }
                txtResultado.setText(String.valueOf(resultado));
            }
        });

    }
}