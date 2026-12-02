package es.etg.pmdm.map.ud2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import es.etg.pmdm.map.ud2.databinding.ActivityAddBinding


class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.buttonGuardar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))

        }
        binding.buttonCancelar.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }


    }

    private fun save() {
        val name = binding.edNombre.text.toString().trim()
        val locate = binding.edUbicacionFormulario.text.toString().trim()
        if (name.isEmpty()) {
            binding.edNombre.error = getString(R.string.txErrorTitle)
            binding.edNombre.requestFocus()
            return
        }
        if (locate.isEmpty()) {
            binding.edNombre.error = getString(R.string.txErrorTitle)
            binding.edNombre.requestFocus()
            return
        }
        val typology = binding.spinnerTipologia.selectedItem.toString()
        val veracity = when (binding.radioGroupVeracidad.checkedRadioButtonId){

            R.id.rbFiccion ->getString(R.string.rbFiccion)
            R.id.rbHechos ->getString(R.string.rbHechos)
            R.id.rbMitilogy->getString(R.string.rbMitologia)

            else-> getString(R.string.rbSinexp)
        }
        val verified = binding.verificadoFormulario.isChecked
        Mitologia.add(name, locate,typology,veracity,verified)
        Toast.makeText(this,R.string.mito_guardado, Toast.LENGTH_SHORT).show()
        finish()
    }
}

