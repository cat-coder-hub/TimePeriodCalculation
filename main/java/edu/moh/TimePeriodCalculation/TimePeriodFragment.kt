package edu.moh.TimePeriodCalculation

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import kotlinx.android.synthetic.main.custom_dialog.view.*
import kotlinx.android.synthetic.main.fragment_time_period.view.*

class TimePeriodFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view =  inflater.inflate(R.layout.fragment_time_period, container, false)

        view.calcTime.setOnClickListener {
            val builder = AlertDialog.Builder(requireContext())
            val diaView = LayoutInflater.from(requireContext()).inflate(R.layout.custom_dialog, null)
            builder.setView(diaView)
            val dialog = builder.create()
            dialog.show()

            diaView.cancel.setOnClickListener { dialog.cancel() }
            diaView.ok.setOnClickListener {
                var freq = diaView.freqIn.text.toString().toDoubleOrNull()
                if (freq == null){
                    Toast.makeText(activity, "أدخل تردد موجة مناسب!", Toast.LENGTH_SHORT).show()
                    diaView.freqIn.text.clear()
                }
                else{
                    freq = 1 / freq
                    view.timeResult.text = "%.2f".format(freq)
                    dialog.cancel()
                }
            }
        }
        return view
    }
}