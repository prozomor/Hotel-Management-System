package hotelmanagementsystem;
import java.util.ArrayList;

public class HotelSystem {
    private ArrayList<Room> rooms;

    public HotelSystem() {
        rooms = new ArrayList<>();
        setupRooms();
    }

    private void setupRooms() {
        rooms.add(new Room(101, "Single", 50.0));
        rooms.add(new Room(102, "Double", 90.0));
        rooms.add(new Room(103, "Suite", 150.0));
        rooms.add(new Room(104, "Single", 50.0));
    }

    public boolean reserveRoom(int roomNumber, Guest guest) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && !r.isOccupied()) {
                r.checkIn(guest);
                return true;
            }
        }
        return false;
    }
    /*
    public boolean reserveRoom(int roomNumber, Guest guest) {
    // نستخدم العداد i ليبدأ من 0 حتى نهاية حجم قائمة الغرف
    for (int i = 0; i < rooms.size(); i++) {
        
        // جلب الغرفة الموجودة في الموقع i وتخزينها في متغير مؤقت r
        Room r = rooms.get(i); 

        // نفس الشرط الذي شرحناه سابقاً
        if (r.getRoomNumber() == roomNumber && !r.isOccupied()) {
            r.checkIn(guest);
            return true;
        }
    }
    return false;
}
    */

    // تعديل: الدالة الآن تعيد النزيل الذي سجل خروجه
    public Guest checkoutRoom(int roomNumber) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNumber && r.isOccupied()) {
                Guest g = r.getCurrentGuest(); // حفظ البيانات قبل الحذف
                r.checkOut();
                return g;
            }
        }
        return null;
    }

   public String getAllRoomsStatus(boolean isArabic) {
    // استخدمنا نص فارغ بدلاً من StringBuilder
    String allStatus = ""; 

    // استخدمنا for التقليدية التي درستها
    for (int i = 0; i < rooms.size(); i++) { //تستمر الحلقة حتى تمر على جميع العناصر الموجودة في الـ  
        Room r = rooms.get(i);//   للتعامل معها، r وتخزينها مؤقتا في الكائن، i لجلب الغرف الموجودة في الموقع، get(i) نستخدم دالة 
       //     
        // تحديد كلمة "غرفة" حسب اللغة
        String roomWord;
        if (isArabic) {
            roomWord = "غرفة ";
        } else {
            roomWord = "Room ";
        }

        // تحديد حالة الغرفة (محجوزة أم متاحة) حسب اللغة
        String statusWord;
        if (r.isOccupied()) {
            if (isArabic) {
                statusWord = " [محجوزة]";
            } else {
                statusWord = " [Occupied]";
            }
        } else {
            if (isArabic) {
                statusWord = " [متاحة]";
            } else {
                statusWord = " [Available]";
            }
        }

        // بناء النص النهائي لكل غرفة ودمجه في المتغير الكبير
        // \n تعني سطر جديد
        allStatus = allStatus + roomWord + r.getRoomNumber() + statusWord + "\n";
    }

    return allStatus;
}
}