package com.medq.app.ui.screens.auth;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getImageRes", "()I", "getTitlePrefix", "()Ljava/lang/String;", "getTitleHighlight", "getTitleSuffix", "getDescription", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public final class OnboardingSlideData {
   private final int imageRes;
   @NotNull
   private final String titlePrefix;
   @NotNull
   private final String titleHighlight;
   @NotNull
   private final String titleSuffix;
   @NotNull
   private final String description;
   public static final int $stable;

   public OnboardingSlideData(int imageRes, @NotNull String titlePrefix, @NotNull String titleHighlight, @NotNull String titleSuffix, @NotNull String description) {
      Intrinsics.checkNotNullParameter(titlePrefix, "titlePrefix");
      Intrinsics.checkNotNullParameter(titleHighlight, "titleHighlight");
      Intrinsics.checkNotNullParameter(titleSuffix, "titleSuffix");
      Intrinsics.checkNotNullParameter(description, "description");
      super();
      this.imageRes = imageRes;
      this.titlePrefix = titlePrefix;
      this.titleHighlight = titleHighlight;
      this.titleSuffix = titleSuffix;
      this.description = description;
   }

   // $FF: synthetic method
   public OnboardingSlideData(int var1, String var2, String var3, String var4, String var5, int var6, DefaultConstructorMarker var7) {
      if ((var6 & 8) != 0) {
         var4 = "";
      }

      this(var1, var2, var3, var4, var5);
   }

   public final int getImageRes() {
      return this.imageRes;
   }

   @NotNull
   public final String getTitlePrefix() {
      return this.titlePrefix;
   }

   @NotNull
   public final String getTitleHighlight() {
      return this.titleHighlight;
   }

   @NotNull
   public final String getTitleSuffix() {
      return this.titleSuffix;
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   public final int component1() {
      return this.imageRes;
   }

   @NotNull
   public final String component2() {
      return this.titlePrefix;
   }

   @NotNull
   public final String component3() {
      return this.titleHighlight;
   }

   @NotNull
   public final String component4() {
      return this.titleSuffix;
   }

   @NotNull
   public final String component5() {
      return this.description;
   }

   @NotNull
   public final OnboardingSlideData copy(int imageRes, @NotNull String titlePrefix, @NotNull String titleHighlight, @NotNull String titleSuffix, @NotNull String description) {
      Intrinsics.checkNotNullParameter(titlePrefix, "titlePrefix");
      Intrinsics.checkNotNullParameter(titleHighlight, "titleHighlight");
      Intrinsics.checkNotNullParameter(titleSuffix, "titleSuffix");
      Intrinsics.checkNotNullParameter(description, "description");
      return new OnboardingSlideData(imageRes, titlePrefix, titleHighlight, titleSuffix, description);
   }

   // $FF: synthetic method
   public static OnboardingSlideData copy$default(OnboardingSlideData var0, int var1, String var2, String var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.imageRes;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.titlePrefix;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.titleHighlight;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.titleSuffix;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.description;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   @NotNull
   public String toString() {
      return "OnboardingSlideData(imageRes=" + this.imageRes + ", titlePrefix=" + this.titlePrefix + ", titleHighlight=" + this.titleHighlight + ", titleSuffix=" + this.titleSuffix + ", description=" + this.description + ")";
   }

   public int hashCode() {
      int result = Integer.hashCode(this.imageRes);
      result = result * 31 + this.titlePrefix.hashCode();
      result = result * 31 + this.titleHighlight.hashCode();
      result = result * 31 + this.titleSuffix.hashCode();
      result = result * 31 + this.description.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof OnboardingSlideData)) {
         return false;
      } else {
         OnboardingSlideData var2 = (OnboardingSlideData)other;
         if (this.imageRes != var2.imageRes) {
            return false;
         } else if (!Intrinsics.areEqual(this.titlePrefix, var2.titlePrefix)) {
            return false;
         } else if (!Intrinsics.areEqual(this.titleHighlight, var2.titleHighlight)) {
            return false;
         } else if (!Intrinsics.areEqual(this.titleSuffix, var2.titleSuffix)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.description, var2.description);
         }
      }
   }
}

