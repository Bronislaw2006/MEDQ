package com.medq.app.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

V", "CONFIRMED", "WAITING", "ARRIVED", "CHECKED_IN", "COMPLETED", "CANCELLED", "app_release"}
)
public enum AppointmentStatus {
   CONFIRMED,
   WAITING,
   ARRIVED,
   CHECKED_IN,
   COMPLETED,
   CANCELLED;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

   private AppointmentStatus() {
   }

   @NotNull
   public static EnumEntries<AppointmentStatus> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final AppointmentStatus[] $values() {
      AppointmentStatus[] var0 = new AppointmentStatus[]{CONFIRMED, WAITING, ARRIVED, CHECKED_IN, COMPLETED, CANCELLED};
      return var0;
   }
}

