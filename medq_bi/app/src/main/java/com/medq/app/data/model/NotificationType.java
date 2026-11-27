package com.medq.app.data.model;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

V", "APPOINTMENT", "MEDICINE", "REPORT", "SYSTEM", "app_release"}
)
public enum NotificationType {
   APPOINTMENT,
   MEDICINE,
   REPORT,
   SYSTEM;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

   private NotificationType() {
   }

   @NotNull
   public static EnumEntries<NotificationType> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final NotificationType[] $values() {
      NotificationType[] var0 = new NotificationType[]{APPOINTMENT, MEDICINE, REPORT, SYSTEM};
      return var0;
   }
}

