# شبیه‌سازی پروتکل ARP در شبکه

این پروژه یک شبیه‌ساز ساده شبکه است که نحوه عملکرد پروتکل ARP (Address Resolution Protocol) را در یک توپولوژی خطی نشان می‌دهد.
در فایل [Problem.pdf](docs/Problem.pdf) موجود در پوشه `docs` جزئیات مسئله بیان شده است.

![alt text](docs/screenshot.jpg)

## پیش‌نیازها

- **Java Development Kit (JDK)** نسخه 8 یا بالاتر
- یک ترمینال یا Command Prompt

### بررسی نصب Java

```bash
java -version
```
اگر Java نصب نیست، از [سایت Oracle](https://www.oracle.com/java/technologies/downloads/) یا OpenJDK دانلود کنید.
در شرایط اینترنت ملی یا در صورت عدم دسترسی به سایت اصلی، میتوانید `Java SE Development Kit` را از [soft98.ir](https://soft98.ir/software/692-sun-java-se-runtime-environment.html) دانلود کنید

## نحوه اجرا

پس از دانلود پروژه، وارد پوشه src شوید و در ترمینال کد های زیر را اجرا کنید:
```bash
cd src
javac *.java # کامپایل کردن
java NetworkSimulator #اجرای برنامه
```

## خروجی برنامه

```bash
=== Starting Secure Communication ===
Path:
Source -> Router1 -> Router2 -> Router3 -> Destination

Source wants to send packet to Router1
  [ARP] Source broadcasts: Who has 192.168.1.2?
  [ARP] Router1 replies: AA:AA:AA:AA:AA:02

Router1 wants to send packet to Router2
  [ARP] Router1 broadcasts: Who has 192.168.1.3?
  [ARP] Router2 replies: AA:AA:AA:AA:AA:03

Router2 wants to send packet to Router3
  [ARP] Router2 broadcasts: Who has 192.168.1.4?
  [ARP] Router3 replies: AA:AA:AA:AA:AA:04

Router3 wants to send packet to Destination
  [ARP] Router3 broadcasts: Who has 192.168.1.5?
  [ARP] Destination replies: AA:AA:AA:AA:AA:05

=== Communication Established ===
Total ARP executions: 4
```
## ساختار کد

### فایل `NetworkNode.java`

کلاس اصلی که یک گره شبکه را نمایش می‌دهد:
- **آدرس IP و MAC**
- **کش ARP**: ذخیره نگاشت IP به MAC
- **لیست همسایگان**: گره‌های مجاور
- **متدهای ARP**: `arpRequest()` و `arpReply()`

### فایل `NetworkSimulator.java`

کلاس شبیه‌ساز که شامل:
- **ساخت توپولوژی شبکه**
- **الگوریتم BFS** برای یافتن مسیر
- **شبیه‌سازی ارسال بسته** با اجرای ARP در هر hop
- **شمارش تعداد اجرای ARP**

## توپولوژی شبکه
![alt text](docs/topology.png)
```text
Source → R1 → R2 → R3 → Destination
```

- **Source**: گره مبدا (192.168.1.1)
- **R1**: مسیریاب اول (192.168.1.2)
- **R2**: مسیریاب دوم (192.168.1.3)
- **R3**: مسیریاب سوم (192.168.1.4)
- **Destination**: گره مقصد (192.168.1.5)

## هدف پروژه

محاسبه **حداقل تعداد اجرای پروتکل ARP** برای ارسال یک بسته از مبدا به مقصد، با فرض اینکه:
- جداول مسیریابی همگرا شده‌اند
- کش ARP همه گره‌ها خالی است

## نتیجه
در این توپولوژی خطی با 5 گره، برای ارسال یک بسته از مبدا به مقصد:
- **4 hop** وجود دارد
- **4 بار ARP** اجرا می‌شود (یک بار برای هر hop)

## توسعه  دهنده
- مهدی عسکرپور
- کارشناسی کامپیوتر - نرم افزار
- پروژه درس امنیت اطلاعات
- بهار 1405
