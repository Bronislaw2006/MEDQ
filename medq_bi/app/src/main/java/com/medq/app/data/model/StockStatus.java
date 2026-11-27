package com.medq.app.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

V", "IN_STOCK", "LOW_STOCK", "app_release"}
)
public enum StockStatus {
   IN_STOCK,
   LOW_STOCK;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

   private StockStatus() {
   }

   @NotNull
   public static EnumEntries<StockStatus> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final StockStatus[] $values() {
      StockStatus[] var0 = new StockStatus[]{IN_STOCK, LOW_STOCK};
      return var0;
   }
}

