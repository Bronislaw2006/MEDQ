package com.medq.app.ui.components;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.SearchKt;
import androidx.compose.material.icons.filled.TuneKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableInferredTarget;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "MedQPasswordTextField", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;ZLjava/lang/String;Landroidx/compose/runtime/Composer;II)V", "MedQSearchBar", "query", "onQueryChange", "onFilterClick", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "app_release", "passwordVisible"}
)
@SourceDebugExtension({"SMAP\nMedQTextFields.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MedQTextFields.kt\ncom/medq/app/ui/components/MedQTextFieldsKt\n+ 2 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,201:1\n86#2:202\n83#2,6:203\n89#2:237\n93#2:244\n79#3,6:209\n86#3,4:224\n90#3,2:234\n94#3:243\n79#3,6:262\n86#3,4:277\n90#3,2:287\n94#3:302\n368#4,9:215\n377#4:236\n378#4,2:241\n368#4,9:268\n377#4:289\n378#4,2:300\n4034#5,6:228\n4034#5,6:281\n149#6:238\n149#6:239\n149#6:240\n149#6:251\n149#6:252\n149#6:253\n149#6:254\n149#6:291\n149#6:292\n149#6:293\n1225#7,6:245\n1225#7,6:294\n99#8:255\n96#8,6:256\n102#8:290\n106#8:303\n81#9:304\n107#9,2:305\n*S KotlinDebug\n*F\n+ 1 MedQTextFields.kt\ncom/medq/app/ui/components/MedQTextFieldsKt\n*L\n43#1:202\n43#1:203,6\n43#1:237\n43#1:244\n43#1:209,6\n43#1:224,4\n43#1:234,2\n43#1:243\n149#1:262,6\n149#1:277,4\n149#1:287,2\n149#1:302\n43#1:215,9\n43#1:236\n43#1:241,2\n149#1:268,9\n149#1:289\n149#1:300,2\n43#1:228,6\n149#1:281,6\n49#1:238\n76#1:239\n96#1:240\n152#1:251\n153#1:252\n155#1:253\n156#1:254\n163#1:291\n165#1:292\n195#1:293\n113#1:245,6\n196#1:294,6\n149#1:255\n149#1:256,6\n149#1:290\n149#1:303\n113#1:304\n113#1:305,2\n*E\n"})
public final class MedQTextFieldsKt {
   @Composable
   @ComposableInferredTarget(
      scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]"
   )
   public static final void MedQTextField(@NotNull String value, @NotNull Function1<? super String, Unit> onValueChange, @Nullable Modifier modifier, @Nullable String label, @Nullable final String placeholder, @Nullable final ImageVector leadingIcon, @Nullable Function2<? super Composer, ? super Integer, Unit> trailingIcon, @Nullable KeyboardOptions keyboardOptions, @Nullable KeyboardActions keyboardActions, boolean singleLine, boolean isError, @Nullable String errorMessage, @Nullable Composer $composer, int $changed, int $changed1, int var15) {
      Intrinsics.checkNotNullParameter(value, "value");
      Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
      $composer = $composer.startRestartGroup(1070491608);
      int $dirty = $changed;
      int $dirty1 = $changed1;
      if ((var15 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(value) ? 4 : 2);
      }

      if ((var15 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
      }

      if ((var15 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var15 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(label) ? 2048 : 1024;
      }

      if ((var15 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(placeholder) ? 16384 : 8192;
      }

      if ((var15 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(leadingIcon) ? 131072 : 65536;
      }

      if ((var15 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changedInstance(trailingIcon) ? 1048576 : 524288;
      }

      if ((var15 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(keyboardOptions) ? 8388608 : 4194304;
      }

      if ((var15 & 256) != 0) {
         $dirty |= 100663296;
      } else if (($changed & 100663296) == 0) {
         $dirty |= $composer.changed(keyboardActions) ? 67108864 : 33554432;
      }

      if ((var15 & 512) != 0) {
         $dirty |= 805306368;
      } else if (($changed & 805306368) == 0) {
         $dirty |= $composer.changed(singleLine) ? 536870912 : 268435456;
      }

      if ((var15 & 1024) != 0) {
         $dirty1 = $changed1 | 6;
      } else if (($changed1 & 6) == 0) {
         $dirty1 = $changed1 | ($composer.changed(isError) ? 4 : 2);
      }

      if ((var15 & 2048) != 0) {
         $dirty1 |= 48;
      } else if (($changed1 & 48) == 0) {
         $dirty1 |= $composer.changed(errorMessage) ? 32 : 16;
      }

      if (($dirty & 306783379) == 306783378 && ($dirty1 & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var15 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var15 & 8) != 0) {
            label = "";
         }

         if ((var15 & 16) != 0) {
            placeholder = "";
         }

         if ((var15 & 32) != 0) {
            leadingIcon = null;
         }

         if ((var15 & 64) != 0) {
            trailingIcon = null;
         }

         if ((var15 & 128) != 0) {
            keyboardOptions = KeyboardOptions.Companion.getDefault();
         }

         if ((var15 & 256) != 0) {
            keyboardActions = KeyboardActions.Companion.getDefault();
         }

         if ((var15 & 512) != 0) {
            singleLine = true;
         }

         if ((var15 & 1024) != 0) {
            isError = false;
         }

         if ((var15 & 2048) != 0) {
            errorMessage = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1070491608, $dirty, $dirty1, "com.medq.app.ui.components.MedQTextField (MedQTextFields.kt:41)");
         }

         int $changed$iv = 14 & $dirty >> 6;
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
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier);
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
         int var32 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var34 = 0;
         int var36 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var37 = 14 & $changed$iv$iv$iv >> 6;
         int var39 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var40 = 6 | 112 & $changed$iv >> 6;
         ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var43 = 0;
         $composer.startReplaceGroup(520566588);
         if (((CharSequence)label).length() > 0) {
            TextStyle var44 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
            long var45 = ColorKt.getSlate700();
            Modifier var85 = (Modifier)Modifier.Companion;
            int $this$dp$iv = 6;
            int $i$f$getDp = 0;
            Modifier var49 = PaddingKt.padding-qDBjuR0$default(var85, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 7, (Object)null);
            TextKt.Text--4IGK_g(label, var49, var45, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var44, $composer, 432 | 14 & $dirty >> 9, 0, 65528);
         }

         $composer.endReplaceGroup();
         Modifier var71 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $composer.startReplaceGroup(520587437);
         Function2 var50 = leadingIcon != null ? (Function2)ComposableLambdaKt.rememberComposableLambda(347108171, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(347108171, $changed, -1, "com.medq.app.ui.components.MedQTextField.<anonymous>.<anonymous> (MedQTextFields.kt:64)");
                  }

                  long var3 = ColorKt.getSlate500();
                  Modifier var10000 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  Modifier var5 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(leadingIcon, (String)null, var5, var3, $composer, 3504, 0);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54) : null;
         $composer.endReplaceGroup();
         Function2 var51 = var50;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         RoundedCornerShape var84 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
         OutlinedTextFieldDefaults $this$dp$iv = OutlinedTextFieldDefaults.INSTANCE;
         long var52 = Color.Companion.getWhite-0d7_KjU();
         long var54 = Color.Companion.getWhite-0d7_KjU();
         long var56 = ColorKt.getSlate100();
         long var58 = Color.Companion.getWhite-0d7_KjU();
         long var60 = ColorKt.getBlueAccent();
         long var62 = ColorKt.getSlate200();
         long var64 = ColorKt.getDangerRed();
         long var66 = ColorKt.getSlate900();
         long var68 = ColorKt.getSlate900();
         TextFieldColors var82 = $this$dp$iv.colors-0hiis_0(var66, var68, 0L, 0L, var52, var54, var56, var58, 0L, 0L, (TextSelectionColors)null, var60, var62, 0L, var64, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 14377014, 25008, 0, 0, 3072, 2147460876, 4095);
         OutlinedTextFieldKt.OutlinedTextField(value, onValueChange, var71, false, false, (TextStyle)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1726309049, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1726309049, $changed, -1, "com.medq.app.ui.components.MedQTextField.<anonymous>.<anonymous> (MedQTextFields.kt:56)");
                  }

                  TextStyle var3 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                  long var4 = ColorKt.getSlate400();
                  TextKt.Text--4IGK_g(placeholder, (Modifier)null, var4, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var3, $composer, 384, 0, 65530);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), var51, trailingIcon, (Function2)null, (Function2)null, (Function2)null, isError, (VisualTransformation)null, keyboardOptions, keyboardActions, singleLine, 0, 0, (MutableInteractionSource)null, (Shape)var84, var82, $composer, 12583296 | 14 & $dirty | 112 & $dirty | 1879048192 & $dirty << 9, 7168 & $dirty1 << 9 | 458752 & $dirty >> 6 | 3670016 & $dirty >> 6 | 29360128 & $dirty >> 6, 0, 1858680);
         $composer.startReplaceGroup(520623139);
         if (isError) {
            CharSequence var72 = (CharSequence)errorMessage;
            if (var72 != null && var72.length() != 0) {
               TextStyle var73 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall();
               long var74 = ColorKt.getDangerRed();
               Modifier var86 = (Modifier)Modifier.Companion;
               int $this$dp$iv = 4;
               int $i$f$getDp = 0;
               float var10001 = Dp.constructor-impl((float)$this$dp$iv);
               $this$dp$iv = 4;
               $i$f$getDp = 0;
               Modifier var83 = PaddingKt.padding-qDBjuR0$default(var86, var10001, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 12, (Object)null);
               TextKt.Text--4IGK_g(errorMessage, var83, var74, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var73, $composer, 432 | 14 & $dirty1 >> 3, 0, 65528);
            }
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

      ScopeUpdateScope var87 = $composer.endRestartGroup();
      if (var87 != null) {
         var87.updateScope(MedQTextFieldsKt::MedQTextField$lambda$1);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQPasswordTextField(@NotNull String value, @NotNull Function1<? super String, Unit> onValueChange, @Nullable Modifier modifier, @Nullable String label, @Nullable String placeholder, @Nullable ImageVector leadingIcon, boolean isError, @Nullable String errorMessage, @Nullable Composer $composer, int $changed, int var10) {
      Intrinsics.checkNotNullParameter(value, "value");
      Intrinsics.checkNotNullParameter(onValueChange, "onValueChange");
      $composer = $composer.startRestartGroup(-900023891);
      int $dirty = $changed;
      if ((var10 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(value) ? 4 : 2);
      }

      if ((var10 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onValueChange) ? 32 : 16;
      }

      if ((var10 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var10 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(label) ? 2048 : 1024;
      }

      if ((var10 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changed(placeholder) ? 16384 : 8192;
      }

      if ((var10 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(leadingIcon) ? 131072 : 65536;
      }

      if ((var10 & 64) != 0) {
         $dirty |= 1572864;
      } else if (($changed & 1572864) == 0) {
         $dirty |= $composer.changed(isError) ? 1048576 : 524288;
      }

      if ((var10 & 128) != 0) {
         $dirty |= 12582912;
      } else if (($changed & 12582912) == 0) {
         $dirty |= $composer.changed(errorMessage) ? 8388608 : 4194304;
      }

      if (($dirty & 4793491) == 4793490 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var10 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var10 & 8) != 0) {
            label = "Password";
         }

         if ((var10 & 16) != 0) {
            placeholder = "Enter your password";
         }

         if ((var10 & 32) != 0) {
            leadingIcon = null;
         }

         if ((var10 & 64) != 0) {
            isError = false;
         }

         if ((var10 & 128) != 0) {
            errorMessage = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-900023891, $dirty, -1, "com.medq.app.ui.components.MedQPasswordTextField (MedQTextFields.kt:111)");
         }

         $composer.startReplaceGroup(-302881400);
         boolean var15 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var18 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var13 = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState passwordVisible$delegate = var13;
         KeyboardOptions var21 = KeyboardOptions.Companion.getDefault();
         KeyboardActions $this$cache$iv = KeyboardActions.Companion.getDefault();
         MedQTextField(value, onValueChange, modifier, label, placeholder, leadingIcon, (Function2)ComposableLambdaKt.rememberComposableLambda(1129283076, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1129283076, $changed, -1, "com.medq.app.ui.components.MedQPasswordTextField.<anonymous> (MedQTextFields.kt:122)");
                  }

                  final ImageVector icon = MedQTextFieldsKt.MedQPasswordTextField$lambda$3(passwordVisible$delegate) ? VisibilityKt.getVisibility(Filled.INSTANCE) : VisibilityOffKt.getVisibilityOff(Filled.INSTANCE);
                  $composer.startReplaceGroup(-1816338389);
                  boolean var6 = false;
                  MutableState var7 = passwordVisible$delegate;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var10 = 0;
                  Object var10000;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     int var11 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                     $composer.updateRememberedValue(value$iv);
                     var10000 = value$iv;
                  } else {
                     var10000 = it$iv;
                  }

                  Function0 var4 = (Function0)var10000;
                  $composer.endReplaceGroup();
                  IconButtonKt.IconButton(var4, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1443573703, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(1443573703, $changed, -1, "com.medq.app.ui.components.MedQPasswordTextField.<anonymous>.<anonymous> (MedQTextFields.kt:124)");
                           }

                           String var3 = MedQTextFieldsKt.MedQPasswordTextField$lambda$3(passwordVisible$delegate) ? "Hide password" : "Show password";
                           long var4 = ColorKt.getSlate500();
                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 20;
                           int $i$f$getDp = 0;
                           Modifier var6 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           IconKt.Icon-ww6aTOc(icon, var3, var6, var4, $composer, 3456, 0);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }
                  }, $composer, 54), $composer, 196614, 30);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }

            private static final Unit invoke$lambda$1$lambda$0(MutableState $passwordVisible$delegate) {
               MedQTextFieldsKt.MedQPasswordTextField$lambda$4($passwordVisible$delegate, !MedQTextFieldsKt.MedQPasswordTextField$lambda$3($passwordVisible$delegate));
               return Unit.INSTANCE;
            }
         }, $composer, 54), var21, $this$cache$iv, true, isError, errorMessage, $composer, 920125440 | 14 & $dirty | 112 & $dirty | 896 & $dirty | 7168 & $dirty | '\ue000' & $dirty | 458752 & $dirty, 14 & $dirty >> 18 | 112 & $dirty >> 18, 0);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var23 = $composer.endRestartGroup();
      if (var23 != null) {
         var23.updateScope(MedQTextFieldsKt::MedQPasswordTextField$lambda$5);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void MedQSearchBar(@NotNull String query, @NotNull Function1<? super String, Unit> onQueryChange, @Nullable Modifier modifier, @Nullable final String placeholder, @Nullable Function0<Unit> onFilterClick, @Nullable Composer $composer, int $changed, int var7) {
      Intrinsics.checkNotNullParameter(query, "query");
      Intrinsics.checkNotNullParameter(onQueryChange, "onQueryChange");
      $composer = $composer.startRestartGroup(1207196940);
      int $dirty = $changed;
      if ((var7 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(query) ? 4 : 2);
      }

      if ((var7 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onQueryChange) ? 32 : 16;
      }

      if ((var7 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(modifier) ? 256 : 128;
      }

      if ((var7 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(placeholder) ? 2048 : 1024;
      }

      if ((var7 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onFilterClick) ? 16384 : 8192;
      }

      if (($dirty & 9363) == 9362 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var7 & 4) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if ((var7 & 8) != 0) {
            placeholder = "Search tests, hospitals...";
         }

         if ((var7 & 16) != 0) {
            onFilterClick = null;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1207196940, $dirty, -1, "com.medq.app.ui.components.MedQSearchBar (MedQTextFields.kt:147)");
         }

         Modifier var10000 = SizeKt.fillMaxWidth$default(modifier, 0.0F, 1, (Object)null);
         int $this$dp$iv = 50;
         int $i$f$getDp = 0;
         var10000 = SizeKt.height-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         $this$dp$iv = 25;
         $i$f$getDp = 0;
         var10000 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         $this$dp$iv = 1;
         $i$f$getDp = 0;
         float var10001 = Dp.constructor-impl((float)$this$dp$iv);
         long var10002 = ColorKt.getSlate200();
         $this$dp$iv = 25;
         $i$f$getDp = 0;
         var10000 = BorderKt.border-xT4_qwU(var10000, var10001, var10002, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)));
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-VpY3zN4$default(var10000, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         short $changed$iv = 384;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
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
         int var24 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var26 = 0;
         int var28 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var29 = 14 & $changed$iv$iv$iv >> 6;
         int var31 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int var32 = 6 | 112 & $changed$iv >> 6;
         RowScope $this$MedQSearchBar_u24lambda_u248 = (RowScope)RowScopeInstance.INSTANCE;
         int var35 = 0;
         ImageVector var36 = SearchKt.getSearch(Filled.INSTANCE);
         long var37 = ColorKt.getSlate400();
         var10000 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 22;
         int $i$f$getDp = 0;
         Modifier var41 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
         IconKt.Icon-ww6aTOc(var36, "Search", var41, var37, $composer, 3504, 0);
         var10000 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 10;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.width-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextFieldDefaults var89 = TextFieldDefaults.INSTANCE;
         long var43 = Color.Companion.getTransparent-0d7_KjU();
         long var45 = Color.Companion.getTransparent-0d7_KjU();
         long var47 = Color.Companion.getTransparent-0d7_KjU();
         long var49 = Color.Companion.getTransparent-0d7_KjU();
         long var51 = Color.Companion.getTransparent-0d7_KjU();
         long var53 = Color.Companion.getTransparent-0d7_KjU();
         long var55 = ColorKt.getSlate900();
         long var57 = ColorKt.getSlate900();
         TextFieldColors var82 = var89.colors-0hiis_0(var55, var57, 0L, 0L, var43, var45, var47, 0L, 0L, 0L, (TextSelectionColors)null, var49, var51, var53, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 1794102, 3504, 0, 0, 3072, 2147469196, 4095);
         Modifier var90 = RowScope.weight$default($this$MedQSearchBar_u24lambda_u248, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
         TextFieldKt.TextField(query, onQueryChange, var90, false, false, (TextStyle)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1587908885, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1587908885, $changed, -1, "com.medq.app.ui.components.MedQSearchBar.<anonymous>.<anonymous> (MedQTextFields.kt:169)");
                  }

                  TextStyle var3 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var4 = ColorKt.getSlate400();
                  TextKt.Text--4IGK_g(placeholder, (Modifier)null, var4, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var3, $composer, 384, 0, 65530);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, true, 0, 0, (MutableInteractionSource)null, (Shape)null, var82, $composer, 12582912 | 14 & $dirty | 112 & $dirty, 12582912, 0, 4063096);
         $composer.startReplaceGroup(-1659667395);
         if (onFilterClick != null) {
            ImageVector var83 = TuneKt.getTune(Filled.INSTANCE);
            var37 = ColorKt.getSlate500();
            var10000 = (Modifier)Modifier.Companion;
            $this$dp$iv = 20;
            $i$f$getDp = 0;
            var10000 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
            boolean var99 = false;
            Object var100 = null;
            Object var10003 = null;
            $composer.startReplaceGroup(-1659658863);
            boolean invalid$iv = ($dirty & '\ue000') == 16384;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var62 = 0;
            Object var10004;
            if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
               var10004 = it$iv;
            } else {
               Object var63 = null;
               Object var64 = null;
               boolean var65 = false;
               Modifier var66 = var10000;
               int var67 = 0;
               Function0 value$iv = MedQTextFieldsKt::MedQSearchBar$lambda$8$lambda$7$lambda$6;
               var10000 = var66;
               var99 = var65;
               var100 = var64;
               var10003 = var63;
               $composer.updateRememberedValue(value$iv);
               var10004 = value$iv;
            }

            Function0 var86 = (Function0)var10004;
            $composer.endReplaceGroup();
            var41 = ClickableKt.clickable-XHw0xAI$default(var10000, var99, (String)var100, (Role)var10003, var86, 7, (Object)null);
            IconKt.Icon-ww6aTOc(var83, "Filter", var41, var37, $composer, 3120, 0);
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

      ScopeUpdateScope var98 = $composer.endRestartGroup();
      if (var98 != null) {
         var98.updateScope(MedQTextFieldsKt::MedQSearchBar$lambda$9);
      }

   }

   private static final Unit MedQTextField$lambda$1(String $value, Function1 $onValueChange, Modifier $modifier, String $label, String $placeholder, ImageVector $leadingIcon, Function2 $trailingIcon, KeyboardOptions $keyboardOptions, KeyboardActions $keyboardActions, boolean $singleLine, boolean $isError, String $errorMessage, int $$changed, int $$changed1, int $$default, Composer $composer, int $force) {
      MedQTextField($value, $onValueChange, $modifier, $label, $placeholder, $leadingIcon, $trailingIcon, $keyboardOptions, $keyboardActions, $singleLine, $isError, $errorMessage, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), RecomposeScopeImplKt.updateChangedFlags($$changed1), $$default);
      return Unit.INSTANCE;
   }

   private static final boolean MedQPasswordTextField$lambda$3(MutableState<Boolean> $passwordVisible$delegate) {
      State $this$getValue$iv = (State)$passwordVisible$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void MedQPasswordTextField$lambda$4(MutableState<Boolean> $passwordVisible$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $passwordVisible$delegate.setValue(value$iv);
   }

   private static final Unit MedQPasswordTextField$lambda$5(String $value, Function1 $onValueChange, Modifier $modifier, String $label, String $placeholder, ImageVector $leadingIcon, boolean $isError, String $errorMessage, int $$changed, int $$default, Composer $composer, int $force) {
      MedQPasswordTextField($value, $onValueChange, $modifier, $label, $placeholder, $leadingIcon, $isError, $errorMessage, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   private static final Unit MedQSearchBar$lambda$8$lambda$7$lambda$6(Function0 $onFilterClick) {
      $onFilterClick.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit MedQSearchBar$lambda$9(String $query, Function1 $onQueryChange, Modifier $modifier, String $placeholder, Function0 $onFilterClick, int $$changed, int $$default, Composer $composer, int $force) {
      MedQSearchBar($query, $onQueryChange, $modifier, $placeholder, $onFilterClick, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }
}

