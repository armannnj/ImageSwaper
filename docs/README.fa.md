<div align="center">

<!-- Language Switcher -->
<p>
  <strong>🌐 زبان‌ها:</strong>&nbsp;
  <a href="../README.md">🇬🇧 English</a> ·
  <a href="README.fa.md"><b>🇮🇷 فارسی</b></a> ·
  <a href="README.ar.md">🇸🇦 العربية</a> ·
  <a href="README.es.md">🇪🇸 Español</a> ·
  <a href="README.fr.md">🇫🇷 Français</a> ·
  <a href="README.de.md">🇩🇪 Deutsch</a> ·
  <a href="README.tr.md">🇹🇷 Türkçe</a>
</p>

<br />

<h1>✨ Image Swaper</h1>

<p dir="rtl">
  <strong>هزاران عکس گالری را در چند دقیقه با سوایپ پاکسازی کنید — سریع، خصوصی و ۱۰۰٪ آفلاین.</strong>
</p>

<p dir="rtl">
  یک اپلیکیشن مدرن اندروید با تم دارک مینیمال برای مرتب‌سازی و خلوت کردن گالری عکس، ساخته‌شده با <strong>Kotlin</strong>، <strong>Jetpack Compose</strong>، <strong>Material 3</strong>، <strong>Room</strong> و <strong>Coil</strong>.
</p>

<!-- Badges -->
<p>
  <a href="https://github.com/armannnj/ImageSwaper/releases/latest">
    <img src="https://img.shields.io/github/v/release/armannnj/ImageSwaper?style=for-the-badge&color=6366F1&label=Release&logo=github" alt="آخرین نسخه" />
  </a>
  <a href="https://github.com/armannnj/ImageSwaper/releases">
    <img src="https://img.shields.io/github/downloads/armannnj/ImageSwaper/total?style=for-the-badge&color=10B981&label=Downloads&logo=android" alt="تعداد دانلود" />
  </a>
  <a href="../LICENSE">
    <img src="https://img.shields.io/badge/License-MIT-F59E0B?style=for-the-badge&logo=opensourceinitiative&logoColor=white" alt="لایسنس MIT" />
  </a>
</p>

<p>
  <img src="https://img.shields.io/badge/Android-API%2026%2B-3DDC84?style=flat-square&logo=android&logoColor=white" alt="Android 8+" />
  <img src="https://img.shields.io/badge/Kotlin-2.2-7F52FF?style=flat-square&logo=kotlin&logoColor=white" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?style=flat-square&logo=jetpackcompose&logoColor=white" alt="Jetpack Compose" />
  <img src="https://img.shields.io/badge/Room-SQLite%20KSP-0EA5E9?style=flat-square&logo=sqlite&logoColor=white" alt="Room" />
  <img src="https://img.shields.io/badge/Languages-8%20%2B%20RTL-8B5CF6?style=flat-square" alt="پشتیبانی از فارسی و راست‌چین" />
  <img src="https://img.shields.io/badge/Privacy-100%25%20Offline-10B981?style=flat-square" alt="کاملا آفلاین" />
</p>

<br />

<a href="https://github.com/armannnj/ImageSwaper/releases/latest">
  <img src="https://img.shields.io/badge/دانلود_آخرین_نسخه_APK-v1.1.1-10B981?style=for-the-badge&logo=android&logoColor=white" alt="دانلود APK" />
</a>

</div>

---

<div align="center">

<img src="assets/demo.gif" width="280" alt="نحوه کار برنامه" />

</div>

<div dir="rtl">

## 🎯 نحوه کارکرد برنامه

| حرکت / دکمه | نشانگر رنگی | عملکرد |
| :--- | :---: | :--- |
| 👉 **سوایپ به راست** یا دکمه **نگه‌دار** | 🟢 سبز زمردی | عکس بدون تغییر در گالری شما باقی می‌ماند |
| 👈 **سوایپ به چپ** یا دکمه **حذف** | 🔴 مرجانی | عکس به **صف حذف امن** اضافه می‌شود (بلافاصله پاک نمی‌شود!) |
| ↩️ **دکمه برگشت (Undo)** | 🟡 کهربایی | آخرین تصمیم را با انیمیشن برگشت نرم لغو می‌کند |
| ⏹️ **پایان جلسه (End Session)** | 🟣 نیلی | بررسی را متوقف می‌کند و تمام تصمیم‌ها را برای ادامه بعدی در Room ذخیره می‌کند |
| 🗑️ **بررسی لیست حذف** | 🛡️ تایید سیستم | مشاهده تمام‌صفحه با زوم، بازیابی تکی یا گروهی، و حذف دائمی با پنجره تایید رسمی اندروید |

> [!TIP]
> **هیچ عکسی بلافاصله حذف نمی‌شود.** سوایپ به چپ فقط عکس را به «صف حذف» می‌فرستد. حذف نهایی فقط پس از تایید صریح شما و پنجره تایید سیستم اندروید انجام می‌شود.

---

## ✨ ویژگی‌های کلیدی

- 🃏 **سوایپ تمام‌صفحه فوق‌العاده روان** — انیمیشن‌های فیزیکی با شتاب سخت‌افزاری، برچسب‌های رنگی **نگه‌دار / حذف**، بازخورد لمسی (Haptic) و پیش‌بارگذاری سریع تصاویر با Coil.
- 📂 **انتخاب آلبوم‌ها و پوشه‌ها** — پاکسازی **همه عکس‌ها** یا انتخاب مستقیم **دوربین (Camera)**، **اسکرین‌شات‌ها (Screenshots)**، **دانلودها (Downloads)**، **واتساپ (WhatsApp)** و سایر پوشه‌های گوشی همراه با جستجو.
- 💾 **ذخیره و ادامه جلسات ناتمام** — ذخیره لحظه‌ای تمام تصمیم‌ها در دیتابیس Room تا هر زمان بتوانید دقیقاً از همان عکسی که رها کردید ادامه دهید.
- 🔍 **صفحه بررسی لیست حذف** — نمایش حجم قابل آزادسازی (`MB` / `GB`)، پیش‌نمایش تمام‌صفحه با زوم دو‌انگشتی، بازیابی تک‌لمسی، انتخاب چندتایی (Multi-select) و حذف دسته‌ای امن.
- 🌍 **۸ زبان زنده + راست‌چین و چپ‌چین خودکار (RTL/LTR)** — انتخاب زبان در اولین اجرای برنامه با ذخیره دائمی و امکان تغییر در هر لحظه از منوی سه‌نقطه (`⋮`) همراه با تغییر فوری چیدمان راست‌چین برای فارسی و عربی.
- ℹ️ **منوی سه‌نقطه و صفحه درباره برنامه (About)** — دسترسی سریع به تغییر زبان، اطلاعات نسخه، مخزن گیتهاب و بررسی آپدیت‌ها.
- 🔐 **پشتیبانی کامل از اندروید ۸ تا ۱۴+** — سازگار با تمام سطوح دسترسی از جمله دسترسی انتخابی عکس‌ها (Selected Photos Access) در اندروید ۱۴ و بالاتر.
- 🛡️ **۱۰۰٪ محلی و خصوصی** — بدون دسترسی اینترنت و بدون ردیابی؛ هیچ عکسی از گوشی شما خارج نمی‌شود.

---

## 📥 دانلود و نصب

> [!IMPORTANT]
> آخرین نسخه امضاشده **Release APK** را از بخش [**GitHub Releases**](https://github.com/armannnj/ImageSwaper/releases/latest) دانلود کنید.  
> چون این برنامه اوپن‌سورس خارج از گوگل‌پلی نصب می‌شود، ممکن است در نصب اول پیام Play Protect نمایش داده شود؛ روی **More details ← Install anyway** بزنید تا نصب انجام شود.

---

## 🛠️ بیلد از سورس‌کد

</div>

```bash
git clone https://github.com/armannnj/ImageSwaper.git
cd ImageSwaper

# Windows
.\gradlew.bat assembleDebug testDebugUnitTest

# macOS / Linux
./gradlew assembleDebug testDebugUnitTest
```

<div dir="rtl">

---

## 📄 لایسنس

این پروژه تحت لایسنس متن‌باز **MIT** منتشر شده است — فایل [LICENSE](../LICENSE) را ببینید.

</div>
