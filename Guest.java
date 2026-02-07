package hotelmanagementsystem;

public class Guest {
    // 1. الخصائص الشخصية للنزيل
    private String name;
    private String contactNumber;
    private String email;
    private String idNumber;       // رقم البطاقة
    private String passportNumber; // رقم الجواز

    // 2. دالة البناء لإنشاء النزيل ببياناته كاملة
    public Guest(String name, String contactNumber, String email, String idNumber, String passportNumber) {
        this.name = name;
        this.contactNumber = contactNumber;
        this.email = email;
        this.idNumber = idNumber;
        this.passportNumber = passportNumber;
    }

    // 3. دوال الجلب (Getters) - ضرورية جداً لكتابة البيانات في ملف الـ txt
    public String getName() { return name; }
    
    public String getContactNumber() { return contactNumber; }
    
    public String getIdNumber() { return idNumber; }
    
    public String getPassportNumber() { return passportNumber; }

    // 4. تنسيق عرض بيانات النزيل كنص واحد
    @Override
    public String toString() {
        // تعريف متغير لتخزين نوع الهوية التي سنختارها
        String identity;

        // التحقق من الشرط: هل حقل رقم البطاقة ليس فارغاً؟
        if (idNumber != null && !idNumber.isEmpty()) {
            identity = "ID: " + idNumber;
        } else {
            // إذا كان فارغاً، نستخدم رقم الجواز كبديل
            identity = "Passport: " + passportNumber;
        }

        // إرجاع النص النهائي المنسق
        return "Name: " + name + " | Phone: " + contactNumber + " | " + identity;
    }
}