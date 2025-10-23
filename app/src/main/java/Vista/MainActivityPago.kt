package Vista

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.inscripcion.R
import Contrato.ContratoPago
import Modelo.Estudiante
import Presentador.PagoPresentador


class MainActivityPago : AppCompatActivity(), ContratoPago.Vista {

    private lateinit var presentador: PagoPresentador
    private lateinit var txtNombre: TextView
    private lateinit var txtCarrera: TextView
    private lateinit var txtPromedio: TextView
    private lateinit var txtTotalPago: TextView
    private lateinit var btnRegresar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main_pago)

        // Inicializar vistas
        initViews()

        // Inicializar presentador
        presentador = PagoPresentador(this)

        // Recuperar datos del Intent
        val estudiante = obtenerDatosEstudiante()

        // Calcular pago
        presentador.calcularPago(estudiante)

        // Configurar botón regresar
        configurarBotonRegresar()
    }

    private fun initViews() {
        txtNombre = findViewById(R.id.txtNombre)
        txtCarrera = findViewById(R.id.txtCarrera)
        txtPromedio = findViewById(R.id.txtPromedio)
        txtTotalPago = findViewById(R.id.txtTotalPago)
        btnRegresar = findViewById(R.id.btnRegresar)
    }

    private fun obtenerDatosEstudiante(): Estudiante {
        val nombre = intent.getStringExtra("nombre") ?: ""
        val matricula = intent.getStringExtra("matricula") ?: ""
        val carrera = intent.getStringExtra("carrera") ?: ""
        val promedio = intent.getDoubleExtra("promedio", 0.0)

        return Estudiante(nombre, matricula, carrera, promedio)
    }

    private fun configurarBotonRegresar() {
        btnRegresar.setOnClickListener {
            finish()
        }
    }


    override fun mostrarResultado(nombre: String, carrera: String, promedio: String, pago: String
    ) {
        txtNombre.text = nombre
        txtCarrera.text = carrera
        txtPromedio.text = promedio
        txtTotalPago.text = pago
    }
}