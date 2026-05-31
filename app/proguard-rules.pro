# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# signingConfig property in the buildTypes block.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# ExoPlayer
-keep class com.google.android.exoplayer2.** { *; }
-dontwarn com.google.android.exoplayer2.**

# Retrofit
-keep class retrofit2.** { *; }
-dontwarn retrofit2.**
-keepattributes Signature
-keepattributes Exceptions

# Gson
-keep class com.google.gson.** { *; }
-dontwarn com.google.gson.**
-keepattributes Signature

# OkHttp
-keep class okhttp3.** { *; }
-dontwarn okhttp3.**
-dontwarn javax.annotation.**
-dontwarn org.conscrypt.**

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-keepclassmembers class * {
  @androidx.room.PrimaryKey <fields>;
}

# Hilt
-keep class * extends dagger.hilt.android.lifecycle.HiltViewModel
