package es.etg.pmdm.map.ud2

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.etg.pmdm.map.ud2.Mythology.delete
import es.etg.pmdm.map.ud2.databinding.ActivityDatailsBinding

class DatailsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDatailsBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityDatailsBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(binding.root)
        val id = intent.getIntExtra(EXTRA_ID, -1)

        val myth = Mythology.search(id)

        if (myth == null) {
            finish()
            return
        }
        binding.textNameDetails.text = myth.name
        binding.textLocationDetails.text = myth.location
        binding.textTipology.text = myth.typology
        binding.textVeracityDetails.text = myth.truthfulness
        binding.textResarchedText.text =
            getString(if (myth.investigated) R.string.investigated else R.string.notInvestigated)
        binding.buttonDelete.setOnClickListener {
            confirmDelete(myth)
        }
        binding.returnBt.setOnClickListener {
            finish()
        }


    }

    private fun confirmDelete(myth: Myth) {
        AlertDialog.Builder(this)
            .setTitle(R.string.delete_myth)
            .setMessage(getString(R.string.delete_myth, myth.name))
            .setPositiveButton(R.string.delete) { _, _ ->
                Mythology.delete(myth.id)
                Toast.makeText(this, R.string.confirm_delete, Toast.LENGTH_SHORT).show()
                finish()
            }
            .setNegativeButton(R.string.cancel) { dialog, _ ->
                dialog.dismiss()
            }
            .show()
    }

    companion object {
        const val EXTRA_ID = "id_myth"
    }
}