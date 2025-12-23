package cl.taller1_jasg

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.Switch
import android.widget.TextView
import cl.taller1_jasg.model.Pedido
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Esta es la "cuenta del restaurante" donde guardamos lo que pide el cliente
    private val cuentaActual = Pedido()

    // Estas son las cajas donde el usuario escribe las cantidades
    private lateinit var etCantidadPastel: EditText
    private lateinit var etCantidadCazuela: EditText

    // Este es el interruptor (switch) que activa o desactiva la propina
    private lateinit var swPropina: Switch

    // Estas son las etiquetas que muestran los precios en pantalla
    private lateinit var tvSubtotalPastel: TextView
    private lateinit var tvSubtotalCazuela: TextView
    private lateinit var tvTotalSinPropina: TextView
    private lateinit var tvMontoPropina: TextView
    private lateinit var tvTotalFinal: TextView

    // Este es el "formateador" que convierte numeros a formato de pesos chilenos ($12.000)
    private val formatter = NumberFormat.getCurrencyInstance(Locale("es", "CL"))

    // Esto se ejecuta cuando la app se abre por primera vez
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // se conectan las variables con los elementos que están en la pantalla
        inicializarVistas()

        // se activan los "detectores de cambios" para que todo se actualice solo
        configurarListeners()

        // Mostramos los valores iniciales (todo en $0)
        actualizarPantalla()
    }

    // Aquí levantamos cada variable de arriba con su elemento visual correspondiente
    private fun inicializarVistas() {
        etCantidadPastel = findViewById(R.id.etCantidadPastel)
        etCantidadCazuela = findViewById(R.id.etCantidadCazuela)
        swPropina = findViewById(R.id.swPropina)
        tvSubtotalPastel = findViewById(R.id.tvSubtotalPastel)
        tvSubtotalCazuela = findViewById(R.id.tvSubtotalCazuela)
        tvTotalSinPropina = findViewById(R.id.tvTotalSinPropina)
        tvMontoPropina = findViewById(R.id.tvMontoPropina)
        tvTotalFinal = findViewById(R.id.tvTotalFinal)
    }

    // Aquí le decimos a la app: "escucha cuando el usuario escriba algo o cambie el switch"
    private fun configurarListeners() {
        // Para la caja del pastel: cada vez que escriban algo, recalculamos todo
        etCantidadPastel.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { actualizarCuenta() }
        })

        // Para la caja de la cazuela: hacemos lo mismo
        etCantidadCazuela.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}
            override fun afterTextChanged(s: Editable?) { actualizarCuenta() }
        })

        // Para el switch de propina: cuando cambie (encender/apagar), actualizamos
        swPropina.setOnCheckedChangeListener { _, _ -> actualizarPantalla() }
    }

    // Este método hace la cuenta: multiplica, suma y actualiza los subtotales
    private fun actualizarCuenta() {
        // Limpiamos el pedido anterior para empezar de cero
        cuentaActual.limpiar()

        // Leemos lo que escribió el usuario (0 si está vacío)
        val cantPastel = etCantidadPastel.text.toString().toIntOrNull() ?: 0
        val cantCazuela = etCantidadCazuela.text.toString().toIntOrNull() ?: 0

        // Si escribió más de 0, agregamos ese platillo a la cuenta
        if (cantPastel > 0) cuentaActual.agregarPastelDeChoclo(cantPastel)
        if (cantCazuela > 0) cuentaActual.agregarCazuela(cantCazuela)

        // Mostramos los subtotales de cada platillo
        tvSubtotalPastel.text = "Subtotal: ${formatter.format(cantPastel * 12000)}"
        tvSubtotalCazuela.text = "Subtotal: ${formatter.format(cantCazuela * 10000)}"

        // Actualizamos los totales generales
        actualizarPantalla()
    }

    // Este método actualiza los 3 totales finales que están abajo
    private fun actualizarPantalla() {
        val conPropina = swPropina.isChecked  // Pregunta si el switch está activado

        // Pide los valores calculados a la clase Pedido
        val subtotal = cuentaActual.calcularSubtotal()
        val propina = if (conPropina) cuentaActual.calcularPropina() else 0
        val total = cuentaActual.calcularTotal(conPropina)

        // Muestra los valores en la pantalla con formato de dinero chileno
        tvTotalSinPropina.text = "Total: ${formatter.format(subtotal)}"
        tvMontoPropina.text = "Propina: ${formatter.format(propina)}"
        tvTotalFinal.text = "Total Final: ${formatter.format(total)}"
    }
}