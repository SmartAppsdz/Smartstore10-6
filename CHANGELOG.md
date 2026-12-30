# SmartStore — Journal des modifications

Fichier unique regroupant toutes les versions (les plus récentes en premier).

## 10.6

- versionName: 10.6 / versionCode: 100600
- ربط بيانات المتجر (الاسم، الهاتف، العنوان) بالفواتير: تظهر في ترويسة فاتورة PDF والطباعة والمعاينة.
- مصدر واحد لبيانات المتجر والعملة (StoreProfilePrefs) مع نسخة في الذاكرة تُحمَّل عند تشغيل التطبيق.
- اللغة المختارة في الإعداد الأولي تُطبَّق على كامل التطبيق (AppLanguage) مع إعادة إنشاء النشاط.
- العملة المختارة تُطبَّق على كل الأسعار عبر money() (الرمز قبل المبلغ للدولار واليورو، وبعده للدينار).
- نص تذكير الديون لم يعد يكرر «دج» ويستعمل رمز العملة المختار.
- لم يُنفَّذ بعد: نوع النشاط (مؤجل حسب الطلب).

## 10.5

- versionName: 10.5 / versionCode: 100500
- إعادة تصميم شاشة معلومات المتجر (الخطوة 1 من 2): مؤشر تقدم، بطاقات مجمّعة (الهوية، الإعدادات، التواصل)، أيقونات، وزر موقع واضح.
- شاشة جديدة (الخطوة 2 من 2): إنشاء حساب المدير مرة واحدة (اسم المستخدم وكلمة السر مع التأكيد وإظهار/إخفاء).
- MainViewModel.completeFirstSetup: تحديث حساب المدير الافتراضي (أو إنشاؤه) بالبيانات المدخلة دون الحاجة لتسجيل دخول سابق.
- SetupGate يعرض الخطوتين عند أول تشغيل فقط.
- ملاحظة: كلمة السر تُخزَّن كرمز الدخول (PIN) بحد أدنى 6 أحرف، كما في بقية نظام المستخدمين.

## 10.4.2 (correctif)

- versionName: 10.4.2 / versionCode: 100402
- ربط شاشة إعداد المتجر بـ MainActivity عبر SetupGate: تظهر عند أول تشغيل فقط، وتُحفظ الإعدادات في SharedPreferences (smartstore_setup).
- لم تُربط بعد الإعدادات بالبيانات الداخلية للتطبيق (StoreProfile) ولا باللغة المختارة (AppLanguage)، ولم تُنقل النصوص إلى strings.xml.

## 10.4.1 (correctif)

- versionName: 10.4.1 / versionCode: 100401
- إصلاح أخطاء الترجمة (Compilation) في SetupStoreScreen.kt: إضافة استيراد rememberSaveable.
- إضافة شاشة إعداد المتجر عند أول تشغيل (ui/setup/SetupStoreScreen.kt): اسم المتجر، نوع النشاط، العملة، اللغة، هاتف المتجر، العنوان مع تحديد الموقع.
- إضافة play-services-location وصلاحيات الموقع في AndroidManifest.xml.
- لم يُربط بعد بـ MainActivity ولم تُنقل النصوص إلى strings.xml.


## SmartStore 10.3.2

- Refined bottom navigation container, elevation, borders and item sizing.
- Improved More hub grouping, spacing, icon badges and section hierarchy.
- Tuned shared theme corner radii and light-surface palette.
- No business logic, database schema, or translation catalog changes.
- Build verification remains pending in the signing-enabled GitHub Actions environment.


## SmartStore 10.3.1 — UI/UX & localization refinement

### Changes
- Kept the 10.3 visual identity and refined typography for multilingual use: Arabic uses the bundled Noto Kufi Arabic family; French and English use the native Latin sans-serif family for clearer, more natural text rendering.
- Expanded the central Arabic/French/English translation dictionary for legacy UI labels, operational screens, reports, imports, printing, stock, customers, suppliers, cash, and onboarding.
- Routed static Arabic labels in Compose `Text` elements through the shared translation helper so they follow the selected app language.
- Preserved the existing three supported locales (Arabic, French, English), RTL/LTR locale direction handling, database schema, data model, and permanent-signing configuration.
- Incremented Android version to `10.3.1` (`versionCode 100301`).

### Validation notes
- Source-level checks are performed on the edited Kotlin/XML project. A signed APK build still requires the user's existing permanent keystore and credentials; those secrets are intentionally not included in this source archive.


## SmartStore 10.3.0

- `versionName`: `10.3.0`
- `versionCode`: `100300`

### التحديثات
- ترقية شاملة لنظام الألوان والواجهات (`Theme.kt`, `UiCommon.kt`, `DashboardScreen.kt`, `LoginScreen.kt`, `MoreHubSheet.kt`, `Screens.kt`, `StockScreen.kt`, `SalesScreen.kt`).
- منحنى مبيعات ناعم Cubic Bézier لآخر 7 أيام مع خطوط إرشادية وأسماء الأيام ونقطة نهاية مضيئة.
- أيقونة تطبيق جديدة كلياً بجميع المقاسات (`mdpi` حتى `xxxhdpi`) وأيقونة تكيفية (`ic_launcher_foreground.png` + `ic_launcher_background.xml`).
- ترقية جميع الأيقونات الداخلية (157 أيقونة في 22 ملفاً) إلى نمط `Icons.Rounded` / `Icons.AutoMirrored.Rounded`.
- تحديث شارات الإصدار في `build.gradle.kts` و`LicenseManager.kt` و`LoginScreen.kt` و`MoreHubSheet.kt` إلى `10.3.0`.


## SmartStore 10.2.0

### الإصدار
- `versionName`: `10.2.0`
- `versionCode`: `100200`

### التغييرات

### ترقية UI/UX احترافية
- نظام ألوان وطبقات أعمق (`Theme.kt`): مستويات `surfaceContainer` كاملة، رموز دلالية جديدة (`elevatedSurface`, `dividerSoft`, `heroOverlay`)، زوايا وطباعة مضبوطة.
- شاشة تسجيل الدخول: خلفية متدرجة متعددة الطبقات، إضاءات محيطية، بطاقة دخول مرتفعة، حقول أوضح، شارة أمان.
- لوحة التحكم: بطاقة هيرو أعمق، بطاقات إحصائيات بأيقونات داخل دوائر، إجراءات سريعة وحالات فراغ محسّنة.
- شريط التنقل العلوي والسفلي: فواصل أنعم، مؤشر تبويب أوضح، تباين أفضل للعناصر غير النشطة.
- تحديث شارات الإصدار في شاشة الدخول وقائمة «المزيد» وUser-Agent الترخيص إلى `10.2.0`.

### ملاحظات
- لا تغيير في منطق العمل أو الصلاحيات أو قاعدة البيانات.
- اللاحقة `-trial` تبقى في بناء التجربة (`versionNameSuffix`).
- يُنصح باختبار الوضعين الفاتح والداكن بعد البناء.

### مرجع التوثيق
- `UI_UX_UPGRADE_10.2_AR.md`


## SmartStore 10.1.7

### الإصدار
- `versionName`: `10.1.7`
- `versionCode`: `100107`

### التغييرات
- نقل إدارة السنوات المالية من شاشة النسخ الاحتياطي إلى نافذة منفصلة (زر «إدارة السنوات المالية»).
- زر «انتقال إلى سنة جديدة» يطلب كلمة مرور المدير والبيانات الجديدة، ثم يتحقق من كلمة المرور قبل الانتقال إلى الجرد.
- شاشة الجرد السنوي: إدخال الكمية الفعلية لكل منتوج، وتصبح هذه الكميات الرصيد المعتمد في السنة الجديدة.
- لا يتم الإغلاق إلا بعد إدخال كمية لكل منتوج.
- يحفظ الجرد في سجل عملية الإغلاق المؤجلة، فلا تضيع الكميات إذا توقفت العملية ثم استؤنفت.

### ملاحظات التحقق
- لم يُنفذ بناء APK في بيئة إعداد هذه الحزمة. يلزم تشغيل GitHub Actions.
- يلزم اختبار الانتقال على نسخة بيانات تجريبية قبل الاستخدام الفعلي.

### كلمة التذكر لاسترجاع كلمة المرور
- عند تهيئة كلمة مرور المدير يطلب التطبيق كلمة للتذكر (8 أحرف على الأقل)، وتُحفظ بصيغة مشفرة.
- زر «حفظ كلمة التذكر» يتيح تعيينها لمن لديه كلمة مرور بدونها، بعد التحقق من كلمة المرور الحالية.
- زر «نسيت كلمة المرور؟» يطلب كلمة التذكر وكلمة مرور جديدة، ثم يعيد تعيين كلمة مرور المدير.
- تُسجَّل إعادة التعيين في سجل التدقيق.


## SmartStore 10.1.4

### الإصدار
- `versionName`: `10.1.4`
- `versionCode`: `100104`
- `applicationId`: `com.smartstore.app` (دون تغيير)
- إعدادات مفتاح التوقيع الدائم وأسماء GitHub Secrets محفوظة دون تغيير.

### إصلاحات وتدقيق
- توحيد رقم الإصدار في Gradle وواجهة الدخول والقائمة الرئيسية المصغرة وUser-Agent الخاص بخدمة الترخيص.
- ربط المرتجعات الجديدة بمعرّف سطر البيع الأصلي داخل قاعدة السنة المنفصلة.
- منع تجاوز مجموع المرتجعات لكمية سطر البيع الأصلية في المستودع القديم والمستودع المنفصل.
- منع إلغاء سطر بيع سبق أن سُجل له مرتجع، لتفادي عكس المخزون أو الدين أو النقد مرتين.
- منع إلغاء فاتورة تحتوي على مرتجع سابق؛ هذا قيد احترازي لأن بعض سجلات المرتجعات القديمة لا تحتوي على مرجع دقيق لسطر البيع الأصلي.
- تحديث توثيق الإصدار وحالة التحقق.

### ملاحظات التحقق
- لم يتم تنفيذ Gradle tests أو بناء APK في بيئة إعداد هذه الحزمة لعدم توفر Android SDK وGradle/Wrapper JAR.
- يلزم تشغيل GitHub Actions والتحقق من شهادة التوقيع ومقارنة بصمتها مع النسخة المثبتة قبل التوزيع.
- يلزم اختبار الترقية والنسخ الاحتياطي والاستعادة ومسارات المال على جهاز Android باستخدام نسخة بيانات تجريبية.


## SmartStore 10.1.3 (correctif)

### 10.1.2
(إزالة cancelDiscovery، إضافة BLUETOOTH_SCAN، مسار بديل للطباعة)

### 10.1.3
- تحديث الترقيم فقط بعد اختبار 10.1.2 على الهاتف.

### 10.1.1
(الإلغاء بسطر عكسي، والإصلاحات الأولى للترجمة)

### 10.1.2

- إلغاء البيع (cancelSale) والإلغاء الكامل للفاتورة (voidInvoice) لم يعودا يحذفان سطر البيع الأصلي.
  يُضاف سطر عكسي بكمية ومبلغ سالبين، ملاحظته "إلغاء#<id البيع>"، فيبقى السجل كاملاً والمجاميع تتعادل.
- منع إلغاء البيع نفسه مرتين (رسالة: هذا البيع ملغى مسبقاً).
- الفاتورة الملغاة تتجاهل البنود الملغاة سابقاً فلا يُعاد المخزون أو الصندوق مرتين.
- لم يتغير مخطط قاعدة البيانات (لا ترحيل جديد).

### يحتاج مراجعة لاحقاً
- شاشات التقارير وعدد العمليات وأكثر المنتجات مبيعاً تعرض السطور العكسية؛ يجب التحقق منها.
- المرتجع الجزئي (returnSaleLine) يتعامل مع الفاتورة الأصلية كما كان؛ إلغاء الفاتورة بعد مرتجع جزئي قد يعيد كامل الكمية الأصلية. يحتاج اختباراً منفصلاً.

- طباعة البلوتوث: أُزيل استدعاء cancelDiscovery الذي كان يسبب خطأ "Need BLUETOOTH_SCAN".
- شاشة الطباعة تطلب صلاحية BLUETOOTH_CONNECT أثناء التشغيل بدل الاكتفاء برسالة توجيه للإعدادات.
- إضافة BLUETOOTH_SCAN (neverForLocation) في الـ Manifest لأن النظام يطلبه لبعض مسارات الاتصال على أندرويد 12+، وتطلبه شاشة الطباعة مع BLUETOOTH_CONNECT.
- الطباعة: المسار الأساسي (SPP) محفوظ كما هو، وأُضيف مسار بديل (قناة RFCOMM 1) يُجرَّب فقط إذا فشل الأساسي. التحقق على أكثر من هاتف مطلوب قبل اعتماد الحل.

