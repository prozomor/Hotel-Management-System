
package hotelmanagementsystem;

import javax.swing.SwingUtilities;

public class HotelManagementSystem {

    public static void main(String[] args) {
        // تشغيل الواجهة الرسومية بطريقة آمنة برمجياً (Thread-safe)
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // إنشاء كائن من الواجهة الرسومية التي صممناها في ملف HotelGUI
                HotelGUI gui = new HotelGUI();
                
                // جعل النافذة مرئية للمستخدم
                gui.setVisible(true);
            }
        });
    }
}
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
   /* HotelSystem myHotel = new HotelSystem(); // إنشاء نظام الفندق
    
    // 1. عرض الغرف المتاحة في البداية
    myHotel.showAvailableRooms();
    
    // 2. إنشاء نزيل جديد
    Guest g1 = new Guest("Sami", "777123456", "sami@test.com");
    
    // 3. محاولة حجز الغرفة رقم 102
    myHotel.reserveRoom(102, g1);
    
    // 4. عرض الغرف المتاحة مرة أخرى للتأكد أن 102 اختفت
    myHotel.showAvailableRooms();   
        
*/        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
        
   /* Room room1 = new Room(101, "Suite", 150.0);
    
    // طباعة بيانات الغرفة
    System.out.println("Before Booking: " + room1.toString());
    
    // تغيير حالة الغرفة (محاكاة للحجز)
    room1.setOccupied(true);
    
    System.out.println("After Booking: " + room1.toString());
    
    // 1. إنشاء غرفة
    Room r1 = new Room(201, "Double", 200.0);
    
    // 2. إنشاء نزيل
    Guest g1 = new Guest("Ahmed", "0555555", "ahmed@email.com");
    
    // 3. تسكين النزيل في الغرفة
    r1.checkIn(g1);
    
    // 4. طباعة الحالة
    System.out.println(r1);
    System.out.println("Occupied by: " + g1.getName());*/
        
        
    }
    
}
