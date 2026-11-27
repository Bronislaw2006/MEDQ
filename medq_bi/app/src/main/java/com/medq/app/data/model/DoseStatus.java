package com.medq.app.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

V", "TAKEN", "PENDING", "MISSED", "SCHEDULED", "app_release"}
)
public enum DoseStatus {
   TAKEN,
   PENDING,
   MISSED,
   SCHEDULED;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

   private DoseStatus() {
   }

   @NotNull
   public static EnumEntries<DoseStatus> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final DoseStatus[] $values() {
      DoseStatus[] var0 = new DoseStatus[]{TAKEN, PENDING, MISSED, SCHEDULED};
      return var0;
   }
}

