package com.medq.app.ui.components;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.AutoMirrored.Filled;
import androidx.compose.material.icons.automirrored.filled.ArrowForwardKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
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
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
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
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "MedQSecondaryButton", "borderColor", "textColor", "MedQSecondaryButton-WMdw5o4", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLandroidx/compose/ui/graphics/vector/ImageVector;JJLandroidx/compose/runtime/Composer;II)V", "MedQActionButton", "containerColor", "MedQActionButton-jA1GFJw", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;JJLandroidx/compose/runtime/Composer;II)V", "app_release"}
)
@SourceDebugExtension({"SMAP\nMedQButtons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQButtons.kt\ncom/medq/app/ui/components/MedQButtonsKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n*L\n1#1,149:1\n149#2:150\n149#2:151\n149#2:152\n149#2:153\n149#2:154\n159#2:155\n149#2:156\n149#2:157\n149#2:158\n*S KotlinDebug\n*F\n+ 1 MedQButtons.kt\ncom/medq/app/ui/components/MedQButtonsKt\n*L\n34#1:150\n36#1:151\n43#1:152\n90#1:153\n92#1:154\n93#1:155\n132#1:156\n133#1:157\n138#1:158\n*E\n"})
public final class MedQButtonsKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQPrimaryButton_SxpAMN0/* $FF was: MedQPrimaryButton-SxpAMN0*/(@NotNull final String text, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, boolean enabled, final boolean showArrow, @Nullable final ImageVector icon, long backgroundColor, long contentColor, @Nullable Composer $composer, int $changed, int var12) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(804353470);
      int $dirty = $changed;
      if ((var12 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(text) ? 4 : 2);
      }

      if ((var12 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var12 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var12 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(enabled) ? 2048 : 1024;
      }

      if ((var12 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(showArrow) ? 16384 : 8192;
      }

      if ((var12 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(icon) ? 131072 : 65536;
      }

      if ((var12 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(backgroundColor) ? 1048576 : 524288;
      }

      if ((var12 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(contentColor) ? 8388608 : 4194304;
      }

      if (($dirty & 4793491) == 4793490 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var12 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var12 & 8) != 0) {
            enabled = true;
         }

         if ((var12 & 16) != 0) {
            showArrow = false;
         }

         if ((var12 & 32) != 0) {
            icon = null;
         }

         if ((var12 & 64) != 0) {
            backgroundColor = ColorKt.getNavyDark();
         }

         if ((var12 & 128) != 0) {
            contentColor = Color.Companion.getWhite-0d7_KjU();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(804353470, $dirty, -1, "com.medq.app.ui.components.MedQPrimaryButton (MedQButtons.kt:28)");
         }

         Modifier var10001 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         var10001 = SizeKt.height-3ABfNKs(var10001, Dp.constructor-impl((float)$this$dp$iv));
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         Shape var10003 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         ButtonColors var10004 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(backgroundColor, contentColor, Color.copy-wmQWz5c$default(ColorKt.getSlate400(), 0.5F, 0.0F, 0.0F, 0.0F, 14, (Object)null), Color.Companion.getWhite-0d7_KjU(), $composer, 3456 | 14 & $dirty >> 18 | 112 & $dirty >> 18 | ButtonDefaults.$stable << 12, 0);
         ButtonDefaults var10005 = ButtonDefaults.INSTANCE;
         $this$dp$iv = 2;
         $i$f$getDp = 0;
         float var10006 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         ButtonKt.Button(onClick, var10001, enabled, var10003, var10004, var10005.buttonElevation-R_JCAzs(var10006, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 0.0F, $composer, 54 | ButtonDefaults.$stable << 15, 28), (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, (Function3)ComposableLambdaKt.rememberComposableLambda(138586542, true, new Function3<RowScope, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(RowScope $this$Button, Composer $composer, int $changed) {
               Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
               if (($changed & 17) == 16 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(138586542, $changed, -1, "com.medq.app.ui.components.MedQPrimaryButton.<anonymous> (MedQButtons.kt:44)");
                  }

                  Alignment.Vertical var4 = Alignment.Companion.getCenterVertically();
                  Arrangement.HorizontalOrVertical var5 = Arrangement.INSTANCE.getCenter();
                  ImageVector var7 = icon;
                  String var8 = text;
                  boolean var9 = showArrow;
                  int $changed$iv = 432;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var5, var4, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var30 = 6 | 112 & $changed$iv >> 6;
                  RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                  int var33 = 0;
                  $composer.startReplaceGroup(2039287250);
                  if (var7 != null) {
                     Modifier var10002 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 20;
                     int $i$f$getDp = 0;
                     IconKt.Icon-ww6aTOc(var7, (String)null, SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), 0L, $composer, 432, 8);
                     Modifier var46 = (Modifier)Modifier.Companion;
                     $this$dp$iv = 8;
                     $i$f$getDp = 0;
                     SpacerKt.Spacer(SizeKt.width-3ABfNKs(var46, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  }

                  $composer.endReplaceGroup();
                  TextStyle $this$dp$ivxx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight $i$f$getDp = FontWeight.Companion.getSemiBold();
                  long var36 = TextUnitKt.getSp(15);
                  TextKt.Text--4IGK_g(var8, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default($this$dp$ivxx, 0L, var36, $i$f$getDp, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null), $composer, 0, 0, 65534);
                  $composer.startReplaceGroup(2039303857);
                  if (var9) {
                     Modifier var47 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 8;
                     int $i$f$getDp = 0;
                     SpacerKt.Spacer(SizeKt.width-3ABfNKs(var47, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                     ImageVector var48 = ArrowForwardKt.getArrowForward(Filled.INSTANCE);
                     Modifier var49 = (Modifier)Modifier.Companion;
                     $this$dp$iv = 18;
                     $i$f$getDp = 0;
                     IconKt.Icon-ww6aTOc(var48, (String)null, SizeKt.size-3ABfNKs(var49, Dp.constructor-impl((float)$this$dp$iv)), 0L, $composer, 432, 8);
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

            }
         }, $composer, 54), $composer, 805306368 | 14 & $dirty >> 3 | 896 & $dirty >> 3, 448);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(MedQButtonsKt::MedQPrimaryButton_SxpAMN0$lambda$0);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQSecondaryButton_WMdw5o4/* $FF was: MedQSecondaryButton-WMdw5o4*/(@NotNull final String text, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, boolean enabled, @Nullable final ImageVector icon, long borderColor, long textColor, @Nullable Composer $composer, int $changed, int var11) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-75647852);
      int $dirty = $changed;
      if ((var11 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(text) ? 4 : 2);
      }

      if ((var11 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var11 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var11 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(enabled) ? 2048 : 1024;
      }

      if ((var11 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(icon) ? 16384 : 8192;
      }

      if ((var11 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(borderColor) ? 131072 : 65536;
      }

      if ((var11 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(textColor) ? 1048576 : 524288;
      }

      if (($dirty & 599187) == 599186 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var11 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var11 & 8) != 0) {
            enabled = true;
         }

         if ((var11 & 16) != 0) {
            icon = null;
         }

         if ((var11 & 32) != 0) {
            borderColor = ColorKt.getNavyDark();
         }

         if ((var11 & 64) != 0) {
            textColor = ColorKt.getNavyDark();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-75647852, $dirty, -1, "com.medq.app.ui.components.MedQSecondaryButton (MedQButtons.kt:84)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         Modifier var13 = SizeKt.height-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         $i$f$getDp = 14;
         int $i$f$getDp = 0;
         RoundedCornerShape var20 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
         double $this$dp$iv = (double)1.5F;
         int $i$f$getDp = 0;
         BorderStroke var22 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), enabled ? borderColor : ColorKt.getSlate400());
         ButtonColors var24 = ButtonDefaults.INSTANCE.outlinedButtonColors-ro_MJ88(0L, textColor, 0L, ColorKt.getSlate400(), $composer, 3072 | 112 & $dirty >> 15 | ButtonDefaults.$stable << 12, 5);
         ButtonKt.OutlinedButton(onClick, var13, enabled, (Shape)var20, var24, (ButtonElevation)null, var22, (PaddingValues)null, (MutableInteractionSource)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-1270751226, true, new Function3<RowScope, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(RowScope $this$OutlinedButton, Composer $composer, int $changed) {
               Intrinsics.checkNotNullParameter($this$OutlinedButton, "$this$OutlinedButton");
               if (($changed & 17) == 16 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1270751226, $changed, -1, "com.medq.app.ui.components.MedQSecondaryButton.<anonymous> (MedQButtons.kt:98)");
                  }

                  Alignment.Vertical var4 = Alignment.Companion.getCenterVertically();
                  Arrangement.HorizontalOrVertical var5 = Arrangement.INSTANCE.getCenter();
                  ImageVector var7 = icon;
                  String var8 = text;
                  int $changed$iv = 432;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var5, var4, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var29 = 6 | 112 & $changed$iv >> 6;
                  RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                  int var32 = 0;
                  $composer.startReplaceGroup(1774802148);
                  if (var7 != null) {
                     Modifier var10002 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 20;
                     int $i$f$getDp = 0;
                     IconKt.Icon-ww6aTOc(var7, (String)null, SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), 0L, $composer, 432, 8);
                     Modifier var41 = (Modifier)Modifier.Companion;
                     $this$dp$iv = 8;
                     $i$f$getDp = 0;
                     SpacerKt.Spacer(SizeKt.width-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  }

                  $composer.endReplaceGroup();
                  TextStyle var38 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight var40 = FontWeight.Companion.getSemiBold();
                  long var35 = TextUnitKt.getSp(15);
                  TextKt.Text--4IGK_g(var8, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(var38, 0L, var35, var40, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null), $composer, 0, 0, 65534);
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
         }, $composer, 54), $composer, 805306368 | 14 & $dirty >> 3 | 896 & $dirty >> 3, 416);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var25 = $composer.endRestartGroup();
      if (var25 != null) {
         var25.updateScope(MedQButtonsKt::MedQSecondaryButton_WMdw5o4$lambda$1);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQActionButton_jA1GFJw/* $FF was: MedQActionButton-jA1GFJw*/(@NotNull final String text, @NotNull Function0<Unit> onClick, @Nullable Modifier modifier, long containerColor, long contentColor, @Nullable Composer $composer, int $changed, int var9) {
      Intrinsics.checkNotNullParameter(text, "text");
      Intrinsics.checkNotNullParameter(onClick, "onClick");
      $composer = $composer.startRestartGroup(-2060844082);
      int $dirty = $changed;
      if ((var9 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(text) ? 4 : 2);
      }

      if ((var9 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 32 : 16;
      }

      if ((var9 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var9 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(containerColor) ? 2048 : 1024;
      }

      if ((var9 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(contentColor) ? 16384 : 8192;
      }

      if (($dirty & 9363) == 9362 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var9 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var9 & 8) != 0) {
            containerColor = ColorKt.getNavyDark();
         }

         if ((var9 & 16) != 0) {
            contentColor = Color.Companion.getWhite-0d7_KjU();
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2060844082, $dirty, -1, "com.medq.app.ui.components.MedQActionButton (MedQButtons.kt:128)");
         }

         int $this$dp$iv = 38;
         int $i$f$getDp = 0;
         Modifier var10001 = SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)$this$dp$iv));
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         Shape var10003 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         ButtonColors var10004 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(containerColor, contentColor, 0L, 0L, $composer, 14 & $dirty >> 9 | 112 & $dirty >> 9 | ButtonDefaults.$stable << 12, 12);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         float var10007 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 0;
         $i$f$getDp = 0;
         ButtonKt.Button(onClick, var10001, false, var10003, var10004, (ButtonElevation)null, (BorderStroke)null, PaddingKt.PaddingValues-YgX7TsA(var10007, Dp.constructor-impl((float)$this$dp$iv)), (MutableInteractionSource)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-1745794594, true, new Function3<RowScope, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(RowScope $this$Button, Composer $composer, int $changed) {
               Intrinsics.checkNotNullParameter($this$Button, "$this$Button");
               if (($changed & 17) == 16 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1745794594, $changed, -1, "com.medq.app.ui.components.MedQActionButton.<anonymous> (MedQButtons.kt:139)");
                  }

                  String var10000 = text;
                  TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelLarge();
                  FontWeight var5 = FontWeight.Companion.getSemiBold();
                  long var6 = TextUnitKt.getSp(13);
                  TextKt.Text--4IGK_g(var10000, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(var4, 0L, var6, var5, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null), $composer, 0, 0, 65534);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), $composer, 817889280 | 14 & $dirty >> 3, 356);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(MedQButtonsKt::MedQActionButton_jA1GFJw$lambda$2);
      }

   }

   private static final Unit MedQPrimaryButton_SxpAMN0$lambda$0(String $text, Function0 $onClick, Modifier $modifier, boolean $enabled, boolean $showArrow, ImageVector $icon, long $backgroundColor, long $contentColor, int $$changed, int $$default, Composer $composer, int $force) {
      MedQPrimaryButton-SxpAMN0($text, $onClick, $modifier, $enabled, $showArrow, $icon, $backgroundColor, $contentColor, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MedQSecondaryButton_WMdw5o4$lambda$1(String $text, Function0 $onClick, Modifier $modifier, boolean $enabled, ImageVector $icon, long $borderColor, long $textColor, int $$changed, int $$default, Composer $composer, int $force) {
      MedQSecondaryButton-WMdw5o4($text, $onClick, $modifier, $enabled, $icon, $borderColor, $textColor, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MedQActionButton_jA1GFJw$lambda$2(String $text, Function0 $onClick, Modifier $modifier, long $containerColor, long $contentColor, int $$changed, int $$default, Composer $composer, int $force) {
      MedQActionButton-jA1GFJw($text, $onClick, $modifier, $containerColor, $contentColor, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

