# SQB - Task

### Proyekt dan foydalanish uchun tavsiyalar.

#### Proyektda ishlatilgan texnologiyalar haqida qisqacha ma'lumot:
<p>Proyekt Spring-boot WS bilan ko'tarilgan. Ma'lumotlar almashish SOAP pattern bilan amalga oshiriladi</p>
<p>Vazifaga biriktirilgan xsd filega ko'ra
<code>jaxb2-maven-plugin</code> dan foydalangan holda xsd filega moslashtirib classlar yaratib olingan</p>
bular:

* [Quyidagi manzilda joylashgan](src/main/java/com/provider/uws)
bu classlardagi ma'lumotlarni moslashtirish va strukturaga birlashtirish uchun
* [dto package ichiga ko'chirib o'tqazilgan va fieldlar proyektga moslashtirilgan](src/main/java/uz/sqb/sqb_test/dto).

dto sifatida kirib keluvchi requestlarning ba'zi fieldlaridagi qiymatlar 
* [Custom annotatsiyalar](src/main/java/uz/sqb/sqb_test/validation) yoki <code>spring-boot-starter-validation</code> yordamida tekshirilgan.
<p>Database bilan ishlash va unga ma'lumotlarni saqlash, o'chirish, olish uchun PostgreSQL dan foydalanilgan. PostgreSQL bilan 
ulanish uchun DataJPAdan foydalanilgan. Proyektda sodir etilgan exceptionlarni/eventlarni saqlash uchun loglar filega yoziladigan qilib
configuratsiya qilingan(Sl4g). Databaseda proyekt run bo'lgan paytda zarur initial ma'lumotlar kerak bo'lgani uchun migrationdan foydalanilgan
<code>liquibase</code>. </p> 

### Proyektni run qilish uchun e'tibor berilishi kerak bo'lgan configuratsiyalar
- Docker Desktop ni run qiling
- Terminalda `docker compose up -d` buyrug`ini bering. Va database yaratilishini kuting.
- Proyekt 5566 portda run bo'ladi. Bu band emasligiga ishonch hosil qiling
- <code>application.yml</code> fileda barcha configuratsiyalar ko`rsatilgan.
- Proyektni test qilish uchun SOAP-UI dan foydalanish tavsiya etiladi.
- Local Computerda run qilingan proyekt http://localhost:5566/ws/ProviderWebService.wsdl ni generatsiya qiladi. Har bir
Endpoint ichidagi methodlarni test qilib olish mumkin bo'ladi.


