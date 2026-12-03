# Rent a Partner — Android project

यह Android Studio का native Kotlin + Jetpack Compose project है।

## अभी क्या काम करता है
- Android app shell और navigation
- Ludhiana के sample partner cards
- Booking request का local flow
- 18+ age gate का basic UI
- Customer/Partner registration form का local UI
- Admin overview का local UI

## अभी production-ready नहीं है
यह APK/backend/payment का दावा नहीं करता। वास्तविक लॉन्च से पहले जरूरी:
1. Firebase/Supabase backend: accounts, profile verification, bookings, admin roles.
2. ₹499 registration के लिए Razorpay/अन्य compliant payment gateway और server-side payment verification.
3. OTP login, privacy policy, terms, consent, report/block, moderation और emergency/safety workflow.
4. Sample profiles हटाकर केवल सहमति देने वाले verified adults की profiles.
5. Admin credentials को सुरक्षित server पर रखना; ऐप में hard-code नहीं करना.

## APK build
Android Studio में इस folder को खोलें, Gradle sync करें, फिर:
Build > Build Bundle(s) / APK(s) > Build APK(s)

APK path: `app/build/outputs/apk/debug/app-debug.apk`

Package: `in.rentapartner.app`
Min Android: Android 7.0 (API 24)
