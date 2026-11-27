package com.medq.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.AutoMirrored.Filled;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material.icons.filled.CalendarTodayKt;
import androidx.compose.material.icons.filled.MedicationKt;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import coil.compose.EqualityDelegate;
import coil.compose.SingletonAsyncImageKt;
import com.medq.app.R.drawable;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.model.DiagnosticCenter;
import com.medq.app.data.model.Medicine;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "DiagnosticCenterCard", "center", "Lcom/medq/app/data/model/DiagnosticCenter;", "onBookClick", "isSelected", "", "(Lcom/medq/app/data/model/DiagnosticCenter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/Composer;II)V", "PatientAppointmentCard", "appointment", "Lcom/medq/app/data/model/Appointment;", "(Lcom/medq/app/data/model/Appointment;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "MedicineItemCard", "medicine", "Lcom/medq/app/data/model/Medicine;", "onTakeToggle", "(Lcom/medq/app/data/model/Medicine;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "ProfileMenuItem", "title", "subtitle", "textColor", "iconTint", "ProfileMenuItem-jB83MbM", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;JJLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQCards.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQCards.kt\ncom/medq/app/ui/components/MedQCardsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n*L\n1#1,467:1\n149#2:468\n149#2:469\n149#2:470\n149#2:471\n149#2:472\n149#2:473\n149#2:474\n149#2:475\n149#2:476\n149#2:477\n149#2:478\n149#2:479\n149#2:486\n149#2:555\n149#2:556\n149#2:592\n149#2:597\n149#2:643\n1225#3,6:480\n99#4,3:487\n102#4:518\n99#4:519\n96#4,6:520\n102#4:554\n106#4:642\n106#4:647\n79#5,6:490\n86#5,4:505\n90#5,2:515\n79#5,6:526\n86#5,4:541\n90#5,2:551\n79#5,6:563\n86#5,4:578\n90#5,2:588\n94#5:595\n79#5,6:606\n86#5,4:621\n90#5,2:631\n94#5:637\n94#5:641\n94#5:646\n368#6,9:496\n377#6:517\n368#6,9:532\n377#6:553\n368#6,9:569\n377#6:590\n378#6,2:593\n368#6,9:612\n377#6:633\n378#6,2:635\n378#6,2:639\n378#6,2:644\n4034#7,6:509\n4034#7,6:545\n4034#7,6:582\n4034#7,6:625\n71#8:557\n69#8,5:558\n74#8:591\n78#8:596\n86#9:598\n82#9,7:599\n89#9:634\n93#9:638\n*S KotlinDebug\n*F\n+ 1 MedQCards.kt\ncom/medq/app/ui/components/MedQCardsKt\n*L\n43#1:468\n44#1:469\n46#1:470\n47#1:471\n104#1:472\n120#1:473\n123#1:474\n280#1:475\n282#1:476\n283#1:477\n352#1:478\n354#1:479\n423#1:486\n430#1:555\n431#1:556\n439#1:592\n442#1:597\n463#1:643\n422#1:480,6\n419#1:487,3\n419#1:518\n427#1:519\n427#1:520,6\n427#1:554\n427#1:642\n419#1:647\n419#1:490,6\n419#1:505,4\n419#1:515,2\n427#1:526,6\n427#1:541,4\n427#1:551,2\n428#1:563,6\n428#1:578,4\n428#1:588,2\n428#1:595\n443#1:606,6\n443#1:621,4\n443#1:631,2\n443#1:637\n427#1:641\n419#1:646\n419#1:496,9\n419#1:517\n427#1:532,9\n427#1:553\n428#1:569,9\n428#1:590\n428#1:593,2\n443#1:612,9\n443#1:633\n443#1:635,2\n427#1:639,2\n419#1:644,2\n419#1:509,6\n427#1:545,6\n428#1:582,6\n443#1:625,6\n428#1:557\n428#1:558,5\n428#1:591\n428#1:596\n443#1:598\n443#1:599,7\n443#1:634\n443#1:638\n*E\n"})
public final class MedQCardsKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void QuickActionTestCard_vRFhKjU/* $FF was: QuickActionTestCard-vRFhKjU*/(@NotNull final String testName, @NotNull final String priceText, @NotNull final ImageVector icon, final long iconBgColor, final long iconTintColor, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var11) {
      Intrinsics.checkNotNullParameter(testName, "testName");
      Intrinsics.checkNotNullParameter(priceText, "priceText");
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-1920957759);
      int $dirty = $changed;
      if ((var11 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(testName) ? 4 : 2);
      }

      if ((var11 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(priceText) ? 32 : 16;
      }

      if ((var11 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(icon) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= (var11 & 8) == 0 && $composer.changed(iconBgColor) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= (var11 & 16) == 0 && $composer.changed(iconTintColor) ? 16384 : 8192;
      }

      if ((var11 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
      }

      if ((var11 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(modifier) ? 1048576 : 524288;
      }

      if (($dirty & 599187) == 599186 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var11 & 8) != 0) {
               $dirty &= -7169;
            }

            if ((var11 & 16) != 0) {
               $dirty &= -57345;
            }
         } else {
            if ((var11 & 8) != 0) {
               iconBgColor = ColorKt.getBluePastel();
               $dirty &= -7169;
            }

            if ((var11 & 16) != 0) {
               iconTintColor = ColorKt.getBlueAccent();
               $dirty &= -57345;
            }

            if ((var11 & 64) != 0) {
               modifier = (Modifier)Modifier.Companion;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1920957759, $dirty, -1, "com.medq.app.ui.components.QuickActionTestCard (MedQCards.kt:37)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 72;
         int $i$f$getDp = 0;
         Modifier var13 = SizeKt.height-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         $i$f$getDp = 14;
         int $i$f$getDp = 0;
         RoundedCornerShape var22 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
         long var24 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         BorderStroke var17 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 1;
         int $i$f$getDp = 0;
         float var25 = Dp.constructor-impl((float)$i$f$getDp);
         SurfaceKt.Surface-o_FOJdg(onClick, var13, false, (Shape)var22, var24, 0L, 0.0F, var25, var17, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1388838442, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1388838442, $changed, -1, "com.medq.app.ui.components.QuickActionTestCard.<anonymous> (MedQCards.kt:48)");
                  }

                  Modifier var10000 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(var10000, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  long var6 = iconBgColor;
                  ImageVector var8 = icon;
                  String var9 = testName;
                  long var10 = iconTintColor;
                  String var12 = priceText;
                  int $changed$iv = 390;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$ivx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var25 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var27 = 0;
                  int var29 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var30 = 14 & $changed$iv$iv$ivx >> 6;
                  int var32 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var33 = 6 | 112 & $changed$iv >> 6;
                  RowScope $this$invoke_u24lambda_u242 = (RowScope)RowScopeInstance.INSTANCE;
                  int var36 = 0;
                  var10000 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 44;
                  int $i$f$getDp = 0;
                  var10000 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), var6, (Shape)null, 2, (Object)null);
                  Alignment contentAlignment$iv = Alignment.Companion.getCenter();
                  int $changed$iv = 48;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$ivxx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                  Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var52 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var54 = 0;
                  int var56 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var59 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int $changedxx = 6 | 112 & $changed$iv >> 6;
                  BoxScope var115 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var63 = 0;
                  Modifier var116 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 24;
                  int $i$f$getDp = 0;
                  Modifier var66 = SizeKt.size-3ABfNKs(var116, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var8, var9, var66, var10, $composer, 384, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var116 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var116, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivxx = RowScope.weight$default($this$invoke_u24lambda_u242, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  $changed$iv = 0;
                  $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivxx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var52 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var54 = 0;
                  var56 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var59 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  $changedxx = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var118 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  var63 = 0;
                  TextStyle var109 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight var110 = FontWeight.Companion.getBold();
                  long var67 = TextUnitKt.getSp(14);
                  TextStyle var69 = TextStyle.copy-p1EtxEg$default(var109, 0L, var67, var110, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var70 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var9, (Modifier)null, var70, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var69, $composer, 0, 0, 65530);
                  var69 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  var70 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var12, (Modifier)null, var70, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var69, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ImageVector var80 = ArrowForwardKt.getArrowForward(Filled.INSTANCE);
                  long var72 = ColorKt.getSlate400();
                  Modifier var119 = (Modifier)Modifier.Companion;
                  $i$f$Box = 16;
                  int $i$f$getDp = 0;
                  Modifier var86 = SizeKt.size-3ABfNKs(var119, Dp.constructor-impl((float)$i$f$Box));
                  IconKt.Icon-ww6aTOc(var80, (String)null, var86, var72, $composer, 432, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), $composer, 12607488 | 14 & $dirty >> 15, 6, 612);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var27 = $composer.endRestartGroup();
      if (var27 != null) {
         var27.updateScope(MedQCardsKt::QuickActionTestCard_vRFhKjU$lambda$0);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void DiagnosticCenterCard(@NotNull final DiagnosticCenter center, @NotNull final Function0<Unit> onBookClick, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, final boolean isSelected, @Nullable Composer $composer, int $changed, int var7) {
      Intrinsics.checkNotNullParameter(center, "center");
      Intrinsics.checkNotNullParameter(onBookClick, "onBookClick");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-300232446);
      int $dirty = $changed;
      if ((var7 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(center) ? 4 : 2);
      }

      if ((var7 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBookClick) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(isSelected) ? 16384 : 8192;
      }

      if (($dirty & 9363) == 9362 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var7 & 8) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var7 & 16) != 0) {
            isSelected = false;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-300232446, $dirty, -1, "com.medq.app.ui.components.DiagnosticCenterCard (MedQCards.kt:101)");
         }

         long borderColor = isSelected ? ColorKt.getBlueAccent() : ColorKt.getSlate200();
         float var10000;
         if (isSelected) {
            int $this$dp$iv = 2;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor-impl((float)$this$dp$iv);
         } else {
            int $this$dp$iv = 1;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor-impl((float)$this$dp$iv);
         }

         float borderWidth;
         long cardBg;
         label128: {
            borderWidth = var10000;
            cardBg = isSelected ? ColorKt.getBlueSelectedBg() : Color.Companion.getWhite-0d7_KjU();
            if (var15 != null) {
               switch (var15) {
                  case "center_fallback":
                     var30 = drawable.center_fallback;
                     break label128;
                  case "center_lifecare":
                     var30 = drawable.center_lifecare;
                     break label128;
                  case "center_harborview":
                     var30 = drawable.center_harborview;
                     break label128;
                  case "center_cityscan":
                     var30 = drawable.center_cityscan;
                     break label128;
                  case "center_medanta":
                     var30 = drawable.center_medanta;
                     break label128;
               }
            }

            var30 = drawable.center_fallback;
         }

         final int fallbackResId = var30;
         Modifier var25 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         RoundedCornerShape var16 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         BorderStroke var26 = BorderStrokeKt.BorderStroke-cXLIe8U(borderWidth, borderColor);
         if (isSelected) {
            int $this$dp$iv = 4;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor-impl((float)$this$dp$iv);
         } else {
            int $this$dp$iv = 2;
            int $i$f$getDp = 0;
            var10000 = Dp.constructor-impl((float)$this$dp$iv);
         }

         float var27 = var10000;
         SurfaceKt.Surface-o_FOJdg(onClick, var25, false, (Shape)var16, cardBg, 0L, 0.0F, var27, var26, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(107024727, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changedx) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(107024727, $changed, -1, "com.medq.app.ui.components.DiagnosticCenterCard.<anonymous> (MedQCards.kt:124)");
                  }

                  Modifier var10000 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  Modifier modifier$ivxxxx = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  DiagnosticCenter var6 = center;
                  int var7 = fallbackResId;
                  boolean var8 = isSelected;
                  Function0 var9 = onBookClick;
                  int $changed$iv = 6;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$iv = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxxxx);
                  Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$iv);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var22 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var24 = 0;
                  int var26 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var27 = 14 & $changed$iv$iv$iv >> 6;
                  int var29 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var30 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var270 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var33 = 0;
                  Modifier modifier$ivxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getTop();
                  short $changed$ivxxx = 390;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$ivx, $composer, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3);
                  int $i$f$getDp = 112 & $changed$ivxxx << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxxx);
                  Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxx = 6 | 896 & $i$f$getDp << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var49 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var51 = 0;
                  int var53 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                  int var56 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxxxx = 6 | 112 & $changed$ivxxx >> 6;
                  RowScope $this$invoke_u24lambda_u247_u24lambda_u244 = (RowScope)RowScopeInstance.INSTANCE;
                  int var60 = 0;
                  Modifier var271 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 56;
                  int $i$f$getDp = 0;
                  var271 = SizeKt.size-3ABfNKs(var271, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var271, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), ColorKt.getBluePastel(), (Shape)null, 2, (Object)null);
                  int $changed$iv = 0;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var76 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var78 = 0;
                  int var80 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxxxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                  int var83 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int $changedxxxxx = 6 | 112 & $changed$iv >> 6;
                  BoxScope var273 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var87 = 0;
                  CharSequence var88 = (CharSequence)var6.getPhotoUrl();
                  if (var88 != null && !StringsKt.isBlank(var88)) {
                     $composer.startReplaceGroup(-80885961);
                     String var227 = var6.getPhotoUrl();
                     String var89 = var6.getName();
                     Modifier var90 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                     ContentScale var91 = ContentScale.Companion.getCrop();
                     Painter var92 = PainterResources_androidKt.painterResource(var7, $composer, 0);
                     Painter var93 = PainterResources_androidKt.painterResource(var7, $composer, 0);
                     SingletonAsyncImageKt.AsyncImage-Vb_qNX0(var227, var89, var90, var92, var93, (Painter)null, (Function1)null, (Function1)null, (Function1)null, (Alignment)null, var91, 0.0F, (ColorFilter)null, 0, false, (EqualityDelegate)null, $composer, 384, 6, 64480);
                     $composer.endReplaceGroup();
                  } else {
                     $composer.startReplaceGroup(-80411134);
                     ImageKt.Image(PainterResources_androidKt.painterResource(var7, $composer, 0), var6.getName(), SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Alignment)null, ContentScale.Companion.getCrop(), 0.0F, (ColorFilter)null, $composer, 24960, 104);
                     $composer.endReplaceGroup();
                  }

                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var274 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var274, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivx = RowScope.weight$default($this$invoke_u24lambda_u247_u24lambda_u244, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  $changed$iv = 0;
                  $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var76 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var78 = 0;
                  var80 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxxxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                  var83 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  $changedxxxxx = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var275 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  var87 = 0;
                  Modifier var228 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal var230 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical $this$dp$ivxxxxx = Alignment.Companion.getCenterVertically();
                  int $i$f$getDp = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var230, $this$dp$ivxxxxx, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  int $changed$iv$ivxxxxxx = 112 & $i$f$getDp << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var228);
                  Function0 factory$iv$iv$ivxxxxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivxxxxxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxxxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var103 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var105 = 0;
                  int var107 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxxxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  int var110 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxxxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  RowScope $this$invoke_u24lambda_u247_u24lambda_u244_u24lambda_u243_u24lambda_u241 = (RowScope)RowScopeInstance.INSTANCE;
                  int var114 = 0;
                  String var115 = var6.getName();
                  TextStyle var116 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight var117 = FontWeight.Companion.getBold();
                  long var118 = TextUnitKt.getSp(15);
                  TextStyle var120 = TextStyle.copy-p1EtxEg$default(var116, 0L, var118, var117, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var121 = ColorKt.getSlate900();
                  Modifier var123 = $this$invoke_u24lambda_u247_u24lambda_u244_u24lambda_u243_u24lambda_u241.weight((Modifier)Modifier.Companion, 1.0F, false);
                  TextKt.Text--4IGK_g(var115, var123, var121, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var120, $composer, 0, 0, 65528);
                  $composer.startReplaceGroup(-395225005);
                  if (var8) {
                     RoundedCornerShape var259 = RoundedCornerShapeKt.getCircleShape();
                     long var124 = ColorKt.getBlueAccent();
                     Modifier var276 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 18;
                     int $i$f$getDp = 0;
                     SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(var276, Dp.constructor-impl((float)$this$dp$iv)), (Shape)var259, var124, 0L, 0.0F, 0.0F, (BorderStroke)null, ComposableSingletons$MedQCardsKt.INSTANCE.getLambda-1$app_release(), $composer, 12582918, 120);
                  }

                  $composer.endReplaceGroup();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Alignment.Vertical var229 = Alignment.Companion.getCenterVertically();
                  Modifier var277 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 3;
                  $i$f$getDp = 0;
                  Modifier var231 = PaddingKt.padding-qDBjuR0$default(var277, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 13, (Object)null);
                  $i$f$getDp = 390;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var229, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  $changed$iv$ivxxxxxx = 112 & $i$f$getDp << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var231);
                  factory$iv$iv$ivxxxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxxxx = 6 | 896 & $changed$iv$ivxxxxxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxxxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var103 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var105 = 0;
                  var107 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxxxxxxxxx = 14 & $changed$iv$iv$ivxxxxxx >> 6;
                  var110 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  RowScope var278 = (RowScope)RowScopeInstance.INSTANCE;
                  var114 = 0;
                  ImageVector var260 = StarKt.getStar(androidx.compose.material.icons.Icons.Filled.INSTANCE);
                  long var127 = ColorKt.getWarningAmber();
                  Modifier var279 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  Modifier var264 = SizeKt.size-3ABfNKs(var279, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var260, (String)null, var264, var127, $composer, 432, 0);
                  var279 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 3;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var279, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  double var281 = var6.getRating();
                  String var262 = var281 + " (" + var6.getReviewsCount() + " reviews)";
                  TextStyle var266 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var132 = ColorKt.getSlate600();
                  TextKt.Text--4IGK_g(var262, (Modifier)null, var132, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var266, $composer, 0, 0, 65530);
                  var262 = " â€¢ " + var6.getDistanceKm() + " km";
                  var266 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  var132 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var262, (Modifier)null, var132, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var266, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var282 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var282, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String $this$dp$ivxxxxxxxx = var6.getAddress();
                  TextStyle $i$f$getDpxxxxxxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(12), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var134 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g($this$dp$ivxxxxxxxx, (Modifier)null, var134, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $i$f$getDpxxxxxxxxxx, $composer, 0, 0, 65530);
                  $composer.startReplaceGroup(727386434);
                  CharSequence modifier$ivxxxxx = (CharSequence)var6.getPhotoAttribution();
                  if (modifier$ivxxxxx != null && !StringsKt.isBlank(modifier$ivxxxxx)) {
                     String var141 = var6.getPhotoAttribution();
                     $i$f$getDpxxxxxxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(9), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                     var134 = ColorKt.getSlate400();
                     var282 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 2;
                     $i$f$getDp = 0;
                     Modifier $i$f$Rowxxx = PaddingKt.padding-qDBjuR0$default(var282, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 13, (Object)null);
                     TextKt.Text--4IGK_g(var141, $i$f$Rowxxx, var134, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $i$f$getDpxxxxxxxxxx, $composer, 48, 0, 65528);
                  }

                  $composer.endReplaceGroup();
                  var282 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var282, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier var143 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal var152 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  verticalAlignment$ivx = Alignment.Companion.getCenterVertically();
                  $changed$ivxxx = 438;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  measurePolicy$iv = RowKt.rowMeasurePolicy(var152, verticalAlignment$ivx, $composer, 14 & $changed$ivxxx >> 3 | 112 & $changed$ivxxx >> 3);
                  $i$f$getDp = 112 & $changed$ivxxx << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var143);
                  factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxx = 6 | 896 & $i$f$getDp << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var49 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var51 = 0;
                  var53 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                  var56 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxx = 6 | 112 & $changed$ivxxx >> 6;
                  RowScope var285 = (RowScope)RowScopeInstance.INSTANCE;
                  var60 = 0;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  $changed$iv = 432;
                  $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  $changed$iv$ivxxxx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var76 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var78 = 0;
                  var80 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxxxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                  var83 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxx = 6 | 112 & $changed$iv >> 6;
                  var285 = (RowScope)RowScopeInstance.INSTANCE;
                  var87 = 0;
                  $composer.startReplaceGroup(-418101287);
                  if (var6.isLiveResult()) {
                     MedQBadgesKt.MedQStatusBadge("Verified Place", BadgeStyle.INFO, (Modifier)null, $composer, 54, 4);
                  }

                  $composer.endReplaceGroup();
                  $composer.startReplaceGroup(-418096205);
                  if (var6.isNablAccredited()) {
                     MedQBadgesKt.MedQStatusBadge("NABL", BadgeStyle.INFO, (Modifier)null, $composer, 54, 4);
                  }

                  $composer.endReplaceGroup();
                  $composer.startReplaceGroup(-418091298);
                  if (var6.getHasHomeCollection()) {
                     MedQBadgesKt.MedQStatusBadge("Home Sample", BadgeStyle.SUCCESS, (Modifier)null, $composer, 54, 4);
                  }

                  $composer.endReplaceGroup();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  MedQButtonsKt.MedQActionButton-jA1GFJw("Book Now", var9, (Modifier)null, ColorKt.getNavyDark(), 0L, $composer, 6, 20);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), $composer, 14 & $dirty >> 6, 6, 612);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var32 = $composer.endRestartGroup();
      if (var32 != null) {
         var32.updateScope(MedQCardsKt::DiagnosticCenterCard$lambda$1);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void PatientAppointmentCard(@NotNull final Appointment appointment, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var5) {
      Intrinsics.checkNotNullParameter(appointment, "appointment");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-1040487571);
      int $dirty = $changed;
      if ((var5 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(appointment) ? 4 : 2);
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var5 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1040487571, $dirty, -1, "com.medq.app.ui.components.PatientAppointmentCard (MedQCards.kt:266)");
         }

         BadgeStyle var10000;
         switch (MedQCardsKt.WhenMappings.$EnumSwitchMapping$0[appointment.getStatus().ordinal()]) {
            case 1 -> var10000 = BadgeStyle.SUCCESS;
            case 2 -> var10000 = BadgeStyle.WARNING;
            case 3 -> var10000 = BadgeStyle.INFO;
            case 4 -> var10000 = BadgeStyle.INFO;
            case 5 -> var10000 = BadgeStyle.SUCCESS;
            case 6 -> var10000 = BadgeStyle.DANGER;
            default -> throw new NoWhenBranchMatchedException();
         }

         final BadgeStyle badgeStyle = var10000;
         Modifier var8 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         RoundedCornerShape var9 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var17 = Color.Companion.getWhite-0d7_KjU();
         int $this$dp$iv = 1;
         int $i$f$getDp = 0;
         BorderStroke var12 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
         $i$f$getDp = 1;
         int $i$f$getDp = 0;
         float var18 = Dp.constructor-impl((float)$i$f$getDp);
         SurfaceKt.Surface-o_FOJdg(onClick, var8, false, (Shape)var9, var17, 0L, 0.0F, var18, var12, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(880148472, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(880148472, $changed, -1, "com.medq.app.ui.components.PatientAppointmentCard.<anonymous> (MedQCards.kt:284)");
                  }

                  Modifier var10000 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Appointment var6 = appointment;
                  BadgeStyle var7 = badgeStyle;
                  int $changed$iv = 6;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$iv = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$iv);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var20 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var22 = 0;
                  int var24 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var25 = 14 & $changed$iv$iv$iv >> 6;
                  int var27 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var28 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var170 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var31 = 0;
                  Modifier modifier$ivxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal horizontalArrangement$ivx = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical verticalAlignment$ivx = Alignment.Companion.getCenterVertically();
                  int $this$dp$iv = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivx, verticalAlignment$ivx, $composer, 14 & $this$dp$iv >> 3 | 112 & $this$dp$iv >> 3);
                  int $changed$iv$ivxx = 112 & $this$dp$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                  Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var47 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var49 = 0;
                  int var51 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var54 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxx = 6 | 112 & $this$dp$iv >> 6;
                  RowScope var171 = (RowScope)RowScopeInstance.INSTANCE;
                  int var58 = 0;
                  byte $changed$ivxxxxxx = 0;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivxxxxxx >> 3 | 112 & $changed$ivxxxxxx >> 3);
                  int $changed$iv$ivxxxx = 112 & $changed$ivxxxxxx << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  Function0 factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var74 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var76 = 0;
                  int var78 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                  int var81 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int $changedxxxx = 6 | 112 & $changed$ivxxxxxx >> 6;
                  ColumnScope var172 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var85 = 0;
                  String var86 = var6.getTestName();
                  TextStyle var87 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight var88 = FontWeight.Companion.getBold();
                  long var89 = TextUnitKt.getSp(15);
                  TextStyle var91 = TextStyle.copy-p1EtxEg$default(var87, 0L, var89, var88, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var92 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var86, (Modifier)null, var92, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var91, $composer, 0, 0, 65530);
                  var86 = var6.getCenterName();
                  var91 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(12), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  var92 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var86, (Modifier)null, var92, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var91, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  MedQBadgesKt.MedQStatusBadge(StringsKt.replace$default(var6.getStatus().name(), "_", " ", false, 4, (Object)null), var7, (Modifier)null, $composer, 0, 4);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var173 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var173, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  long var94 = ColorKt.getSlate100();
                  $this$dp$iv = 1;
                  $i$f$Row = 0;
                  float verticalAlignment$iv = Dp.constructor-impl((float)$this$dp$iv);
                  DividerKt.HorizontalDivider-9IZ8Weo((Modifier)null, verticalAlignment$iv, var94, $composer, 48, 1);
                  var173 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var173, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier modifier$ivx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical var114 = Alignment.Companion.getCenterVertically();
                  $this$dp$iv = 438;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var114, $composer, 14 & $this$dp$iv >> 3 | 112 & $this$dp$iv >> 3);
                  $changed$iv$ivxx = 112 & $this$dp$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var47 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var49 = 0;
                  var51 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var54 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxx = 6 | 112 & $this$dp$iv >> 6;
                  RowScope var175 = (RowScope)RowScopeInstance.INSTANCE;
                  var58 = 0;
                  Alignment.Vertical verticalAlignment$ivxx = Alignment.Companion.getCenterVertically();
                  $i$f$Column = 384;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$ivxx, $composer, 14 & $i$f$Column >> 3 | 112 & $i$f$Column >> 3);
                  $changed$iv$ivxxxx = 112 & $i$f$Column << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  factory$iv$iv$ivxxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxxx = 6 | 896 & $changed$iv$ivxxxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var74 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var76 = 0;
                  var78 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxxxxxx = 14 & $changed$iv$iv$ivxxxx >> 6;
                  var81 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxx = 6 | 112 & $i$f$Column >> 6;
                  var175 = (RowScope)RowScopeInstance.INSTANCE;
                  var85 = 0;
                  ImageVector var163 = CalendarTodayKt.getCalendarToday(androidx.compose.material.icons.Icons.Filled.INSTANCE);
                  long var96 = ColorKt.getBlueAccent();
                  Modifier var177 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  Modifier var167 = SizeKt.size-3ABfNKs(var177, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var163, (String)null, var167, var96, $composer, 432, 0);
                  var177 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var177, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var179 = var6.getDate();
                  String var165 = var179 + " â€¢ " + var6.getTimeSlot();
                  TextStyle var169 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var101 = ColorKt.getSlate700();
                  TextKt.Text--4IGK_g(var165, (Modifier)null, var101, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var169, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  String var141 = "Ref: " + var6.getBookingReference();
                  TextStyle var143 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var103 = ColorKt.getSlate400();
                  TextKt.Text--4IGK_g(var141, (Modifier)null, var103, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var143, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), $composer, 12607488 | 14 & $dirty >> 3, 6, 612);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var20 = $composer.endRestartGroup();
      if (var20 != null) {
         var20.updateScope(MedQCardsKt::PatientAppointmentCard$lambda$2);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedicineItemCard(@NotNull final Medicine medicine, @NotNull final Function0<Unit> onTakeToggle, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6) {
      Intrinsics.checkNotNullParameter(medicine, "medicine");
      Intrinsics.checkNotNullParameter(onTakeToggle, "onTakeToggle");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(897645337);
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(medicine) ? 4 : 2);
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onTakeToggle) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var6 & 8) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(897645337, $dirty, -1, "com.medq.app.ui.components.MedicineItemCard (MedQCards.kt:347)");
         }

         Modifier var10001 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         Shape var10003 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var10004 = Color.Companion.getWhite-0d7_KjU();
         $this$dp$iv = 1;
         $i$f$getDp = 0;
         SurfaceKt.Surface-o_FOJdg(onClick, var10001, false, var10003, var10004, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200()), (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(307820526, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(307820526, $changed, -1, "com.medq.app.ui.components.MedicineItemCard.<anonymous> (MedQCards.kt:355)");
                  }

                  Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  Modifier var3 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  Alignment.Vertical var102 = Alignment.Companion.getCenterVertically();
                  Arrangement.HorizontalOrVertical var103 = Arrangement.INSTANCE.getSpaceBetween();
                  Medicine var6 = medicine;
                  Function0 var7 = onTakeToggle;
                  int $changed$iv = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var103, var102, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$iv = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var3);
                  Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$iv);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var20 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var22 = 0;
                  int var24 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var25 = 14 & $changed$iv$iv$iv >> 6;
                  int var27 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var28 = 6 | 112 & $changed$iv >> 6;
                  RowScope $this$invoke_u24lambda_u246 = (RowScope)RowScopeInstance.INSTANCE;
                  int var31 = 0;
                  Alignment.Vertical var32 = Alignment.Companion.getCenterVertically();
                  Modifier var33 = RowScope.weight$default($this$invoke_u24lambda_u246, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  int $changed$iv = 384;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var32, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$ivxx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var33);
                  Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var47 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var49 = 0;
                  int var51 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var54 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxx = 6 | 112 & $changed$iv >> 6;
                  RowScope var172 = (RowScope)RowScopeInstance.INSTANCE;
                  int var58 = 0;
                  Modifier var173 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 40;
                  int $i$f$getDp = 0;
                  Modifier modifier$ivx = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var173, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), var6.isTakenToday() ? ColorKt.getSuccessGreenLight() : ColorKt.getBluePastel(), (Shape)null, 2, (Object)null);
                  Alignment contentAlignment$ivx = Alignment.Companion.getCenter();
                  byte $changed$ivxxxxx = 48;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$ivx, propagateMinConstraints$iv);
                  int $changed$iv$ivxxx = 112 & $changed$ivxxxxx << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                  Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var74 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var76 = 0;
                  int var78 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                  int var81 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int $changedxxxx = 6 | 112 & $changed$ivxxxxx >> 6;
                  BoxScope var174 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var85 = 0;
                  ImageVector var86 = MedicationKt.getMedication(androidx.compose.material.icons.Icons.Filled.INSTANCE);
                  long var87 = var6.isTakenToday() ? ColorKt.getSuccessGreen() : ColorKt.getBlueAccent();
                  Modifier var175 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  Modifier var91 = SizeKt.size-3ABfNKs(var175, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var86, (String)null, var91, var87, $composer, 432, 0);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var175 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var175, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $changed$ivxxxxx = 0;
                  $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivxxxxx >> 3 | 112 & $changed$ivxxxxx >> 3);
                  $changed$iv$ivxxx = 112 & $changed$ivxxxxx << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                  factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxxx = 6 | 896 & $changed$iv$ivxxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var74 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var76 = 0;
                  var78 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxxxxxx = 14 & $changed$iv$iv$ivxxx >> 6;
                  var81 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  $changedxxxx = 6 | 112 & $changed$ivxxxxx >> 6;
                  ColumnScope var177 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  var85 = 0;
                  String var168 = var6.getName();
                  TextStyle var92 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var93 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g(var168, (Modifier)null, var93, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var92, $composer, 0, 0, 65530);
                  String var178 = var6.getInstructions();
                  var168 = var178 + " â€¢ " + var6.getDosage() + " â€¢ " + var6.getTimeOfDay();
                  var92 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
                  var93 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var168, (Modifier)null, var93, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var92, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var179 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  var179 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var179, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), var6.isTakenToday() ? ColorKt.getSuccessGreenLight() : ColorKt.getWarningAmberLight(), (Shape)null, 2, (Object)null);
                  boolean var10001 = false;
                  Object var10002 = null;
                  Object var10003 = null;
                  $composer.startReplaceGroup(-2056673452);
                  boolean invalid$iv = $composer.changed(var7);
                  $changed$iv = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var119 = 0;
                  Object var10004;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10004 = it$iv;
                  } else {
                     Object var95 = null;
                     Object var96 = null;
                     boolean var97 = false;
                     Modifier var98 = var179;
                     $changed$iv$ivxx = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$6$lambda$4$lambda$3;
                     var179 = var98;
                     var10001 = var97;
                     var10002 = var96;
                     var10003 = var95;
                     $composer.updateRememberedValue(value$iv);
                     var10004 = value$iv;
                  }

                  Function0 $this$dp$ivxxx = (Function0)var10004;
                  $composer.endReplaceGroup();
                  var179 = ClickableKt.clickable-XHw0xAI$default(var179, var10001, (String)var10002, (Role)var10003, $this$dp$ivxxx, 7, (Object)null);
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  float var183 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  Modifier var108 = PaddingKt.padding-VpY3zN4(var179, var183, Dp.constructor-impl((float)$this$dp$iv));
                  $changed$iv = 0;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  invalid$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$iv);
                  $changed$iv$ivxx = 112 & $changed$iv << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var108);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $changed$iv$ivxx << 6;
                  $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxx);
                  } else {
                     $composer.useNode();
                  }

                  $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  var47 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var49 = 0;
                  var51 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var54 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  $changedxx = 6 | 112 & $changed$iv >> 6;
                  BoxScope var182 = (BoxScope)BoxScopeInstance.INSTANCE;
                  var58 = 0;
                  String var142 = var6.isTakenToday() ? "Taken âœ“" : "Pending";
                  TextStyle var146 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  long var100 = var6.isTakenToday() ? ColorKt.getSuccessGreen() : ColorKt.getWarningAmber();
                  TextKt.Text--4IGK_g(var142, (Modifier)null, var100, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var146, $composer, 0, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }

            private static final Unit invoke$lambda$6$lambda$4$lambda$3(Function0 $onTakeToggle) {
               $onTakeToggle.invoke();
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 24576 | 14 & $dirty >> 6, 6, 740);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(MedQCardsKt::MedicineItemCard$lambda$3);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void ProfileMenuItem_jB83MbM/* $FF was: ProfileMenuItem-jB83MbM*/(@NotNull ImageVector icon, @NotNull String title, @Nullable String subtitle, long textColor, long iconTint, @NotNull Function0<Unit> onClick, @Nullable Composer $composer, int $changed, int var10) {
      Intrinsics.checkNotNullParameter(icon, "icon");
      Intrinsics.checkNotNullParameter(title, "title");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(1348519938);
      int $dirty = $changed;
      if ((var10 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(icon) ? 4 : 2);
      }

      if ((var10 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(title) ? 32 : 16;
      }

      if ((var10 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(subtitle) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= (var10 & 8) == 0 && $composer.changed(textColor) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= (var10 & 16) == 0 && $composer.changed(iconTint) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 131072 : 65536;
      }

      if (($dirty & 74899) == 74898 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         $composer.startDefaults();
         if (($changed & 1) != 0 && !$composer.getDefaultsInvalid()) {
            $composer.skipToGroupEnd();
            if ((var10 & 8) != 0) {
               $dirty &= -7169;
            }

            if ((var10 & 16) != 0) {
               $dirty &= -57345;
            }
         } else {
            if ((var10 & 4) != 0) {
               subtitle = null;
            }

            if ((var10 & 8) != 0) {
               textColor = ColorKt.getSlate900();
               $dirty &= -7169;
            }

            if ((var10 & 16) != 0) {
               iconTint = ColorKt.getBlueAccent();
               $dirty &= -57345;
            }
         }

         $composer.endDefaults();
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1348519938, $dirty, -1, "com.medq.app.ui.components.ProfileMenuItem (MedQCards.kt:417)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         boolean var10001 = false;
         Object var10002 = null;
         Object var10003 = null;
         $composer.startReplaceGroup(1292794017);
         boolean invalid$iv = ($dirty & 458752) == 131072;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var18 = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var103 = null;
            Object var102 = null;
            boolean var101 = false;
            Modifier var100 = var10000;
            int var19 = 0;
            Function0 value$iv = MedQCardsKt::ProfileMenuItem_jB83MbM$lambda$5$lambda$4;
            var10000 = var100;
            var10001 = var101;
            var10002 = var102;
            var10003 = var103;
            $composer.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 var13 = (Function0)var10004;
         $composer.endReplaceGroup();
         var10000 = ClickableKt.clickable-XHw0xAI$default(var10000, var10001, (String)var10002, (Role)var10003, var13, 7, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var161 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         Modifier var12 = PaddingKt.padding-VpY3zN4(var10000, var161, Dp.constructor-impl((float)$this$dp$iv));
         Alignment.Vertical var108 = Alignment.Companion.getCenterVertically();
         Arrangement.HorizontalOrVertical $i$f$getDp = Arrangement.INSTANCE.getSpaceBetween();
         invalid$iv = (boolean)432;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)$i$f$getDp, var108, $composer, 14 & invalid$iv >> 3 | 112 & invalid$iv >> 3);
         var18 = 112 & invalid$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var12);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & var18 << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
         } else {
            $composer.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var27 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var29 = 0;
         int var31 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var32 = 14 & $changed$iv$iv$iv >> 6;
         int var34 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var35 = 6 | 112 & invalid$iv >> 6;
         RowScope $this$ProfileMenuItem_jB83MbM_u24lambda_u249 = (RowScope)RowScopeInstance.INSTANCE;
         int var38 = 0;
         Alignment.Vertical var39 = Alignment.Companion.getCenterVertically();
         Modifier var40 = RowScope.weight$default($this$ProfileMenuItem_jB83MbM_u24lambda_u249, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
         int $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var39, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var40);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
         } else {
            $composer.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var54 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var56 = 0;
         int var58 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var59 = 14 & $changed$iv$iv$iv >> 6;
         int var61 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var62 = 6 | 112 & $changed$iv >> 6;
         RowScope var152 = (RowScope)RowScopeInstance.INSTANCE;
         int var65 = 0;
         Modifier var153 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 38;
         int $i$f$getDp = 0;
         var153 = SizeKt.size-3ABfNKs(var153, Dp.constructor-impl((float)$this$dp$iv));
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var153, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.copy-wmQWz5c$default(iconTint, 0.12F, 0.0F, 0.0F, 0.0F, 14, (Object)null), (Shape)null, 2, (Object)null);
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         byte $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         boolean propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
         } else {
            $composer.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var81 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var83 = 0;
         int var85 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var88 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int $changed = 6 | 112 & $changed$iv >> 6;
         BoxScope var155 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var92 = 0;
         Modifier var156 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         Modifier var95 = SizeKt.size-3ABfNKs(var156, Dp.constructor-impl((float)$this$dp$iv));
         IconKt.Icon-ww6aTOc(icon, (String)null, var95, iconTint, $composer, 432 | 14 & $dirty | 7168 & $dirty >> 3, 0);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         var156 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 14;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var156, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         $changed$iv = 0;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         $changed$iv$iv = 112 & $changed$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         $changed$iv$iv$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(factory$iv$iv$iv);
         } else {
            $composer.useNode();
         }

         $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         var81 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var83 = 0;
         var85 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var88 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         ColumnScope var158 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         var92 = 0;
         TextStyle var149 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         TextKt.Text--4IGK_g(title, (Modifier)null, textColor, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var149, $composer, 14 & $dirty >> 3 | 896 & $dirty >> 3, 0, 65530);
         $composer.startReplaceGroup(973114135);
         if (subtitle != null) {
            var149 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
            long var96 = ColorKt.getSlate500();
            TextKt.Text--4IGK_g(subtitle, (Modifier)null, var96, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var149, $composer, 14 & $dirty >> 6, 0, 65530);
         }

         $composer.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ImageVector var116 = ArrowForwardKt.getArrowForward(Filled.INSTANCE);
         long var98 = ColorKt.getSlate400();
         Modifier var159 = (Modifier)Modifier.Companion;
         $i$f$Row = 16;
         int $i$f$getDp = 0;
         Modifier var117 = SizeKt.size-3ABfNKs(var159, Dp.constructor-impl((float)$i$f$Row));
         IconKt.Icon-ww6aTOc(var116, (String)null, var117, var98, $composer, 432, 0);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var160 = $composer.endRestartGroup();
      if (var160 != null) {
         var160.updateScope(MedQCardsKt::ProfileMenuItem_jB83MbM$lambda$10);
      }

   }

   private static final Unit QuickActionTestCard_vRFhKjU$lambda$0(String $testName, String $priceText, ImageVector $icon, long $iconBgColor, long $iconTintColor, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      QuickActionTestCard-vRFhKjU($testName, $priceText, $icon, $iconBgColor, $iconTintColor, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit DiagnosticCenterCard$lambda$1(DiagnosticCenter $center, Function0 $onBookClick, Function0 $onClick, Modifier $modifier, boolean $isSelected, int $$changed, int $$default, Composer $composer, int $force) {
      DiagnosticCenterCard($center, $onBookClick, $onClick, $modifier, $isSelected, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit PatientAppointmentCard$lambda$2(Appointment $appointment, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      PatientAppointmentCard($appointment, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MedicineItemCard$lambda$3(Medicine $medicine, Function0 $onTakeToggle, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedicineItemCard($medicine, $onTakeToggle, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit ProfileMenuItem_jB83MbM$lambda$5$lambda$4(Function0 $onClick) {
      $onClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit ProfileMenuItem_jB83MbM$lambda$10(ImageVector $icon, String $title, String $subtitle, long $textColor, long $iconTint, Function0 $onClick, int $$changed, int $$default, Composer $composer, int $force) {
      ProfileMenuItem-jB83MbM($icon, $title, $subtitle, $textColor, $iconTint, $onClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   // $FF: synthetic class
   
   public class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[AppointmentStatus.values().length];

         try {
            var0[AppointmentStatus.CONFIRMED.ordinal()] = 1;
         } catch (NoSuchFieldError var7) {
         }

         try {
            var0[AppointmentStatus.WAITING.ordinal()] = 2;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[AppointmentStatus.ARRIVED.ordinal()] = 3;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[AppointmentStatus.CHECKED_IN.ordinal()] = 4;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[AppointmentStatus.COMPLETED.ordinal()] = 5;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[AppointmentStatus.CANCELLED.ordinal()] = 6;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}

