package com.medq.app.data.model;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u001a\u00020\u0003HÃ–\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004Â¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007Â¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0007Â¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000bÂ¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0017R\u0011\u0010\f\u001a\u00020\u0003Â¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u001a8FÂ¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cÂ¨\u0006*"},
   d2 = {"Lcom/medq/app/data/model/InventoryItem;", "", "id", "", "name", "category", "quantity", "", "unit", "reorderLevel", "isLowStockAlert", "", "notes", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;IZLjava/lang/String;)V", "getId", "()Ljava/lang/String;", "getName", "getCategory", "getQuantity", "()I", "getUnit", "getReorderLevel", "()Z", "getNotes", "status", "Lcom/medq/app/data/model/StockStatus;", "getStatus", "()Lcom/medq/app/data/model/StockStatus;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "app_release"}
)
@Entity(
   tableName = "inventory_items"
)
@StabilityInferred(
   parameters = 1
)
public final class InventoryItem {
   @PrimaryKey
   @NotNull
   private final String id;
   @NotNull
   private final String name;
   @NotNull
   private final String category;
   private final int quantity;
   @NotNull
   private final String unit;
   private final int reorderLevel;
   private final boolean isLowStockAlert;
   @NotNull
   private final String notes;
   public static final int $stable;

   public InventoryItem(@NotNull String id, @NotNull String name, @NotNull String category, int quantity, @NotNull String unit, int reorderLevel, boolean isLowStockAlert, @NotNull String notes) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(category, "category");
      Intrinsics.checkNotNullParameter(unit, "unit");
      Intrinsics.checkNotNullParameter(notes, "notes");
      super();
      this.id = id;
      this.name = name;
      this.category = category;
      this.quantity = quantity;
      this.unit = unit;
      this.reorderLevel = reorderLevel;
      this.isLowStockAlert = isLowStockAlert;
      this.notes = notes;
   }

   // $FF: synthetic method
   public InventoryItem(String var1, String var2, String var3, int var4, String var5, int var6, boolean var7, String var8, int var9, DefaultConstructorMarker var10) {
      if ((var9 & 64) != 0) {
         var7 = true;
      }

      if ((var9 & 128) != 0) {
         var8 = "";
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   public final String getId() {
      return this.id;
   }

   @NotNull
   public final String getName() {
      return this.name;
   }

   @NotNull
   public final String getCategory() {
      return this.category;
   }

   public final int getQuantity() {
      return this.quantity;
   }

   @NotNull
   public final String getUnit() {
      return this.unit;
   }

   public final int getReorderLevel() {
      return this.reorderLevel;
   }

   public final boolean isLowStockAlert() {
      return this.isLowStockAlert;
   }

   @NotNull
   public final String getNotes() {
      return this.notes;
   }

   @NotNull
   public final StockStatus getStatus() {
      return this.quantity <= this.reorderLevel ? StockStatus.LOW_STOCK : StockStatus.IN_STOCK;
   }

   @NotNull
   public final String component1() {
      return this.id;
   }

   @NotNull
   public final String component2() {
      return this.name;
   }

   @NotNull
   public final String component3() {
      return this.category;
   }

   public final int component4() {
      return this.quantity;
   }

   @NotNull
   public final String component5() {
      return this.unit;
   }

   public final int component6() {
      return this.reorderLevel;
   }

   public final boolean component7() {
      return this.isLowStockAlert;
   }

   @NotNull
   public final String component8() {
      return this.notes;
   }

   @NotNull
   public final InventoryItem copy(@NotNull String id, @NotNull String name, @NotNull String category, int quantity, @NotNull String unit, int reorderLevel, boolean isLowStockAlert, @NotNull String notes) {
      Intrinsics.checkNotNullParameter(id, "id");
      Intrinsics.checkNotNullParameter(name, "name");
      Intrinsics.checkNotNullParameter(category, "category");
      Intrinsics.checkNotNullParameter(unit, "unit");
      Intrinsics.checkNotNullParameter(notes, "notes");
      return new InventoryItem(id, name, category, quantity, unit, reorderLevel, isLowStockAlert, notes);
   }

   // $FF: synthetic method
   public static InventoryItem copy$default(InventoryItem var0, String var1, String var2, String var3, int var4, String var5, int var6, boolean var7, String var8, int var9, Object var10) {
      if ((var9 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var9 & 2) != 0) {
         var2 = var0.name;
      }

      if ((var9 & 4) != 0) {
         var3 = var0.category;
      }

      if ((var9 & 8) != 0) {
         var4 = var0.quantity;
      }

      if ((var9 & 16) != 0) {
         var5 = var0.unit;
      }

      if ((var9 & 32) != 0) {
         var6 = var0.reorderLevel;
      }

      if ((var9 & 64) != 0) {
         var7 = var0.isLowStockAlert;
      }

      if ((var9 & 128) != 0) {
         var8 = var0.notes;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   @NotNull
   public String toString() {
      return "InventoryItem(id=" + this.id + ", name=" + this.name + ", category=" + this.category + ", quantity=" + this.quantity + ", unit=" + this.unit + ", reorderLevel=" + this.reorderLevel + ", isLowStockAlert=" + this.isLowStockAlert + ", notes=" + this.notes + ")";
   }

   public int hashCode() {
      int result = this.id.hashCode();
      result = result * 31 + this.name.hashCode();
      result = result * 31 + this.category.hashCode();
      result = result * 31 + Integer.hashCode(this.quantity);
      result = result * 31 + this.unit.hashCode();
      result = result * 31 + Integer.hashCode(this.reorderLevel);
      result = result * 31 + Boolean.hashCode(this.isLowStockAlert);
      result = result * 31 + this.notes.hashCode();
      return result;
   }

   public boolean equals(@Nullable Object other) {
      if (this == other) {
         return true;
      } else if (!(other instanceof InventoryItem)) {
         return false;
      } else {
         InventoryItem var2 = (InventoryItem)other;
         if (!Intrinsics.areEqual(this.id, var2.id)) {
            return false;
         } else if (!Intrinsics.areEqual(this.name, var2.name)) {
            return false;
         } else if (!Intrinsics.areEqual(this.category, var2.category)) {
            return false;
         } else if (this.quantity != var2.quantity) {
            return false;
         } else if (!Intrinsics.areEqual(this.unit, var2.unit)) {
            return false;
         } else if (this.reorderLevel != var2.reorderLevel) {
            return false;
         } else if (this.isLowStockAlert != var2.isLowStockAlert) {
            return false;
         } else {
            return Intrinsics.areEqual(this.notes, var2.notes);
         }
      }
   }
}

