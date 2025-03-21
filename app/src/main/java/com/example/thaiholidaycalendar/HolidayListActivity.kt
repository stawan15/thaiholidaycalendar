package com.example.thaiholidaycalendar

import android.os.Bundle
import android.util.Log
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HolidayListActivity : AppCompatActivity() {

    private lateinit var holidayListView: ListView
    private lateinit var backButton: Button

    // ข้อมูลวันหยุดไทยแบบเต็ม
    private val thaiHolidaysWithDescription = listOf(
        "1 มกราคม - วันขึ้นปีใหม่: วันหยุดราชการและวันหยุดสากล",
        "6 เมษายน - วันจักรี: ระลึกถึงการสถาปนาราชวงศ์จักรี",
        "13-15 เมษายน - วันสงกรานต์: เทศกาลปีใหม่ไทย รดน้ำดำหัวผู้ใหญ่",
        "1 พฤษภาคม - วันแรงงานแห่งชาติ: วันสำคัญของแรงงานทั่วโลก",
        "4 พฤษภาคม - วันฉัตรมงคล: วันที่ระลึกการบรมราชาภิเษกของรัชกาลที่ 10",
        "13 พฤษภาคม - วันพืชมงคล: พระราชพิธีจรดพระนังคัลแรกนาขวัญ",
        "3 มิถุนายน - วันเฉลิมพระชนมพรรษาสมเด็จพระราชินี",
        "28 กรกฎาคม - วันเฉลิมพระชนมพรรษา ร.10: วันเกิดของรัชกาลที่ 10",
        "12 สิงหาคม - วันแม่แห่งชาติ: วันเกิดของสมเด็จพระนางเจ้าสิริกิติ์ฯ",
        "13 ตุลาคม - วันคล้ายวันสวรรคต ร.9: วันครบรอบการสวรรคตของรัชกาลที่ 9",
        "23 ตุลาคม - วันปิยมหาราช: วันครบรอบการสวรรคตของรัชกาลที่ 5",
        "5 ธันวาคม - วันพ่อแห่งชาติ: วันเกิดของรัชกาลที่ 9",
        "10 ธันวาคม - วันรัฐธรรมนูญ: วันที่ระลึกการประกาศใช้รัฐธรรมนูญฉบับแรก",
        "31 ธันวาคม - วันสิ้นปี: วันสุดท้ายของปีตามปฏิทินสากล"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_holiday_list)

        Log.d("ThaiHolidayApp", "เปิดหน้ารายการวันหยุด")

        // อ้างอิงตัวแปรกับ UI elements
        holidayListView = findViewById(R.id.holidayListView)
        backButton = findViewById(R.id.backButton)

        // สร้าง adapter สำหรับแสดงรายการวันหยุด
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            thaiHolidaysWithDescription
        )

        // ตั้งค่า adapter ให้กับ ListView
        holidayListView.adapter = adapter

        // ตั้งค่า click listener สำหรับรายการ
        holidayListView.setOnItemClickListener { _, _, position, _ ->
            val selectedHoliday = thaiHolidaysWithDescription[position]
            Log.d("ThaiHolidayApp", "เลือกวันหยุด: $selectedHoliday")
        }

        // ตั้งค่า click listener สำหรับปุ่มกลับ
        backButton.setOnClickListener {
            Log.d("ThaiHolidayApp", "กลับสู่หน้าหลัก")
            finish()
        }
    }
}