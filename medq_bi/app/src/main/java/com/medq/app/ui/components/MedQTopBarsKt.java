package com.medq.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.layout.OffsetKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.NotificationsKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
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
import com.medq.app.R.drawable;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "MedQHospitalHeader", "centerName", "doctorName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "MedQTopBar", "title", "onBackClick", "trailingAction", "Landroidx/compose/runtime/Composable;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQTopBars.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQTopBars.kt\ncom/medq/app/ui/components/MedQTopBarsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 8 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 9 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,231:1\n149#2:232\n149#2:339\n149#2:348\n149#2:386\n149#2:387\n149#2:388\n149#2:430\n149#2:431\n149#2:432\n149#2:445\n149#2:515\n149#2:516\n149#2:562\n149#2:604\n149#2:613\n149#2:682\n99#3,3:233\n102#3:264\n99#3:302\n95#3,7:303\n102#3:338\n106#3:343\n99#3:349\n95#3,7:350\n102#3:385\n106#3:440\n106#3:444\n99#3,3:446\n102#3:477\n99#3:478\n95#3,7:479\n102#3:514\n106#3:561\n106#3:612\n99#3,3:614\n102#3:645\n99#3:646\n96#3,6:647\n102#3:681\n106#3:686\n106#3:690\n79#4,6:236\n86#4,4:251\n90#4,2:261\n79#4,6:273\n86#4,4:288\n90#4,2:298\n79#4,6:310\n86#4,4:325\n90#4,2:335\n94#4:342\n94#4:346\n79#4,6:357\n86#4,4:372\n90#4,2:382\n79#4,6:401\n86#4,4:416\n90#4,2:426\n94#4:435\n94#4:439\n94#4:443\n79#4,6:449\n86#4,4:464\n90#4,2:474\n79#4,6:486\n86#4,4:501\n90#4,2:511\n79#4,6:525\n86#4,4:540\n90#4,2:550\n94#4:556\n94#4:560\n79#4,6:575\n86#4,4:590\n90#4,2:600\n94#4:607\n94#4:611\n79#4,6:617\n86#4,4:632\n90#4,2:642\n79#4,6:653\n86#4,4:668\n90#4,2:678\n94#4:685\n94#4:689\n368#5,9:242\n377#5:263\n368#5,9:279\n377#5:300\n368#5,9:316\n377#5:337\n378#5,2:340\n378#5,2:344\n368#5,9:363\n377#5:384\n368#5,9:407\n377#5:428\n378#5,2:433\n378#5,2:437\n378#5,2:441\n368#5,9:455\n377#5:476\n368#5,9:492\n377#5:513\n368#5,9:531\n377#5:552\n378#5,2:554\n378#5,2:558\n368#5,9:581\n377#5:602\n378#5,2:605\n378#5,2:609\n368#5,9:623\n377#5:644\n368#5,9:659\n377#5:680\n378#5,2:683\n378#5,2:687\n4034#6,6:255\n4034#6,6:292\n4034#6,6:329\n4034#6,6:376\n4034#6,6:420\n4034#6,6:468\n4034#6,6:505\n4034#6,6:544\n4034#6,6:594\n4034#6,6:636\n4034#6,6:672\n86#7:265\n82#7,7:266\n89#7:301\n93#7:347\n86#7:517\n82#7,7:518\n89#7:553\n93#7:557\n1225#8,6:389\n1225#8,6:563\n71#9:395\n69#9,5:396\n74#9:429\n78#9:436\n71#9:569\n69#9,5:570\n74#9:603\n78#9:608\n*S KotlinDebug\n*F\n+ 1 MedQTopBars.kt\ncom/medq/app/ui/components/MedQTopBarsKt\n*L\n37#1:232\n56#1:339\n63#1:348\n68#1:386\n70#1:387\n97#1:388\n107#1:430\n112#1:431\n114#1:432\n133#1:445\n142#1:515\n145#1:516\n173#1:562\n183#1:604\n199#1:613\n215#1:682\n34#1:233,3\n34#1:264\n47#1:302\n47#1:303,7\n47#1:338\n47#1:343\n61#1:349\n61#1:350,7\n61#1:385\n61#1:440\n34#1:444\n130#1:446,3\n130#1:477\n137#1:478\n137#1:479,7\n137#1:514\n137#1:561\n130#1:612\n196#1:614,3\n196#1:645\n203#1:646\n203#1:647,6\n203#1:681\n203#1:686\n196#1:690\n34#1:236,6\n34#1:251,4\n34#1:261,2\n41#1:273,6\n41#1:288,4\n41#1:298,2\n47#1:310,6\n47#1:325,4\n47#1:335,2\n47#1:342\n41#1:346\n61#1:357,6\n61#1:372,4\n61#1:382,2\n95#1:401,6\n95#1:416,4\n95#1:426,2\n95#1:435\n61#1:439\n34#1:443\n130#1:449,6\n130#1:464,4\n130#1:474,2\n137#1:486,6\n137#1:501,4\n137#1:511,2\n146#1:525,6\n146#1:540,4\n146#1:550,2\n146#1:556\n137#1:560\n171#1:575,6\n171#1:590,4\n171#1:600,2\n171#1:607\n130#1:611\n196#1:617,6\n196#1:632,4\n196#1:642,2\n203#1:653,6\n203#1:668,4\n203#1:678,2\n203#1:685\n196#1:689\n34#1:242,9\n34#1:263\n41#1:279,9\n41#1:300\n47#1:316,9\n47#1:337\n47#1:340,2\n41#1:344,2\n61#1:363,9\n61#1:384\n95#1:407,9\n95#1:428\n95#1:433,2\n61#1:437,2\n34#1:441,2\n130#1:455,9\n130#1:476\n137#1:492,9\n137#1:513\n146#1:531,9\n146#1:552\n146#1:554,2\n137#1:558,2\n171#1:581,9\n171#1:602\n171#1:605,2\n130#1:609,2\n196#1:623,9\n196#1:644\n203#1:659,9\n203#1:680\n203#1:683,2\n196#1:687,2\n34#1:255,6\n41#1:292,6\n47#1:329,6\n61#1:376,6\n95#1:420,6\n130#1:468,6\n137#1:505,6\n146#1:544,6\n171#1:594,6\n196#1:636,6\n203#1:672,6\n41#1:265\n41#1:266,7\n41#1:301\n41#1:347\n146#1:517\n146#1:518,7\n146#1:553\n146#1:557\n100#1:389,6\n176#1:563,6\n95#1:395\n95#1:396,5\n95#1:429\n95#1:436\n171#1:569\n171#1:570,5\n171#1:603\n171#1:608\n*E\n"})
public final class MedQTopBarsKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQPatientHeader(@NotNull String userName, @NotNull Function0<Unit> onNotificationClick, @NotNull Function0<Unit> onAskMedQClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6) {
      Intrinsics.checkNotNullParameter(userName, "userName");
      Intrinsics.checkNotNullParameter(onNotificationClick, "onNotificationClick");
      Intrinsics.checkNotNullParameter(onAskMedQClick, "onAskMedQClick");
      $composer = $composer.startRestartGroup(1119965380);
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(userName) ? 4 : 2);
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onNotificationClick) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onAskMedQClick) ? 256 : 128;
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
            ComposerKt.traceEventStart(1119965380, $dirty, -1, "com.medq.app.ui.components.MedQPatientHeader (MedQTopBars.kt:32)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         int var23 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var25 = 0;
         int var27 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var28 = 14 & $changed$iv$iv$iv >> 6;
         int var30 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var31 = 6 | 112 & $changed$iv >> 6;
         RowScope var185 = (RowScope)RowScopeInstance.INSTANCE;
         int var34 = 0;
         int $i$f$getDp = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
         int $changed$iv$iv = 112 & $i$f$getDp << 3;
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
         int var50 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var52 = 0;
         int var54 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var57 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int $changed = 6 | 112 & $i$f$getDp >> 6;
         ColumnScope var186 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var61 = 0;
         TextStyle var62 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
         long var63 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g("Good morning,", (Modifier)null, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var62, $composer, 6, 0, 65530);
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         int $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $i$f$Layout = 6 | 896 & $changed$iv$iv << 6;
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
         int var79 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var81 = 0;
         int var83 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $i$f$Layout >> 6;
         int var86 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var87 = 6 | 112 & $changed$iv >> 6;
         RowScope var187 = (RowScope)RowScopeInstance.INSTANCE;
         int var90 = 0;
         TextStyle var91 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall();
         FontWeight var92 = FontWeight.Companion.getBold();
         long var93 = TextUnitKt.getSp(20);
         TextStyle var95 = TextStyle.copy-p1EtxEg$default(var91, 0L, var93, var92, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         long var96 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g(userName, (Modifier)null, var96, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var95, $composer, 14 & $dirty, 0, 65530);
         Modifier var188 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var188, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextKt.Text--4IGK_g("â˜€ï¸", (Modifier)null, 0L, TextUnitKt.getSp(18), (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 3078, 0, 131062);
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
         Alignment.Vertical var119 = Alignment.Companion.getCenterVertically();
         int $this$dp$iv = 10;
         $i$f$getDp = 0;
         Arrangement.HorizontalOrVertical var120 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         $i$f$getDp = 432;
         $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var120, var119, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
         $changed$iv$iv = 112 & $i$f$getDp << 3;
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
         var50 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var52 = 0;
         var54 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var57 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         $changed = 6 | 112 & $i$f$getDp >> 6;
         RowScope var189 = (RowScope)RowScopeInstance.INSTANCE;
         var61 = 0;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         RoundedCornerShape var99 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         long var100 = ColorKt.getBluePastel();
         Modifier var190 = (Modifier)Modifier.Companion;
         $i$f$Row = 36;
         int $i$f$getDp = 0;
         Modifier $i$f$cache = SizeKt.height-3ABfNKs(var190, Dp.constructor-impl((float)$i$f$Row));
         SurfaceKt.Surface-o_FOJdg(onAskMedQClick, $i$f$cache, false, (Shape)var99, var100, 0L, 0.0F, 0.0F, (BorderStroke)null, (MutableInteractionSource)null, ComposableSingletons$MedQTopBarsKt.INSTANCE.getLambda-1$app_release(), $composer, 48 | 14 & $dirty >> 6, 6, 996);
         var190 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 40;
         $this$dp$iv = 0;
         var190 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var190, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         boolean var196 = false;
         Object var10002 = null;
         Object var10003 = null;
         $composer.startReplaceGroup(-103282755);
         $i$f$getDp = ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         $i$f$getDp = 0;
         Object var10004;
         if (!$i$f$getDp && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var154 = null;
            Object var155 = null;
            compositeKeyHash$iv$iv = 0;
            Modifier var157 = var190;
            int var158 = 0;
            factory$iv$iv$iv = MedQTopBarsKt::MedQPatientHeader$lambda$6$lambda$5$lambda$3$lambda$2;
            var190 = var157;
            var196 = (boolean)compositeKeyHash$iv$iv;
            var10002 = var155;
            var10003 = var154;
            $composer.updateRememberedValue(factory$iv$iv$iv);
            var10004 = factory$iv$iv$iv;
         }

         Function0 var178 = (Function0)var10004;
         $composer.endReplaceGroup();
         Modifier var179 = ClickableKt.clickable-XHw0xAI$default(var190, var196, (String)var10002, (Role)var10003, var178, 7, (Object)null);
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         $i$f$cache = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         $i$f$getDp = 0;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, (boolean)$i$f$getDp);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         $i$f$ReusableComposeNode = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var179);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         var81 = 6 | 896 & $changed$iv$iv << 6;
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
         $changed$iv = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var86 = 0;
         int $composer = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), $i$f$ReusableComposeNode)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue($i$f$ReusableComposeNode);
            $this$Layout_u24lambda_u240$iv$iv.apply($i$f$ReusableComposeNode, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $this$MedQPatientHeader_u24lambda_u246_u24lambda_u241_u24lambda_u240 = 14 & var81 >> 6;
         $i$f$getDp = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var172 = 6 | 112 & $i$f$cache >> 6;
         BoxScope $this$MedQPatientHeader_u24lambda_u246_u24lambda_u245_u24lambda_u244 = (BoxScope)BoxScopeInstance.INSTANCE;
         $this$dp$iv = 0;
         ImageVector var104 = NotificationsKt.getNotifications(Filled.INSTANCE);
         long var105 = ColorKt.getSlate700();
         var190 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         Modifier var109 = SizeKt.size-3ABfNKs(var190, Dp.constructor-impl((float)$this$dp$iv));
         IconKt.Icon-ww6aTOc(var104, "Notifications", var109, var105, $composer, 432, 0);
         Modifier var197 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         var190 = $this$MedQPatientHeader_u24lambda_u246_u24lambda_u245_u24lambda_u244.align(SizeKt.size-3ABfNKs(var197, Dp.constructor-impl((float)$this$dp$iv)), Alignment.Companion.getTopEnd());
         $this$dp$iv = -8;
         $i$f$getDp = 0;
         float var198 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 8;
         $i$f$getDp = 0;
         BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(OffsetKt.offset-VpY3zN4(var190, var198, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getDangerRed(), (Shape)null, 2, (Object)null), $composer, 0);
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
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var195 = $composer.endRestartGroup();
      if (var195 != null) {
         var195.updateScope(MedQTopBarsKt::MedQPatientHeader$lambda$7);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQHospitalHeader(@NotNull String centerName, @NotNull String doctorName, @NotNull Function0<Unit> onNotificationClick, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6) {
      Intrinsics.checkNotNullParameter(centerName, "centerName");
      Intrinsics.checkNotNullParameter(doctorName, "doctorName");
      Intrinsics.checkNotNullParameter(onNotificationClick, "onNotificationClick");
      $composer = $composer.startRestartGroup(-1249075988);
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(centerName) ? 4 : 2);
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(doctorName) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onNotificationClick) ? 256 : 128;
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
            ComposerKt.traceEventStart(-1249075988, $dirty, -1, "com.medq.app.ui.components.MedQHospitalHeader (MedQTopBars.kt:128)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         int var23 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var25 = 0;
         int var27 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var28 = 14 & $changed$iv$iv$iv >> 6;
         int var30 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var31 = 6 | 112 & $changed$iv >> 6;
         RowScope var154 = (RowScope)RowScopeInstance.INSTANCE;
         int var34 = 0;
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         int $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         int var50 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var52 = 0;
         int var54 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var57 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int $changed = 6 | 112 & $changed$iv >> 6;
         var154 = (RowScope)RowScopeInstance.INSTANCE;
         int var61 = 0;
         Painter var156 = PainterResources_androidKt.painterResource(drawable.ic_doctor_avatar, $composer, 0);
         Modifier var10002 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 44;
         int $i$f$getDp = 0;
         ImageKt.Image(var156, doctorName, ClipKt.clip(SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 112 & $dirty, 120);
         Modifier var157 = (Modifier)Modifier.Companion;
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var157, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         byte $changed$iv = 0;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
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
         int var77 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var79 = 0;
         int var81 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var82 = 14 & $changed$iv$iv$iv >> 6;
         int var84 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var85 = 6 | 112 & $changed$iv >> 6;
         ColumnScope var158 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var88 = 0;
         TextStyle var89 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         FontWeight var90 = FontWeight.Companion.getMedium();
         long var91 = TextUnitKt.getSp(11);
         TextStyle var93 = TextStyle.copy-p1EtxEg$default(var89, 0L, var91, var90, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         long var94 = ColorKt.getBlueAccent();
         TextKt.Text--4IGK_g(centerName, (Modifier)null, var94, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var93, $composer, 14 & $dirty, 0, 65530);
         var89 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge();
         var90 = FontWeight.Companion.getBold();
         var91 = TextUnitKt.getSp(18);
         var93 = TextStyle.copy-p1EtxEg$default(var89, 0L, var91, var90, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         var94 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g(doctorName, (Modifier)null, var94, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var93, $composer, 14 & $dirty >> 3, 0, 65530);
         var93 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(11), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
         var94 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g("Let's keep care moving", (Modifier)null, var94, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var93, $composer, 6, 0, 65530);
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
         Modifier var159 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 40;
         int $i$f$getDp = 0;
         var159 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var159, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         boolean var164 = false;
         Object var165 = null;
         Object var10003 = null;
         $composer.startReplaceGroup(603825227);
         boolean invalid$iv = ($dirty & 896) == 256;
         $changed$iv = 0;
         Object it$iv = $composer.rememberedValue();
         int var119 = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var96 = null;
            Object var97 = null;
            boolean var98 = false;
            Modifier var99 = var159;
            $changed$iv$iv = 0;
            Function0 value$iv = MedQTopBarsKt::MedQHospitalHeader$lambda$13$lambda$11$lambda$10;
            var159 = var99;
            var164 = var98;
            var165 = var97;
            var10003 = var96;
            $composer.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 modifier$iv = (Function0)var10004;
         $composer.endReplaceGroup();
         Modifier var116 = ClickableKt.clickable-XHw0xAI$default(var159, var164, (String)var165, (Role)var10003, modifier$iv, 7, (Object)null);
         Alignment $this$cache$iv = Alignment.Companion.getCenter();
         $changed$iv = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy($this$cache$iv, invalid$iv);
         $changed$iv$iv = 112 & $changed$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var116);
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
         var50 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var52 = 0;
         var54 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var57 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         BoxScope var161 = (BoxScope)BoxScopeInstance.INSTANCE;
         var61 = 0;
         ImageVector var141 = NotificationsKt.getNotifications(Filled.INSTANCE);
         long var101 = ColorKt.getSlate700();
         Modifier var162 = (Modifier)Modifier.Companion;
         $i$f$Column = 22;
         int $i$f$getDp = 0;
         Modifier var146 = SizeKt.size-3ABfNKs(var162, Dp.constructor-impl((float)$i$f$Column));
         IconKt.Icon-ww6aTOc(var141, "Notifications", var146, var101, $composer, 432, 0);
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

      ScopeUpdateScope var163 = $composer.endRestartGroup();
      if (var163 != null) {
         var163.updateScope(MedQTopBarsKt::MedQHospitalHeader$lambda$14);
      }

   }

   @Composable
   @ComposableInferredTarget(
      scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
   )
   public static final void MedQTopBar(@NotNull String title, @Nullable Function0<Unit> onBackClick, @Nullable Function2<? super Composer, ? super Integer, Unit> trailingAction, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var6) {
      Intrinsics.checkNotNullParameter(title, "title");
      $composer = $composer.startRestartGroup(1857335235);
      int $dirty = $changed;
      if ((var6 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(title) ? 4 : 2);
      }

      if ((var6 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBackClick) ? 32 : 16;
      }

      if ((var6 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(trailingAction) ? 256 : 128;
      }

      if ((var6 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(modifier) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var6 & 2) != 0) {
            onBackClick = null;
         }

         if ((var6 & 4) != 0) {
            trailingAction = null;
         }

         if ((var6 & 8) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1857335235, $dirty, -1, "com.medq.app.ui.components.MedQTopBar (MedQTopBars.kt:194)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         float var10001 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier var8 = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
         Alignment.Vertical var71 = Alignment.Companion.getCenterVertically();
         Arrangement.HorizontalOrVertical var73 = Arrangement.INSTANCE.getSpaceBetween();
         short $changed$iv = 432;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var73, var71, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var8);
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
         int var23 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var25 = 0;
         int var27 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var28 = 14 & $changed$iv$iv$iv >> 6;
         int var30 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var31 = 6 | 112 & $changed$iv >> 6;
         RowScope $this$MedQTopBar_u24lambda_u2416 = (RowScope)RowScopeInstance.INSTANCE;
         int var34 = 0;
         Alignment.Vertical var35 = Alignment.Companion.getCenterVertically();
         Modifier var36 = RowScope.weight$default($this$MedQTopBar_u24lambda_u2416, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, var35, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var36);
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
         int var50 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var52 = 0;
         int var54 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var55 = 14 & $changed$iv$iv$iv >> 6;
         int var57 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var58 = 6 | 112 & $changed$iv >> 6;
         RowScope var76 = (RowScope)RowScopeInstance.INSTANCE;
         int var61 = 0;
         $composer.startReplaceGroup(1576429286);
         if (onBackClick != null) {
            IconButtonKt.IconButton(onBackClick, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$MedQTopBarsKt.INSTANCE.getLambda-2$app_release(), $composer, 196608 | 14 & $dirty >> 3, 30);
            Modifier var77 = (Modifier)Modifier.Companion;
            int $this$dp$iv = 4;
            int $i$f$getDp = 0;
            SpacerKt.Spacer(SizeKt.width-3ABfNKs(var77, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         }

         $composer.endReplaceGroup();
         TextStyle var75 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleLarge();
         FontWeight var64 = FontWeight.Companion.getBold();
         long var65 = TextUnitKt.getSp(18);
         TextStyle var74 = TextStyle.copy-p1EtxEg$default(var75, 0L, var65, var64, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         long var67 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g(title, (Modifier)null, var67, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var74, $composer, 14 & $dirty, 0, 65530);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.startReplaceGroup(2119314605);
         if (trailingAction != null) {
            trailingAction.invoke($composer, 14 & $dirty >> 6);
         }

         $composer.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var78 = $composer.endRestartGroup();
      if (var78 != null) {
         var78.updateScope(MedQTopBarsKt::MedQTopBar$lambda$17);
      }

   }

   private static final Unit MedQPatientHeader$lambda$6$lambda$5$lambda$3$lambda$2(Function0 $onNotificationClick) {
      $onNotificationClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit MedQPatientHeader$lambda$7(String $userName, Function0 $onNotificationClick, Function0 $onAskMedQClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedQPatientHeader($userName, $onNotificationClick, $onAskMedQClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MedQHospitalHeader$lambda$13$lambda$11$lambda$10(Function0 $onNotificationClick) {
      $onNotificationClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit MedQHospitalHeader$lambda$14(String $centerName, String $doctorName, Function0 $onNotificationClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedQHospitalHeader($centerName, $doctorName, $onNotificationClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MedQTopBar$lambda$17(String $title, Function0 $onBackClick, Function2 $trailingAction, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedQTopBar($title, $onBackClick, $trailingAction, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

