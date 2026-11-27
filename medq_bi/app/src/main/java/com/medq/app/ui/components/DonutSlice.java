package com.medq.app.ui.components;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "getLabel", "()Ljava/lang/String;", "getPercentage", "()I", "getColor-0d7_KjU", "()J", "J", "component1", "component2", "component3", "component3-0d7_KjU", "copy", "copy-mxwnekA", "(Ljava/lang/String;IJ)Lcom/medq/app/ui/components/DonutSlice;", "equals", "", "other", "hashCode", "toString", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public final class DonutSlice {
   @NotNull
   private final String label;
   private final int percentage;
   private final long color;
   public static final int $stable;

   private DonutSlice(String label, int percentage, long color) {
      Intrinsics.checkNotNullParameter(label, "label");
      super();
      this.label = label;
      this.percentage = percentage;
      this.color = color;
   }

   @NotNull
   public final String getLabel() {
      return this.label;
   }

   public final int getPercentage() {
      return this.percentage;
   }

   public final long getColor_0d7_KjU/* $FF was: getColor-0d7_KjU*/() {
      return this.color;
   }

   @NotNull
   public final String component1() {
      return this.label;
   }

   public final int component2() {
      return this.percentage;
   }

   public final long component3_0d7_KjU/* $FF was: component3-0d7_KjU*/() {
      return this.color;
   }

   @NotNull
   public final DonutSlice copy_mxwnekA/* $FF was: copy-mxwnekA*/(@NotNull String label, int percentage, long color) {
      Intrinsics.checkNotNullParameter(label, "label");
      return new DonutSlice(label, percentage, color, (DefaultConstructorMarker)null);
   }

   // $FF: synthetic method
   public static DonutSlice copy_mxwnekA$default/* $FF was: copy-mxwnekA$default*/(DonutSlice var0, String var1, int var2, long var3, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.label;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.percentage;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.color;
      }

      return var0.copy-mxwnekA(var1, var2, var3);
   }

   @NotNull
   public String toString() {
      String var10000 = this.label;
      return "DonutSlice(label=" + var10000 + ", percentage=" + this.percentage + ", color=" + Color.toString-impl(this.color) + ")";
   }

   public int hashCode() {
      int result = this.label.hashCode();
      result = result * 31 + Integer.hashCode(this.percentage);
      result = result * 31 + Color.hashCode-impl(this.color);
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DonutSlice)) {
         return false;
      } else {
         DonutSlice var2 = (DonutSlice)other;
         if (!Intrinsics.areEqual(this.label, var2.label)) {
            return false;
         } else if (this.percentage != var2.percentage) {
            return false;
         } else {
            return Color.equals-impl0(this.color, var2.color);
         }
      }
   }

   // $FF: synthetic method
   public DonutSlice(String label, int percentage, long color, DefaultConstructorMarker $constructor_marker) {
      this(label, percentage, color);
   }
}

