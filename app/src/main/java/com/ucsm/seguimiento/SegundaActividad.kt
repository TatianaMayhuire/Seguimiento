package com.ucsm.seguimiento

import android.os.Bundle
import android.util.Log
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity

class SegundaActividad : AppCompatActivity() {

    companion object {
        const val TIMER_RUNTIME = 10000  // 10 segundos en total
    }

    private var nbActivo = false
    private lateinit var nProgressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_segunda_actividad)

        // Conectamos la ProgressBar del XML con nuestra variable
        nProgressBar = findViewById(R.id.progressBar)

        // Creamos un hilo separado para no bloquear la pantalla
        val timerThread = Thread {
            nbActivo = true
            try {
                var espera1 = 0
                // Mientras esté activo y no hayan pasado 10 segundos
                while (nbActivo && espera1 < TIMER_RUNTIME) {
                    Thread.sleep(200)       // Espera 200ms
                    if (nbActivo) {
                        espera1 += 200      // Acumula el tiempo
                        actualizarProgress(espera1)
                    }
                }
            } catch (e: InterruptedException) {
                // Si el hilo es interrumpido, no hacemos nada
            } finally {
                onContinuar()  // Al terminar, llamamos este método
            }
        }
        timerThread.start()  // Iniciamos el hilo
    }

    // Este método actualiza la barra — debe ejecutarse en el hilo principal (UI)
    private fun actualizarProgress(timePassed: Int) {
        runOnUiThread {
            val progress = nProgressBar.max * timePassed / TIMER_RUNTIME
            nProgressBar.progress = progress
        }
    }

    // Este método se llama cuando la barra termina de cargar
    private fun onContinuar() {
        Log.d("mensajeFinal", "Su barra de progreso acaba de cargar")
    }

    // Cuando el usuario sale de la actividad, detenemos el hilo
    override fun onPause() {
        super.onPause()
        nbActivo = false
    }
}