package com.medq.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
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
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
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
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u0007Â¢\u0006\u0002\u0010\bÂ¨\u0006\t"},
   d2 = {"MedQStatusBadge", "", "text", "", "style", "Lcom/medq/app/ui/components/BadgeStyle;", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Lcom/medq/app/ui/components/BadgeStyle;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQBadges.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQBadges.kt\ncom/medq/app/ui/components/MedQBadgesKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,54:1\n149#2:55\n149#2:56\n71#3:57\n68#3,6:58\n74#3:92\n78#3:96\n79#4,6:64\n86#4,4:79\n90#4,2:89\n94#4:95\n368#5,9:70\n377#5:91\n378#5,2:93\n4034#6,6:83\n*S KotlinDebug\n*F\n+ 1 MedQBadges.kt\ncom/medq/app/ui/components/MedQBadgesKt\n*L\n41#1:55\n42#1:56\n39#1:57\n39#1:58,6\n39#1:92\n39#1:96\n39#1:64,6\n39#1:79,4\n39#1:89,2\n39#1:95\n39#1:70,9\n39#1:91\n39#1:93,2\n39#1:83,6\n*E\n"})
public final class MedQBadgesKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQStatusBadge(@NotNull String text, @Nullable BadgeStyle style, @Nullable Modifier modifier, @Nullable Composer $composer, int $changed, int var5) {
      Intrinsics.checkNotNullParameter(text, "text");
      $composer = $composer.startRestartGroup(1115648850);
      int $dirty = $changed;
      if ((var5 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(text) ? 4 : 2);
      }

      if ((var5 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(style) ? 32 : 16;
      }

      if ((var5 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if (($dirty & 147) == 146 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var5 & 2) != 0) {
            style = BadgeStyle.SUCCESS;
         }

         if ((var5 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1115648850, $dirty, -1, "com.medq.app.ui.components.MedQStatusBadge (MedQBadges.kt:29)");
         }

         Pair var10000;
         switch (MedQBadgesKt.WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1 -> var10000 = TuplesKt.to(Color.box-impl(ColorKt.getSuccessGreenLight()), Color.box-impl(ColorKt.getSuccessGreen()));
            case 2 -> var10000 = TuplesKt.to(Color.box-impl(ColorKt.getWarningAmberLight()), Color.box-impl(ColorKt.getWarningAmber()));
            case 3 -> var10000 = TuplesKt.to(Color.box-impl(ColorKt.getDangerRedLight()), Color.box-impl(ColorKt.getDangerRed()));
            case 4 -> var10000 = TuplesKt.to(Color.box-impl(ColorKt.getInfoBlueLight()), Color.box-impl(ColorKt.getInfoBlue()));
            case 5 -> var10000 = TuplesKt.to(Color.box-impl(ColorKt.getSlate100()), Color.box-impl(ColorKt.getSlate600()));
            default -> throw new NoWhenBranchMatchedException();
         }

         Pair var7 = var10000;
         long bgColor = ((Color)var7.component1()).unbox-impl();
         long textColor = ((Color)var7.component2()).unbox-impl();
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         Modifier var51 = BackgroundKt.background-bw27NRU(modifier, bgColor, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)));
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var51, var10001, Dp.constructor-impl((float)$this$dp$iv));
         byte $changed$iv = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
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
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var35 = 6 | 112 & $changed$iv >> 6;
         BoxScope var52 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var38 = 0;
         TextStyle var39 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelSmall();
         FontWeight var40 = FontWeight.Companion.getSemiBold();
         long var41 = TextUnitKt.getSp(11);
         TextStyle var43 = TextStyle.copy-p1EtxEg$default(var39, 0L, var41, var40, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         TextKt.Text--4IGK_g(text, (Modifier)null, textColor, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var43, $composer, 14 & $dirty, 0, 65530);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var53 = $composer.endRestartGroup();
      if (var53 != null) {
         var53.updateScope(MedQBadgesKt::MedQStatusBadge$lambda$1);
      }

   }

   private static final Unit MedQStatusBadge$lambda$1(String $text, BadgeStyle $style, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      MedQStatusBadge($text, $style, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   // $FF: synthetic class
   
   public class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[BadgeStyle.values().length];

         try {
            var0[BadgeStyle.SUCCESS.ordinal()] = 1;
         } catch (NoSuchFieldError var6) {
         }

         try {
            var0[BadgeStyle.WARNING.ordinal()] = 2;
         } catch (NoSuchFieldError var5) {
         }

         try {
            var0[BadgeStyle.DANGER.ordinal()] = 3;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[BadgeStyle.INFO.ordinal()] = 4;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[BadgeStyle.NEUTRAL.ordinal()] = 5;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}

