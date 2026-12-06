package es.etg.pmdm.map.ud2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import es.etg.pmdm.map.ud2.Mythology.deleteAll
import es.etg.pmdm.map.ud2.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    val adapter = MythAdapter(Mythology.myths) { myth -> openDetails(myth) }
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        binding.listMainActivity.layoutManager =
            LinearLayoutManager(this)
        binding.listMainActivity.adapter = adapter
        binding.btAddMa.setOnClickListener {
            startActivity(Intent(this, AddActivity::class.java))
        }
    }

    private fun openDetails(myth: Myth) {
        val intent = Intent(this, DatailsActivity::class.java)
        intent.putExtra(DatailsActivity.EXTRA_ID, myth.id)
        startActivity(intent)
    }


    override fun onResume() {
        super.onResume()
        updateList()

    }

    private fun updateList() {
        adapter.notifyDataSetChanged()
        binding.tvListEmpty.visibility = if (Mythology.myths.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.option_delete_all -> {
                deleteAll()
                true
            }

            R.id.option_about -> {
                showAbaout()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun showAbaout() {
        Toast.makeText(this, getString(R.string.about_message), Toast.LENGTH_LONG).show()

    }

}