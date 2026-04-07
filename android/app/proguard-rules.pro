# Game-specific ProGuard rules
# Keep obfuscated game classes (single-letter names from J2ME decompile)
-keep class game.** { *; }
-keep class rpg.** { *; }
-keep class javax.microedition.** { *; }
