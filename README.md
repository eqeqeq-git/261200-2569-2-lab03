# 261200-2569-2-lab03

## 1. เก็บข้อมูลอย่างไร
- เก็บเฉพาะข้อมูลดิบ และทุก field เป็น private
  - Character: level, hp, mana, baseRunSpeed, sword, shield (ไม่ได้สวมเป็น null)
  - Sword: baseDamage, level
  - Shield: baseDefense, level
- ไม่เก็บค่าที่คำนวณได้ (max HP, max mana, run speed, damage) เพื่อไม่ให้ข้อมูลขัดแย้งกันหลัง level up
- equipSword / equipShield เก็บ สำเนา และ getter คืนสำเนา เพื่อป้องกัน asliasing

## 2. Operation ที่จำเป็น
- Character: levelUp, maxHp, maxMana, hp, mana, isAlive, equip/unequip/levelUp ของดาบและโล่, attackDamage, takeAttack, runSpeed
- Sword: levelUp, damage, runSpeedDecrease
- Shield: levelUp, defense, runSpeedDecrease
- เปิด public เฉพาะที่ client ต้องใช้

## 3. คำนวณที่ไหน
- Sword/Shield คำนวณสูตรของตัวเอง ส่วน Character คำนวณ max HP, max mana และรวมผลอุปกรณ์ใน runSpeed() และ takeAttack()
- อุปกรณ์ไม่รู้ base run speed (r) จึงให้ Character ส่งเข้าเป็น parameter
- ถ้าสูตรเปลี่ยน แก้ที่คลาสนั้นที่เดียว