package com.medq.app.ui.components;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

V", "SUCCESS", "WARNING", "DANGER", "INFO", "NEUTRAL", "app_release"}
)
public enum BadgeStyle {
   SUCCESS,
   WARNING,
   DANGER,
   INFO,
   NEUTRAL;

   // $FF: synthetic field
   private static final EnumEntries $ENTRIES = EnumEntriesKt.enumEntries($VALUES);

   private BadgeStyle() {
   }

   @NotNull
   public static EnumEntries<BadgeStyle> getEntries() {
      return $ENTRIES;
   }

   // $FF: synthetic method
   private static final BadgeStyle[] $values() {
      BadgeStyle[] var0 = new BadgeStyle[]{SUCCESS, WARNING, DANGER, INFO, NEUTRAL};
      return var0;
   }
}

