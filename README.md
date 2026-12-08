# Lab 3: FizzBuzz Team

โปรแกรมภาษา Java แสดงผลเลข 1–100 พัฒนาด้วย TDD และทดสอบด้วย JUnit

- หาร 3 ลงตัวอย่างเดียว แสดง Fizz
- หาร 5 ลงตัวอย่างเดียว แสดง Buzz
- หารทั้ง 3 และ 5 ลงตัว แสดง FizzBuzz
- กรณีอื่นแสดงตัวเลข

## โครงสร้าง
- AboutMyTeam: ข้อมูลสมาชิกและวิธีทำงานร่วมกัน
- Project: โค้ด Java และ JUnit tests

## สมาชิกและหน้าที่

- **นายอนันต์เอกก์ ใหญ่พงศกร (ต้า)** — พัฒนา `FizzRule` และ JUnit tests รวมถึงตั้งค่า Maven/JUnit
- **นายกานดิทัต นามสุดตา (ข้าว)** — พัฒนา `BuzzRule` และ JUnit tests รวมถึงจัดทำเอกสารทีม
- **นายปฏิภาณ มะนิลทิพย์ (ปอน)** — พัฒนา `FizzBuzz` และ JUnit tests, `Main`, การแสดงผล 1–100 และวิธีรันโปรแกรม

## สิ่งที่ต้องติดตั้ง

- JDK 21 ขึ้นไป
- Apache Maven

## Clone repository

```bash
git clone https://github.com/ZAG1A/Lab3_FizzBuzz_Team.git
cd Lab3_FizzBuzz_Team
```

## ทดสอบ

รัน JUnit tests ทั้งหมดจากโฟลเดอร์หลักของ repository:

```bash
mvn -f Project/pom.xml test
```

## คอมไพล์และรัน

```bash
mvn -f Project/pom.xml compile
java -cp Project/target/classes fizzbuzz.Main
```

ตัวอย่างผลลัพธ์ช่วงต้น:

```text
1
2
Fizz
4
Buzz
Fizz
7
...
FizzBuzz
```

โปรแกรมแสดงผลตั้งแต่ 1 ถึง 100 โดย `Main` เรียก `FizzBuzz.convert()` สำหรับแต่ละตัวเลข ตัวรวมจะตรวจ `FizzBuzzRule`, `FizzRule` และ `BuzzRule` ตามลำดับ กฎคืนข้อความเมื่อเลขตรงเงื่อนไขและคืน `null` เมื่อไม่ตรง หากไม่มีกฎใดตรงจะแสดงตัวเลขเดิม
