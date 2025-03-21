package com.example.thaiholidaycalendar

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Calendar

class MainActivity : AppCompatActivity() {

    // ประกาศตัวแปร
    private lateinit var yearEditText: EditText
    private lateinit var searchButton: Button
    private lateinit var holidayButton: Button
    private lateinit var aboutButton: Button
    private lateinit var exitButton: Button
    private lateinit var resultTextView: TextView

    // ข้อมูลวันหยุดไทย
    private val thaiHolidays = mapOf(
        "1/1" to "วันขึ้นปีใหม่",
        "6/4" to "วันจักรี",
        "13/4" to "วันสงกรานต์",
        "14/4" to "วันสงกรานต์",
        "15/4" to "วันสงกรานต์",
        "1/5" to "วันแรงงานแห่งชาติ",
        "4/5" to "วันฉัตรมงคล",
        "13/5" to "วันพืชมงคล",
        "3/6" to "วันเฉลิมพระชนมพรรษาสมเด็จพระราชินี",
        "28/7" to "วันเฉลิมพระชนมพรรษา ร.10",
        "12/8" to "วันแม่แห่งชาติ",
        "13/10" to "วันคล้ายวันสวรรคต ร.9",
        "23/10" to "วันปิยมหาราช",
        "5/12" to "วันพ่อแห่งชาติ",
        "10/12" to "วันรัฐธรรมนูญ",
        "31/12" to "วันสิ้นปี"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // เริ่มต้น Log
        Log.d("ThaiHolidayApp", "แอปพลิเคชันเริ่มต้นทำงาน")

        // อ้างอิงตัวแปรกับ UI elements
        yearEditText = findViewById(R.id.yearEditText)
        searchButton = findViewById(R.id.searchButton)
        holidayButton = findViewById(R.id.holidayButton)
        aboutButton = findViewById(R.id.aboutButton)
        exitButton = findViewById(R.id.exitButton)
        resultTextView = findViewById(R.id.resultTextView)

        // ตั้งค่าปีปัจจุบันเป็นค่าเริ่มต้น
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        yearEditText.setText(currentYear.toString())

        // ตั้งค่า click listener สำหรับปุ่มค้นหา
        searchButton.setOnClickListener {
            searchHolidays()
        }

        // ตั้งค่า click listener สำหรับปุ่มรายการวันหยุด
        holidayButton.setOnClickListener {
            val intent = Intent(this, HolidayListActivity::class.java)
            startActivity(intent)
        }

        // ตั้งค่า click listener สำหรับปุ่มเกี่ยวกับ
        aboutButton.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java)
            startActivity(intent)
        }

        // ตั้งค่า click listener สำหรับปุ่มออก
        exitButton.setOnClickListener {
            Log.d("ThaiHolidayApp", "ผู้ใช้กดปุ่มออกจากแอป")
            finishAffinity()
        }
    }

    private fun searchHolidays() {
        val yearText = yearEditText.text.toString()

        // ตรวจสอบว่าปีถูกระบุหรือไม่
        if (yearText.isEmpty()) {
            Toast.makeText(this, "กรุณาระบุปี พ.ศ.", Toast.LENGTH_SHORT).show()
            return
        }

        // แปลงปีเป็นตัวเลข
        val year: Int = try {
            yearText.toInt()
        } catch (e: NumberFormatException) {
            Toast.makeText(this, "กรุณาระบุปีที่ถูกต้อง", Toast.LENGTH_SHORT).show()
            return
        }

        // ตรวจสอบช่วงของปีที่ถูกต้อง
        if (year < 2500 || year > 2600) {
            Toast.makeText(this, "กรุณาระบุปีระหว่าง 2500-2600", Toast.LENGTH_SHORT).show()
            return
        }

        // ประมวลผลวันหยุด
        val holidayText = StringBuilder()
        holidayText.append("วันหยุดประจำปี พ.ศ. $year:\n\n")

        // วนซ้ำผ่านรายการวันหยุด
        for ((dateKey, holidayName) in thaiHolidays) {
            val (month, day) = dateKey.split("/").map { it.toInt() }
            holidayText.append("$day/$month/$year: $holidayName\n")
        }

        Log.d("ThaiHolidayApp", "ค้นหาวันหยุดสำหรับปี พ.ศ. $year")

        // แสดงผลลัพธ์
        resultTextView.text = holidayText.toString()
    }
}