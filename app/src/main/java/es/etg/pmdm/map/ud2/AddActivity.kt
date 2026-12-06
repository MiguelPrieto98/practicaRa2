package es.etg.pmdm.map.ud2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import es.etg.pmdm.map.ud2.databinding.ActivityAddBinding


class AddActivity : AppCompatActivity() {
    private lateinit var binding: ActivityAddBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        binding.buttonSavedAdd.setOnClickListener {
            save()

        }
        binding.buttonCancelAdd.setOnClickListener {
           finish()
        }


    }

    private fun save() {
        val name = binding.edNameAdd.text.toString().trim()
        val locate = binding.edLocationAdd.text.toString().trim()
        var complete = true
        if (name.isEmpty()) {
            binding.edNameAdd.error = getString(R.string.errorTitle)
            complete=false
            binding.edNameAdd.requestFocus()
            return
        }
        if (locate.isEmpty()) {
            binding.edLocationAdd.error = getString(R.string.errorLocation)
            complete=false
            binding.edLocationAdd.requestFocus()
           return
        }
        if(!complete)return
        val typology = binding.spinnerTypology.selectedItem.toString()
        val veracity = when (binding.radioGroupVeracityAdd.checkedRadioButtonId){

            R.id.rbFictionAdd ->getString(R.string.rbFiction)
            R.id.rbRhAdd ->getString(R.string.rbRealEvents)
            R.id.rbMitilogy->getString(R.string.rbMythology)

            else-> getString(R.string.rbUnexplained)
        }
        val verified = binding.verifiedAdd.isChecked
        Mythology.add(name, locate,typology,veracity,verified)
        Toast.makeText(this,R.string.mythSaved, Toast.LENGTH_SHORT).show()
        finish()
    }


}

