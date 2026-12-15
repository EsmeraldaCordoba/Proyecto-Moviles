package cr.ac.utn.nutristatus

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import cr.ac.utn.nutristatus.data.local.database.NutriStatusDatabase
import cr.ac.utn.nutristatus.data.repository.RoomAppointmentRepository
import cr.ac.utn.nutristatus.domain.model.Appointment
import cr.ac.utn.nutristatus.domain.model.AppointmentStatus
import cr.ac.utn.nutristatus.util.DateFormatterUtil
import cr.ac.utn.nutristatus.viewmodel.AppointmentViewModel
import java.util.Calendar
import java.util.Date

class AppointmentActivity : AppCompatActivity() {

    private val viewModel: AppointmentViewModel by viewModels {
        val database = NutriStatusDatabase.getDatabase(application)
        val repository = RoomAppointmentRepository(database.appointmentDao())
        AppointmentViewModel.Factory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_appointment)

        val tvTitle = findViewById<TextView>(R.id.tvAppointmentTitle)
        val spinnerSpecialty = findViewById<Spinner>(R.id.spinnerSpecialty)
        val spinnerDoctor = findViewById<Spinner>(R.id.spinnerDoctor)
        val spinnerTime = findViewById<Spinner>(R.id.spinnerTime)
        val etDate = findViewById<EditText>(R.id.etDate)
        val etReason = findViewById<EditText>(R.id.etReason)
        val btnSave = findViewById<Button>(R.id.btnSaveAppointment)

        etDate.isFocusable = false
        etDate.isClickable = true
        etDate.setOnClickListener {
            showDatePicker(etDate)
        }
        etDate.setOnFocusChangeListener { _, hasFocus ->
            if (hasFocus) {
                showDatePicker(etDate)
            }
        }

        val specialties = resources.getStringArray(R.array.specialties_array)
        val doctors = resources.getStringArray(R.array.doctors_array)

        spinnerSpecialty.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, specialties)
        spinnerDoctor.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, doctors)

        spinnerDoctor.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: AdapterView<*>?, view: View?, position: Int, id: Long) {
                val timesResId = getTimesArrayResource(position)
                val times = resources.getStringArray(timesResId)
                spinnerTime.adapter = ArrayAdapter(this@AppointmentActivity, android.R.layout.simple_spinner_dropdown_item, times)
            }
            override fun onNothingSelected(parent: AdapterView<*>?) {}
        }

        val appointmentId = intent.getStringExtra("EXTRA_APPOINTMENT_ID")
        val existingDoctor = intent.getStringExtra("EXTRA_DOCTOR_NAME")
        val existingDepartment = intent.getStringExtra("EXTRA_DEPARTMENT")
        val existingReason = intent.getStringExtra("EXTRA_REASON")
        val existingDateMillis = intent.getLongExtra("EXTRA_DATE", -1L)

        if (appointmentId != null) {
            tvTitle?.text = getString(R.string.title_edit_appointment)
            btnSave.text = getString(R.string.btn_update_appointment)

            if (existingDoctor != null) {
                val docIndex = doctors.indexOf(existingDoctor)
                if (docIndex >= 0) {
                    spinnerDoctor.setSelection(docIndex)
                    val timesResId = getTimesArrayResource(docIndex)
                    val times = resources.getStringArray(timesResId)
                    spinnerTime.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, times)
                }
            }
            if (existingDepartment != null) {
                val specIndex = specialties.indexOf(existingDepartment)
                if (specIndex >= 0) spinnerSpecialty.setSelection(specIndex)
            }
            if (!existingReason.isNullOrEmpty()) {
                etReason.setText(existingReason)
            }
            if (existingDateMillis > 0) {
                val existingDate = Date(existingDateMillis)
                etDate.setText(DateFormatterUtil.formatToDisplayDate(existingDate))
                val timeStr = DateFormatterUtil.formatToDisplayTime(existingDate)
                val docIndex = if (existingDoctor != null) doctors.indexOf(existingDoctor).coerceAtLeast(0) else 0
                val currentTimes = resources.getStringArray(getTimesArrayResource(docIndex))
                val timeIndex = currentTimes.indexOf(timeStr)
                if (timeIndex >= 0) {
                    spinnerTime.setSelection(timeIndex)
                }
            }
        } else {
            val now = Date()
            etDate.setText(DateFormatterUtil.formatToDisplayDate(now))
        }

        btnSave.setOnClickListener {
            val doctor = spinnerDoctor.selectedItem?.toString() ?: doctors.firstOrNull() ?: "Dr. Juan Pérez"
            val specialty = spinnerSpecialty.selectedItem?.toString() ?: specialties.firstOrNull() ?: "Nutrición"
            val dateStr = etDate.text.toString().trim()
            val timeStr = spinnerTime.selectedItem?.toString() ?: "09:00 AM"
            val reason = etReason.text.toString().trim()

            val appointmentDate = DateFormatterUtil.parseDateTime(dateStr, timeStr)

            val appointment = Appointment(
                id = appointmentId ?: System.currentTimeMillis().toString(),
                patientId = getString(R.string.default_patient_id),
                doctorName = doctor,
                department = specialty,
                date = appointmentDate,
                clinicName = getString(R.string.clinic_principal),
                status = AppointmentStatus.CONFIRMED,
                reason = reason
            )

            if (appointmentId != null) {
                viewModel.updateAppointment(appointment) {
                    Toast.makeText(this, getString(R.string.toast_appointment_updated), Toast.LENGTH_SHORT).show()
                    finish()
                }
            } else {
                viewModel.scheduleAppointment(appointment) {
                    Toast.makeText(this, getString(R.string.toast_appointment_saved), Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }
    }

    private fun getTimesArrayResource(position: Int): Int {
        return when (position) {
            0 -> R.array.doctor_1_times
            1 -> R.array.doctor_2_times
            else -> R.array.doctor_3_times
        }
    }

    private fun showDatePicker(etDate: EditText) {
        val calendar = Calendar.getInstance()
        val year = calendar.get(Calendar.YEAR)
        val month = calendar.get(Calendar.MONTH)
        val day = calendar.get(Calendar.DAY_OF_MONTH)

        DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
            val selectedCalendar = Calendar.getInstance().apply {
                set(selectedYear, selectedMonth, selectedDay)
            }
            etDate.setText(DateFormatterUtil.formatToDisplayDate(selectedCalendar.time))
        }, year, month, day).show()
    }
}
