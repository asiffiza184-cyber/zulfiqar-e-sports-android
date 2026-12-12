# ZULFIQAR E SPORTS — Release R8 / ProGuard rules
# Keep only what is required for correctness. Prefer narrow rules.

# Room
-keep class * extends androidx.room.RoomDatabase
-dontwarn androidx.room.paging.**

# WorkManager
-keep class * extends androidx.work.Worker
-keep class * extends androidx.work.ListenableWorker
-keep class * extends androidx.work.CoroutineWorker

# Compose (usually handled by the compiler, but keep safe)
-dontwarn androidx.compose.**

# Kotlin serialization / reflection if any
-keepclassmembers class ** {
    @kotlin.Metadata *;
}

# Preserve line numbers for crash reports (mapping file is private)
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
