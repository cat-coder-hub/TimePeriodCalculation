package edu.moh.TimePeriodCalculation

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.DialogInterface
import android.content.Intent
import android.os.Build
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.core.app.NotificationCompat
import kotlinx.android.synthetic.main.fragment_unit_convert.view.*

class UnitConvertFragment : Fragment() {


    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val view =  inflater.inflate(R.layout.fragment_unit_convert, container, false)
        view.convertTime.setOnClickListener {
            val time = view.timeIn.text.toString().toDoubleOrNull()
            val unit = view.unitIn.text.toString()

            if (unit.isBlank() || time == null){
                Toast.makeText(activity, "أدخل قيم صحيحة!", Toast.LENGTH_SHORT).show()
                view.timeIn.text.clear()
                view.unitIn.text.clear()
            }
            else if (unit != "ميلي" && unit != "ميكرو"){
                Toast.makeText(activity, "يجب إدخال ميلي أو ميكرو!", Toast.LENGTH_SHORT).show()
            }
            else{
                if (unit == "ميلي"){
                    val nTime = time * 1000
                    val builder = AlertDialog.Builder(requireContext())
                    builder.setTitle("محول وحدات الزمن")
                    builder.setMessage("قيمة الزمن $time ثانية = $nTime ميلي ثانية")
                    builder.setPositiveButton("حسنا"){_: DialogInterface, _: Int -> }

                    val dialog = builder.create()
                    dialog.show()
                }
                else{
                    val nTime = time * 1000000
                    val id = 12345
                    val cId = "Channel"

                    val imp = NotificationManager.IMPORTANCE_HIGH
                    val channel = NotificationChannel(cId, "القناة",imp)

                    val noti = NotificationCompat.Builder(requireContext(), cId)
                        .setSmallIcon(R.drawable.icon)
                        .setContentTitle("محول وحدات الزمن")
                        .setContentText("قيمة الزمن $time ثانية = $nTime مايكرو ثانية")
                        .build()

                    val notiMang = requireContext().getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                    notiMang.createNotificationChannel(channel)
                    notiMang.notify(id, noti)
                }
            }
            view.unitIn.text.clear()
            view.timeIn.text.clear()
        }
        return view
    }

}