# دليل البناء والتجربة — Tube Beta (المرحلة 1)
> لم أشغّل أي خطوة هنا ❓. أي خطأ ينسخ نصه كاملًا وأصلحه.

## الفكرة
تدفع المشروع على GitHub، وهو يبني الـ APK على سيرفراته مجانًا. مفيش Android Studio.

## 1. مستودع GitHub
1. github.com ← **New repository** ← الاسم `tubebeta` ← **Public** ← Create.
2. افتح الصفحة الجديدة واضغط **uploading an existing file**.
3. فك الـ zip، وسحب **كل محتويات** مجلد `tubebeta-app` (بما فيه مجلد `.github`) داخل صفحة الرفع ← **Commit changes**.
   - ويندوز: لو `.github` مش ظاهر، View ← Show ← Hidden items.
   - ماك: Cmd + Shift + نقطة لإظهار الملفات المخفية.

## 2. مفتاح التوقيع (مرة واحدة، ومهم جدًا)
1. ثبّت JDK 17 من Temurin (adoptium.net).
2. افتح PowerShell أو Terminal في مجلد خارج المشروع ونفّذ:
   `keytool -genkeypair -v -keystore release.keystore -alias tubebeta -keyalg RSA -keysize 2048 -validity 10000`
3. اكتب كلمتي سر واحفظهم. **احفظ `release.keystore` وكلمتي السر في مكانين خارج GitHub.** لو ضاعوا مفيش تحديث لأي نسخة اتثبتت.

## 3. الأسرار على GitHub
حوّل الملف لنص:
- ويندوز PowerShell: `[Convert]::ToBase64String([IO.File]::ReadAllBytes("release.keystore")) | Set-Clipboard`
- ماك: `base64 -i release.keystore | pbcopy`
- لينكس: `base64 -w 0 release.keystore`

بعدها: المستودع ← Settings ← Secrets and variables ← Actions ← New repository secret، وأضف:
`TUBEBETA_KEYSTORE_BASE64` (النص) و`TUBEBETA_KEYSTORE_PASSWORD` و`TUBEBETA_KEY_ALIAS` (القيمة `tubebeta`) و`TUBEBETA_KEY_PASSWORD`.

## 4. البناء والتجربة
1. تبويب **Actions** ← **Build** ← **Run workflow**.
2. بعد ما يخلص (علامة خضراء) افتح التشغيل، ونزّل من **Artifacts** الملف `tubebeta-release-apk`.
3. فك الـ zip وانقل الـ `.apk` للموبايل (كابل أو تيليجرام).
4. على الموبايل افتحه واسمح بـ «تثبيت من مصدر غير معروف» لو طلب.
5. المتوقع: شاشة داكنة فيها «Tube Beta» وشريط تقدم جمري. غيّر لغة الموبايل للتأكد من العربي.

## لو فشل البناء
افتح التشغيل الأحمر ← الخطوة الحمراء ← انسخ آخر 30 سطر وابعتهم.
