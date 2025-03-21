package com.example.thaiholidaycalendar

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    private lateinit var studentInfoTextView: TextView
    private lateinit var appInfoTextView: TextView
    private lateinit var backButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        Log.d("ThaiHolidayApp", "เปิดหน้าเกี่ยวกับแอป")

        // อ้างอิงตัวแปรกับ UI elements
        studentInfoTextView = findViewById(R.id.studentInfoTextView)
        appInfoTextView = findViewById(R.id.appInfoTextView)
        backButton = findViewById(R.id.backButton)

        // แสดงข้อมูลนักศึกษา (ใส่ชื่อและรหัสนักศึกษาของคุณที่นี่)
        studentInfoTextView.text = "พัฒนาโดย\nชื่อ: นางสาวบัณฑิตา สุริยะ\nรหัสนักศึกษา: 6604101345\nวิชา 10301233 การพัฒนาซอฟต์แวร์บนอุปกรณ์เคลื่อนที่"

        // แสดงข้อมูลแอปพลิเคชัน
        appInfoTextView.text = """
            แอปพลิเคชันปฏิทินวันหยุดไทย
            
            แอปพลิเคชันนี้แสดงข้อมูลวันหยุดนักขัตฤกษ์และวันสำคัญของประเทศไทย
            คุณสามารถค้นหาวันหยุดตามปี พ.ศ. และดูรายละเอียดของวันหยุดแต่ละวันได้
            
            เวอร์ชัน 1.0
            Copyright © 2025
        """.trimIndent()

        // ตั้งค่า click listener สำหรับปุ่มกลับ
        backButton.setOnClickListener {
            Log.d("ThaiHolidayApp", "กลับสู่หน้าหลัก")
            finish()
        }
    }
}