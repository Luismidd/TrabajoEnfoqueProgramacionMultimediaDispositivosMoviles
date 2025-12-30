package com.lmdd.conversionunidades;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    RadioButton rbLongitud, rbPeso, rbTemperatura;

    Spinner spinner_longitud, spinner_peso, spinner_temperatura;

    TextView tvResultado, tvResultadoGuardado;

    EditText edText_ingresarNumero;

    CheckBox chB_conDecimales;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        tvResultado = findViewById(R.id.tv_resultado);
        tvResultadoGuardado = findViewById(R.id.tv_resultadoguardado);

        edText_ingresarNumero = findViewById(R.id.edText_ingresarNumero);

        chB_conDecimales = findViewById(R.id.chB_conDecimales);
        // Marcar el checkbox por defecto al iniciar la app
        chB_conDecimales.setChecked(true);

        spinner_longitud = findViewById(R.id.spinner_longitud);
        spinner_peso = findViewById(R.id.spinner_peso);
        spinner_temperatura = findViewById(R.id.spinner_temperatura);

        rbLongitud = findViewById(R.id.rdB_Longitud);
        rbPeso = findViewById(R.id.rdB_Peso);
        rbTemperatura = findViewById(R.id.rdB_Temperatura);

        //Hacer el grupo de radiobutton
        RadioButton[] rbs = {rbLongitud, rbPeso, rbTemperatura};

        for (RadioButton rb : rbs) {
            rb.setOnClickListener(v -> {
                for (RadioButton otherRb : rbs) {
                    otherRb.setChecked(false); // desmarca los demás
                }
                rb.setChecked(true); // marca el que se hizo clic
            });
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    //Metodo cuando se pulsa el boton calcular
    public void calcularResultado(View view) {
        String valorStr = edText_ingresarNumero.getText().toString();

        if (valorStr.isEmpty()) {
            Toast.makeText(this, getString(R.string.mensaje_error_ingresar_valor), Toast.LENGTH_SHORT).show();
            return;
        }

        double valor;
        try {
            valor = Double.parseDouble(valorStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, getString(R.string.mensaje_error_valor_numerico), Toast.LENGTH_SHORT).show();
            return;
        }
        double resultado ;
        String unidad ;

        if (rbLongitud.isChecked()) {
            int posicion = spinner_longitud.getSelectedItemPosition();
            // Según strings.xml: 0 -> "m —> Km", 1 -> "Km —> m"
            if (posicion == 0) {
                resultado = valor / 1000;
                unidad = "Km";
            } else {
                resultado = valor * 1000;
                unidad = "m";
            }
        } else if (rbPeso.isChecked()) {
            int posicion = spinner_peso.getSelectedItemPosition();
            // Según strings.xml: 0 -> "gr —> Kg", 1 -> "Kg —> gr"
            if (posicion == 0) {
                resultado = valor / 1000;
                unidad = "Kg";
            } else {
                resultado = valor * 1000;
                unidad = "gr";
            }
        } else if (rbTemperatura.isChecked()) {
            int posicion = spinner_temperatura.getSelectedItemPosition();
            // Según strings.xml: 0 -> "ºC —> F", 1 -> "F —> ºC"
            if (posicion == 0) {
                resultado = (valor * 9/5) + 32;
                unidad = "ºF";
            } else {
                resultado = (valor - 32) * 5/9;
                unidad = "ºC";
            }
        } else {
            Toast.makeText(this, getString(R.string.mensaje_error_seleccionar_conversion), Toast.LENGTH_SHORT).show();
            return;
        }

        if (chB_conDecimales.isChecked()) {
            tvResultado.setText(String.format(Locale.getDefault(), "%.2f %s", resultado, unidad));
        } else {
            tvResultado.setText(String.format(Locale.getDefault(), "%.0f %s", resultado, unidad));
        }
    }

    //Metodo cuando se pulsa el boton guardar
    public void guardarResultado(View view) {
        String resultado = tvResultado.getText().toString();
        if (resultado.isEmpty()) {
            Toast.makeText(this, getString(R.string.mensaje_error_no_hay_resultado), Toast.LENGTH_SHORT).show();
            return;
        }
        SharedPreferences prefs = getSharedPreferences("MisPreferencias", Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        editor.putString("ultimo_resultado", resultado);
        editor.apply();

        Toast.makeText(this, getString(R.string.mensaje_exito_guardar), Toast.LENGTH_SHORT).show();
    }

    //Metodo cuando se pulsa el boton mostrar
    public void mostrarResultadoGuardado(View view) {
        SharedPreferences prefs = getSharedPreferences("MisPreferencias", Context.MODE_PRIVATE);
        String guardado = prefs.getString("ultimo_resultado", getString(R.string.mensaje_error_no_hay_guardado));
        tvResultadoGuardado.setText(guardado);
    }

    //Metodo cuando se pulsa el boton limpiar
    public void borrarResultados(View view) {
        edText_ingresarNumero.setText("");
        tvResultado.setText("");
        tvResultadoGuardado.setText("");
        Toast.makeText(this, getString(R.string.mensaje_exito_limpiar), Toast.LENGTH_SHORT).show();
    }
}