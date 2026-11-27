package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u001a\u00020\u000bHÃ–\u0001J\t\u0010*\u001a\u00020\u0003HÃ–\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004Â¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0006\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0011\u0010\u0007\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\tÂ¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000bÂ¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012R\u0011\u0010\r\u001a\u00020\u000eÂ¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001cÂ¨\u0006+"},
   d2 = {"Lcom/medq/app/data/model/DiagnosticTest;", "", "id", "", "centerId", "name", "category", "description", "price", "", "durationMinutes", "", "preparation", "isAvailable", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;DILjava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "getCenterId", "getName", "getCategory", "getDescription", "getPrice", "()D", "getDurationMinutes", "()I", "getPreparation", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "app_release"}
)
@Entity(
   tableName = "diagnostic_tests"
)
@StabilityInferred(
   parameters = 1
)
public final class DiagnosticTest {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String centerId;
   @NotNull
   private final String name;
   @NotNull
   private final String category;
   @NotNull
   private final String description;
   private final double price;
   private final int durationMinutes;
   @NotNull
   private final String preparation;
   private final boolean isAvailable;
   public static final int $stable;

   public DiagnosticTest(@NotNull String id, @NotNull String centerId, @NotNull String name, @NotNull String category, @NotNull String description, double price, int durationMinutes, @NotNull String preparation, boolean isAvailable) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(category, "category");
      Intrinsics.checkNotNullParameter(description, "description");
      Intrinsics.checkNotNullParameter(preparation, "preparation");
      super();
      this.id = id;
      this.centerId = centerId;
      this.name = name;
      this.category = category;
      this.description = description;
      this.price = price;
      this.durationMinutes = durationMinutes;
      this.preparation = preparation;
      this.isAvailable = isAvailable;
   }

   // $FF: synthetic method
   public DiagnosticTest(String var1, String var2, String var3, String var4, String var5, double var6, int var8, String var9, boolean var10, int var11, DefaultConstructorMarker var12) {
      if ((var11 & 64) != 0) {
         var8 = 45;
      }

      if ((var11 & 128) != 0) {
         var9 = "Fasting for 8-10 hours required for accurate lipid and blood glucose results.";
      }

      if ((var11 & 256) != 0) {
         var10 = true;
      }

      this(var1, var2, var3, var4, var5, var6, var8, var9, var10);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getCenterId() {
      return this.centerId;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getCategory() {
      return this.category;
   }

   @NotNull
   public final String getDescription() {
      return this.description;
   }

   public final double getPrice() {
      return this.price;
   }

   public final int getDurationMinutes() {
      return this.durationMinutes;
   }

   @NotNull
   public final String getPreparation() {
      return this.preparation;
   }

   public final boolean isAvailable() {
      return this.isAvailable;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.centerId;
   }

   @NotNull
   public final String component3() {
      return this.name;
   }

   @NotNull
   public final String component4() {
      return this.category;
   }

   @NotNull
   public final String component5() {
      return this.description;
   }

   public final double component6() {
      return this.price;
   }

   public final int component7() {
      return this.durationMinutes;
   }

   @NotNull
   public final String component8() {
      return this.preparation;
   }

   public final boolean component9() {
      return this.isAvailable;
   }

   @NotNull
   public final DiagnosticTest copy(@NotNull String id, @NotNull String centerId, @NotNull String name, @NotNull String category, @NotNull String description, double price, int durationMinutes, @NotNull String preparation, boolean isAvailable) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(category, "category");
      Intrinsics.checkNotNullParameter(description, "description");
      Intrinsics.checkNotNullParameter(preparation, "preparation");
      return new DiagnosticTest(id, centerId, name, category, description, price, durationMinutes, preparation, isAvailable);
   }

   // $FF: synthetic method
   public static DiagnosticTest copy$default(DiagnosticTest var0, String var1, String var2, String var3, String var4, String var5, double var6, int var8, String var9, boolean var10, int var11, Object var12) {
      if ((var11 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var11 & 2) != 0) {
         var2 = var0.centerId;
      }

      if ((var11 & 4) != 0) {
         var3 = var0.name;
      }

      if ((var11 & 8) != 0) {
         var4 = var0.category;
      }

      if ((var11 & 16) != 0) {
         var5 = var0.description;
      }

      if ((var11 & 32) != 0) {
         var6 = var0.price;
      }

      if ((var11 & 64) != 0) {
         var8 = var0.durationMinutes;
      }

      if ((var11 & 128) != 0) {
         var9 = var0.preparation;
      }

      if ((var11 & 256) != 0) {
         var10 = var0.isAvailable;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var8, var9, var10);
   }

   @NotNull
   public String toString() {
      return "DiagnosticTest(id=" + this.id + ", centerId=" + this.centerId + ", name=" + this.name + ", category=" + this.category + ", description=" + this.description + ", price=" + this.price + ", durationMinutes=" + this.durationMinutes + ", preparation=" + this.preparation + ", isAvailable=" + this.isAvailable + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.centerId.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.category.hashCode();
      result = result * 31 + this.description.hashCode();
      result = result * 31 + Double.hashCode(this.price);
      result = result * 31 + Integer.hashCode(this.durationMinutes);
      result = result * 31 + this.preparation.hashCode();
      result = result * 31 + Boolean.hashCode(this.isAvailable);
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof DiagnosticTest)) {
         return false;
      } else {
         DiagnosticTest var2 = (DiagnosticTest)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.centerId, var2.centerId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.category, var2.category)) {
            return false;
         } else if (!Intrinsics.areEqual(this.description, var2.description)) {
            return false;
         } else if (Double.compare(this.price, var2.price) != 0) {
            return false;
         } else if (this.durationMinutes != var2.durationMinutes) {
            return false;
         } else if (!Intrinsics.areEqual(this.preparation, var2.preparation)) {
            return false;
         } else {
            return this.isAvailable == var2.isAvailable;
         }
      }
   }
}

