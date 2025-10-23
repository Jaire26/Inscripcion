package Vista

import Contrato.ContratoIns

import Modelo.Estudiante
import Presentador.InsPresentador
import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R

class MainActivityIns : AppCompatActivity(), ContratoIns.Vista {
    private lateinit var presentador: InsPresentador
    private lateinit var edtlNombre: EditText
    private lateinit var edtlMatricula: EditText
    private lateinit var edtlPromedio: EditText
    private lateinit var spnOpcion: Spinner
    private lateinit var btnPago: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mainins)

        // Inicializa el presentador y los elementos del layout
        presentador = InsPresentador(this)

        edtlNombre = findViewById(R.id.edtlNombre)
        edtlMatricula = findViewById(R.id.edtlMatricula)
        edtlPromedio = findViewById(R.id.edtlPromedio)
        spnOpcion = findViewById(R.id.spnOpcion)
        btnPago = findViewById(R.id.Pago)

        val carreras = arrayOf(
            "Ing.Desarrollo y Gestion de Software", "Ing. Civil", "Ing Mecatronica", "Ing. Mecanica","Ing.Procesos Alimentarios","Lic. Gastronomia","Lic. Contaduria","Lic. Mercadotecnia"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, carreras)
        spnOpcion.adapter = adapter

        btnPago.setOnClickListener {
            presentador.envDatos(
                edtlNombre.text.toString(),
                edtlMatricula.text.toString(),
                spnOpcion.selectedItem.toString(),
                edtlPromedio.text.toString()
            )
        }
    }

    // CORREGIDO: Implementación correcta de mostrarError
    override fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_SHORT).show()
    }

    override fun irAPago(estudiante: Estudiante) {
        val intent = Intent(this, MainActivityPago::class.java).apply {
            putExtra("nombre", estudiante.nombre)
            putExtra("matricula", estudiante.matricula)
            putExtra("carrera", estudiante.carrera)
            putExtra("promedio", estudiante.promedio)
        }
        startActivity(intent)
    }
}