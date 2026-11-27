package com.medq.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.CanvasKt;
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
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.PathEffect;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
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
import com.medq.app.ui.theme.ColorKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.Nullable;

V", "TestsDistributionChart", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQCharts.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQCharts.kt\ncom/medq/app/ui/components/MedQChartsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n+ 7 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 8 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 9 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 10 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,289:1\n149#2:290\n149#2:291\n149#2:364\n149#2:365\n149#2:412\n149#2:458\n149#2:459\n149#2:496\n149#2:529\n149#2:616\n149#2:655\n149#2:693\n149#2:694\n86#3:292\n83#3,6:293\n89#3:327\n93#3:457\n86#3:460\n83#3,6:461\n89#3:495\n86#3:571\n82#3,7:572\n89#3:607\n93#3:611\n86#3:617\n82#3,7:618\n89#3:653\n93#3:703\n93#3:711\n79#4,6:299\n86#4,4:314\n90#4,2:324\n79#4,6:331\n86#4,4:346\n90#4,2:356\n94#4:362\n79#4,6:373\n86#4,4:388\n90#4,2:398\n94#4:410\n79#4,6:419\n86#4,4:434\n90#4,2:444\n94#4:452\n94#4:456\n79#4,6:467\n86#4,4:482\n90#4,2:492\n79#4,6:500\n86#4,4:515\n90#4,2:525\n79#4,6:536\n86#4,4:551\n90#4,2:561\n79#4,6:579\n86#4,4:594\n90#4,2:604\n94#4:610\n94#4:614\n79#4,6:625\n86#4,4:640\n90#4,2:650\n79#4,6:664\n86#4,4:679\n90#4,2:689\n94#4:697\n94#4:702\n94#4:706\n94#4:710\n368#5,9:305\n377#5:326\n368#5,9:337\n377#5:358\n378#5,2:360\n368#5,9:379\n377#5:400\n378#5,2:408\n368#5,9:425\n377#5:446\n378#5,2:450\n378#5,2:454\n368#5,9:473\n377#5:494\n368#5,9:506\n377#5:527\n368#5,9:542\n377#5:563\n368#5,9:585\n377#5:606\n378#5,2:608\n378#5,2:612\n368#5,9:631\n377#5:652\n368#5,9:670\n377#5:691\n378#5,2:695\n378#5,2:700\n378#5,2:704\n378#5,2:708\n4034#6,6:318\n4034#6,6:350\n4034#6,6:392\n4034#6,6:438\n4034#6,6:486\n4034#6,6:519\n4034#6,6:555\n4034#6,6:598\n4034#6,6:644\n4034#6,6:683\n99#7,3:328\n102#7:359\n106#7:363\n99#7:413\n97#7,5:414\n102#7:447\n106#7:453\n99#7,3:497\n102#7:528\n99#7:656\n95#7,7:657\n102#7:692\n106#7:698\n106#7:707\n71#8:366\n68#8,6:367\n74#8:401\n78#8:411\n71#8:530\n69#8,5:531\n74#8:564\n78#8:615\n1225#9,6:402\n1225#9,6:565\n1863#10,2:448\n1863#10:654\n1864#10:699\n1863#10,2:712\n1872#10,3:714\n1863#10,2:717\n1863#10,2:719\n*S KotlinDebug\n*F\n+ 1 MedQCharts.kt\ncom/medq/app/ui/components/MedQChartsKt\n*L\n44#1:290\n46#1:291\n65#1:364\n70#1:365\n156#1:412\n191#1:458\n193#1:459\n201#1:496\n210#1:529\n257#1:616\n261#1:655\n265#1:693\n273#1:694\n41#1:292\n41#1:293,6\n41#1:327\n41#1:457\n188#1:460\n188#1:461,6\n188#1:495\n234#1:571\n234#1:572,7\n234#1:607\n234#1:611\n257#1:617\n257#1:618,7\n257#1:653\n257#1:703\n188#1:711\n41#1:299,6\n41#1:314,4\n41#1:324,2\n48#1:331,6\n48#1:346,4\n48#1:356,2\n48#1:362\n67#1:373,6\n67#1:388,4\n67#1:398,2\n67#1:410\n153#1:419,6\n153#1:434,4\n153#1:444,2\n153#1:452\n41#1:456\n188#1:467,6\n188#1:482,4\n188#1:492,2\n203#1:500,6\n203#1:515,4\n203#1:525,2\n209#1:536,6\n209#1:551,4\n209#1:561,2\n234#1:579,6\n234#1:594,4\n234#1:604,2\n234#1:610\n209#1:614\n257#1:625,6\n257#1:640,4\n257#1:650,2\n259#1:664,6\n259#1:679,4\n259#1:689,2\n259#1:697\n257#1:702\n203#1:706\n188#1:710\n41#1:305,9\n41#1:326\n48#1:337,9\n48#1:358\n48#1:360,2\n67#1:379,9\n67#1:400\n67#1:408,2\n153#1:425,9\n153#1:446\n153#1:450,2\n41#1:454,2\n188#1:473,9\n188#1:494\n203#1:506,9\n203#1:527\n209#1:542,9\n209#1:563\n234#1:585,9\n234#1:606\n234#1:608,2\n209#1:612,2\n257#1:631,9\n257#1:652\n259#1:670,9\n259#1:691\n259#1:695,2\n257#1:700,2\n203#1:704,2\n188#1:708,2\n41#1:318,6\n48#1:350,6\n67#1:392,6\n153#1:438,6\n188#1:486,6\n203#1:519,6\n209#1:555,6\n234#1:598,6\n257#1:644,6\n259#1:683,6\n48#1:328,3\n48#1:359\n48#1:363\n153#1:413\n153#1:414,5\n153#1:447\n153#1:453\n203#1:497,3\n203#1:528\n259#1:656\n259#1:657,7\n259#1:692\n259#1:698\n203#1:707\n67#1:366\n67#1:367,6\n67#1:401\n67#1:411\n209#1:530\n209#1:531,5\n209#1:564\n209#1:615\n72#1:402,6\n213#1:565,6\n159#1:448,2\n258#1:654\n258#1:699\n80#1:712,2\n94#1:714,3\n134#1:717,2\n218#1:719,2\n*E\n"})
public final class MedQChartsKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void AppointmentsTrendChart(@Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(-856675307);
      int $dirty = $changed;
      if ((var3 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(modifier) ? 4 : 2);
      }

      if (($dirty & 3) == 2 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var3 & 1) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-856675307, $dirty, -1, "com.medq.app.ui.components.AppointmentsTrendChart (MedQCharts.kt:27)");
         }

         Pair[] var6 = new Pair[]{TuplesKt.to(0.0F, 10.0F), TuplesKt.to(5.0F, 25.0F), TuplesKt.to(10.0F, 45.0F), TuplesKt.to(15.0F, 70.0F), TuplesKt.to(20.0F, 110.0F), TuplesKt.to(25.0F, 150.0F), TuplesKt.to(30.0F, 180.0F)};
         List points = CollectionsKt.listOf(var6);
         float maxValue = 200.0F;
         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         byte $changed$iv = 0;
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
         ColumnScope var143 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var33 = 0;
         Modifier modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         short $changed$iv = 438;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var56 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int $changed = 6 | 112 & $changed$iv >> 6;
         RowScope var144 = (RowScope)RowScopeInstance.INSTANCE;
         int var60 = 0;
         TextStyle var61 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         long var62 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g("Appointments Trend", (Modifier)null, var62, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var61, $composer, 390, 0, 65530);
         var61 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, 0L, FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         var62 = ColorKt.getBlueAccent();
         TextKt.Text--4IGK_g("Last 30 Days >", (Modifier)null, var62, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var61, $composer, 390, 0, 65530);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var145 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var145, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         var145 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $this$dp$iv = 160;
         $i$f$getDp = 0;
         Modifier modifier$iv = SizeKt.height-3ABfNKs(var145, Dp.constructor-impl((float)$this$dp$iv));
         $changed$iv = 6;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         boolean propagateMinConstraints$iv = false;
         measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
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
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var56 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         BoxScope var147 = (BoxScope)BoxScopeInstance.INSTANCE;
         var60 = 0;
         Modifier var148 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $composer.startReplaceGroup(-1976822552);
         boolean invalid$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var67 = 0;
         Object var152;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var68 = var148;
            int var69 = 0;
            Function1 var10001 = MedQChartsKt::AppointmentsTrendChart$lambda$9$lambda$6$lambda$5$lambda$4;
            var148 = var68;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var152 = value$iv;
         } else {
            var152 = it$iv;
         }

         Function1 var71 = (Function1)var152;
         $composer.endReplaceGroup();
         CanvasKt.Canvas(var148, var71, $composer, 54);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         var148 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-qDBjuR0$default(var148, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 0.0F, 14, (Object)null);
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         $changed$iv = 54;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var56 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         Composer $composer = $composer;
         RowScope var150 = (RowScope)RowScopeInstance.INSTANCE;
         var60 = 0;
         $composer.startReplaceGroup(-1976719455);
         String[] var133 = new String[]{"0", "5", "10", "15", "20", "25", "30"};
         Iterable $this$forEach$iv = (Iterable)CollectionsKt.listOf(var133);
         invalid$iv = (boolean)0;

         for(Object element$iv : $this$forEach$iv) {
            String label = (String)element$iv;
            int var140 = 0;
            TextStyle var141 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
            long var72 = ColorKt.getSlate400();
            TextKt.Text--4IGK_g(label, (Modifier)null, var72, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var141, $composer, 384, 0, 65530);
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
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var151 = $composer.endRestartGroup();
      if (var151 != null) {
         var151.updateScope(MedQChartsKt::AppointmentsTrendChart$lambda$10);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void TestsDistributionChart(@Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var3) {
      $composer = $composer.startRestartGroup(523168665);
      int $dirty = $changed;
      if ((var3 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(modifier) ? 4 : 2);
      }

      if (($dirty & 3) == 2 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var3 & 1) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(523168665, $dirty, -1, "com.medq.app.ui.components.TestsDistributionChart (MedQCharts.kt:178)");
         }

         DonutSlice[] var6 = new DonutSlice[]{new DonutSlice("MRI", 35, ColorKt.getNavyPrimary(), (DefaultConstructorMarker)null), new DonutSlice("CT Scan", 25, ColorKt.getBlueAccent(), (DefaultConstructorMarker)null), new DonutSlice("X-Ray", 20, ColorKt.getBlueSky(), (DefaultConstructorMarker)null), new DonutSlice("Ultrasound", 15, ColorKt.getBlueLight(), (DefaultConstructorMarker)null), new DonutSlice("Others", 5, androidx.compose.ui.graphics.ColorKt.Color(4291548641L), (DefaultConstructorMarker)null)};
         List slices = CollectionsKt.listOf(var6);
         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         var10000 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         Modifier var140 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         byte $changed$iv = 0;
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
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var140);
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
         int var21 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var23 = 0;
         int var25 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var26 = 14 & $changed$iv$iv$iv >> 6;
         int var28 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var29 = 6 | 112 & $changed$iv >> 6;
         ColumnScope var216 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var32 = 0;
         TextStyle var33 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         long var34 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g("Tests Distribution", (Modifier)null, var34, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var33, $composer, 390, 0, 65530);
         Modifier var217 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 16;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var217, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Modifier var144 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Alignment.Vertical var145 = Alignment.Companion.getCenterVertically();
         Arrangement.HorizontalOrVertical var37 = Arrangement.INSTANCE.getSpaceAround();
         short $changed$iv = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var37, var145, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         int $changed$iv$iv = 112 & $changed$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var144);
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
         RowScope var218 = (RowScope)RowScopeInstance.INSTANCE;
         int var61 = 0;
         Modifier var219 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 140;
         int $i$f$getDp = 0;
         Modifier modifier$iv = SizeKt.size-3ABfNKs(var219, Dp.constructor-impl((float)$this$dp$iv));
         Alignment contentAlignment$iv = Alignment.Companion.getCenter();
         int $changed$iv = 54;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         boolean propagateMinConstraints$iv = (boolean)0;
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
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var84 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int $changed = 6 | 112 & $changed$iv >> 6;
         BoxScope var220 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var88 = 0;
         Modifier var221 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $composer.startReplaceGroup(-1727426255);
         boolean invalid$iv = $composer.changed(slices);
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var93 = 0;
         Object var228;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var228 = it$iv;
         } else {
            Modifier var94 = var221;
            int var95 = 0;
            Function1 var10001 = MedQChartsKt::TestsDistributionChart$lambda$20$lambda$19$lambda$15$lambda$13$lambda$12;
            var221 = var94;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var228 = value$iv;
         }

         Function1 var97 = (Function1)var228;
         $composer.endReplaceGroup();
         CanvasKt.Canvas(var221, var97, $composer, 6);
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         $i$f$cache = 384;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Modifier modifier$iv = (Modifier)Modifier.Companion;
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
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
         int var105 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var107 = 0;
         int var109 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $i$f$Layout >> 6;
         int var112 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var113 = 6 | 112 & $i$f$cache >> 6;
         ColumnScope var222 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var116 = 0;
         TextStyle var117 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(10), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
         long var118 = ColorKt.getSlate400();
         TextKt.Text--4IGK_g("Total", (Modifier)null, var118, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var117, $composer, 390, 0, 65530);
         TextStyle var120 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
         FontWeight var121 = FontWeight.Companion.getBold();
         long var122 = TextUnitKt.getSp(15);
         var117 = TextStyle.copy-p1EtxEg$default(var120, 0L, var122, var121, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         var118 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g("1,280", (Modifier)null, var118, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var117, $composer, 390, 0, 65530);
         var117 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall(), 0L, TextUnitKt.getSp(9), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
         var118 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g("Tests", (Modifier)null, var118, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var117, $composer, 390, 0, 65530);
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
         int $this$dp$iv = 8;
         propagateMinConstraints$iv = (boolean)0;
         Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         $changed$iv = 48;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         modifier$iv = (Modifier)Modifier.Companion;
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
         var77 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var79 = 0;
         var81 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var84 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         Composer $composer = $composer;
         var222 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         var88 = 0;
         $composer.startReplaceGroup(-1727366327);
         Iterable $this$forEach$iv = (Iterable)slices;
         int $i$f$forEach = 0;

         for(Object element$iv : $this$forEach$iv) {
            DonutSlice slice = (DonutSlice)element$iv;
            int var182 = 0;
            Alignment.Vertical var184 = Alignment.Companion.getCenterVertically();
            $i$f$Layout = 8;
            int $i$f$getDp = 0;
            Arrangement.HorizontalOrVertical var191 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$Layout));
            $i$f$getDp = 432;
            int $i$f$Row = 0;
            ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
            Modifier modifier$iv = (Modifier)Modifier.Companion;
            MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var191, var184, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
            int $changed$iv$iv = 112 & $i$f$getDp << 3;
            $i$f$Layout = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
            $i$f$ReusableComposeNode = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
            CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
            Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
            Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
            var107 = 6 | 896 & $changed$iv$iv << 6;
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
            var112 = 0;
            int $composer = 0;
            if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), $i$f$ReusableComposeNode)) {
               $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue($i$f$ReusableComposeNode);
               $this$Layout_u24lambda_u240$iv$iv.apply($i$f$ReusableComposeNode, block$iv$iv$iv);
            }

            Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
            int $this$TestsDistributionChart_u24lambda_u2420_u24lambda_u2419_u24lambda_u2415_u24lambda_u2414 = 14 & var107 >> 6;
            int var206 = 0;
            ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
            int var124 = 6 | 112 & $i$f$getDp >> 6;
            RowScope var224 = (RowScope)RowScopeInstance.INSTANCE;
            int var209 = 0;
            Modifier var225 = (Modifier)Modifier.Companion;
            int $this$dp$iv = 10;
            int $i$f$getDp = 0;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var225, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), slice.getColor-0d7_KjU(), (Shape)null, 2, (Object)null), $composer, 0);
            String var210 = slice.getLabel();
            TextStyle var212 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(12), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
            long var128 = ColorKt.getSlate700();
            var225 = (Modifier)Modifier.Companion;
            int $this$dp$iv = 75;
            int $i$f$getDp = 0;
            Modifier var132 = SizeKt.width-3ABfNKs(var225, Dp.constructor-impl((float)$this$dp$iv));
            TextKt.Text--4IGK_g(var210, var132, var128, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var212, $composer, 432, 0, 65528);
            var210 = slice.getPercentage() + "%";
            TextStyle var133 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
            FontWeight var134 = FontWeight.Companion.getBold();
            long var135 = TextUnitKt.getSp(12);
            var212 = TextStyle.copy-p1EtxEg$default(var133, 0L, var135, var134, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
            var128 = ColorKt.getSlate900();
            TextKt.Text--4IGK_g(var210, (Modifier)null, var128, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var212, $composer, 384, 0, 65530);
            ComposerKt.sourceInformationMarkerEnd($composer);
            $composer.endNode();
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
            ComposerKt.sourceInformationMarkerEnd($composer);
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
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var227 = $composer.endRestartGroup();
      if (var227 != null) {
         var227.updateScope(MedQChartsKt::TestsDistributionChart$lambda$21);
      }

   }

   private static final Unit AppointmentsTrendChart$lambda$9$lambda$6$lambda$5$lambda$4(List $points, float $maxValue, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float width = Size.getWidth-impl($this$Canvas.getSize-NH-jbRc());
      float height = Size.getHeight-impl($this$Canvas.getSize-NH-jbRc()) - 24.0F;
      float paddingLeft = 32.0F;
      float chartWidth = width - paddingLeft;
      Integer[] var8 = new Integer[]{0, 50, 100, 150, 200};
      List ySteps = CollectionsKt.listOf(var8);
      Iterable $this$forEach$iv = (Iterable)ySteps;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         int stepVal = ((Number)element$iv).intValue();
         int var13 = 0;
         float yPos = height - (float)stepVal / $maxValue * height;
         DrawScope.drawLine-NGM6Ib0$default($this$Canvas, androidx.compose.ui.graphics.ColorKt.Color(4294047225L), OffsetKt.Offset(paddingLeft, yPos), OffsetKt.Offset(width, yPos), 1.0F, 0, (PathEffect)null, 0.0F, (ColorFilter)null, 0, 496, (Object)null);
      }

      Path linePath = AndroidPath_androidKt.Path();
      Path areaPath = AndroidPath_androidKt.Path();
      Iterable $this$forEachIndexed$iv = (Iterable)$points;
      int $i$f$forEachIndexed = 0;
      int index$iv = 0;

      for(Object item$iv : $this$forEachIndexed$iv) {
         int index = index$iv++;
         if (index < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         Pair var16 = (Pair)item$iv;
         int var18 = 0;
         float day = ((Number)var16.component1()).floatValue();
         float value = ((Number)var16.component2()).floatValue();
         float x = paddingLeft + day / 30.0F * chartWidth;
         float y = height - value / $maxValue * height;
         if (index == 0) {
            linePath.moveTo(x, y);
            areaPath.moveTo(x, height);
            areaPath.lineTo(x, y);
         } else {
            Pair var23 = (Pair)$points.get(index - 1);
            float prevDay = ((Number)var23.component1()).floatValue();
            float prevVal = ((Number)var23.component2()).floatValue();
            float prevX = paddingLeft + prevDay / 30.0F * chartWidth;
            float prevY = height - prevVal / $maxValue * height;
            float midX = (prevX + x) / 2.0F;
            linePath.cubicTo(midX, prevY, midX, y, x, y);
            areaPath.cubicTo(midX, prevY, midX, y, x, y);
         }
      }

      areaPath.lineTo(paddingLeft + chartWidth, height);
      areaPath.close();
      Brush.Companion var10002 = Brush.Companion;
      Color[] var33 = new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.getBlueAccent(), 0.25F, 0.0F, 0.0F, 0.0F, 14, (Object)null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU())};
      DrawScope.drawPath-GBMwjPU$default($this$Canvas, areaPath, Companion.verticalGradient-8A-3gB4$default(var10002, CollectionsKt.listOf(var33), 0.0F, height, 0, 8, (Object)null), 0.0F, (DrawStyle)null, (ColorFilter)null, 0, 60, (Object)null);
      DrawScope.drawPath-LG529CI$default($this$Canvas, linePath, ColorKt.getBlueAccent(), 0.0F, (DrawStyle)(new Stroke(3.5F, 0.0F, 0, 0, (PathEffect)null, 30, (DefaultConstructorMarker)null)), (ColorFilter)null, 0, 52, (Object)null);
      Iterable $this$forEach$iv = (Iterable)$points;
      $i$f$forEachIndexed = 0;

      for(Object element$iv : $this$forEach$iv) {
         Pair var42 = (Pair)element$iv;
         int var43 = 0;
         float day = ((Number)var42.component1()).floatValue();
         float value = ((Number)var42.component2()).floatValue();
         float x = paddingLeft + day / 30.0F * chartWidth;
         float y = height - value / $maxValue * height;
         DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, Color.Companion.getWhite-0d7_KjU(), 5.5F, OffsetKt.Offset(x, y), 0.0F, (DrawStyle)null, (ColorFilter)null, 0, 120, (Object)null);
         DrawScope.drawCircle-VaOC9Bg$default($this$Canvas, ColorKt.getBlueAccent(), 4.0F, OffsetKt.Offset(x, y), 0.0F, (DrawStyle)null, (ColorFilter)null, 0, 120, (Object)null);
      }

      return Unit.INSTANCE;
   }

   private static final Unit AppointmentsTrendChart$lambda$10(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      AppointmentsTrendChart($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit TestsDistributionChart$lambda$20$lambda$19$lambda$15$lambda$13$lambda$12(List $slices, DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float strokeWidth = 26.0F;
      float arcSize = Size.getWidth-impl($this$Canvas.getSize-NH-jbRc()) - strokeWidth;
      float startAngle = 0.0F;
      startAngle = -90.0F;
      Iterable $this$forEach$iv = (Iterable)$slices;
      int $i$f$forEach = 0;

      for(Object element$iv : $this$forEach$iv) {
         DonutSlice slice = (DonutSlice)element$iv;
         int var10 = 0;
         float sweepAngle = (float)slice.getPercentage() / 100.0F * 360.0F;
         DrawScope.drawArc-yD3GUKo$default($this$Canvas, slice.getColor-0d7_KjU(), startAngle, sweepAngle, false, OffsetKt.Offset(strokeWidth / 2.0F, strokeWidth / 2.0F), androidx.compose.ui.geometry.SizeKt.Size(arcSize, arcSize), 0.0F, (DrawStyle)(new Stroke(strokeWidth, 0.0F, 0, 0, (PathEffect)null, 30, (DefaultConstructorMarker)null)), (ColorFilter)null, 0, 832, (Object)null);
         startAngle += sweepAngle;
      }

      return Unit.INSTANCE;
   }

   private static final Unit TestsDistributionChart$lambda$21(Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      TestsDistributionChart($modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

