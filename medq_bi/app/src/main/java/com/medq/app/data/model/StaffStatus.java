package com.medq.app.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

V", "ACTIVE", "ON_LEAVE", "OFF_DUTY", "app_release"}
)
public enum StaffStatus {
   ACTIVE,
   ON_LEAVE,
   OFF_DUTY;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

   private StaffStatus() {
   }

   @NotNull
   public static EnumEntries<StaffStatus> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final StaffStatus[] $values() {
      StaffStatus[] var0 = new StaffStatus[]{ACTIVE, ON_LEAVE, OFF_DUTY};
      return var0;
   }
}

