package cr.ac.utn.nutristatus

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import cr.ac.utn.nutristatus.viewmodel.LocationViewModel

class LocationActivity : AppCompatActivity() {

    private val viewModel: LocationViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_location)

        val tvPrincipal = findViewById<TextView>(R.id.tvClinicPrincipal)
        val btnOpenMap = findViewById<Button>(R.id.btnOpenMap)

        val location = viewModel.loadLocation()
        if (location != null) {
            tvPrincipal.text = getString(R.string.clinic_display_format, location.name, location.address)
        }

        btnOpenMap.setOnClickListener {
            val gmmIntentUri = Uri.parse("geo:9.9281,-84.0907?q=NutriStatus+Principal+Clinic+San+Jose")
            val mapIntent = Intent(Intent.ACTION_VIEW, gmmIntentUri)
            mapIntent.setPackage("com.google.android.apps.maps")
            try {
                startActivity(mapIntent)
            } catch (ex: Exception) {
                val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://maps.google.com/?q=San+Jose+Costa+Rica"))
                startActivity(webIntent)
            }
        }
    }
}
