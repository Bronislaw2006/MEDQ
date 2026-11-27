package com.medq.app.ui.screens.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.PhoneKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.IntState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import androidx.compose.ui.window.DialogProperties;
import com.medq.app.R.drawable;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "selectedTab", "", "input", "", "showDialog", ""}
)
@SourceDebugExtension({"SMAP\nForgotPasswordScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ForgotPasswordScreen.kt\ncom/medq/app/ui/screens/auth/ForgotPasswordScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 4 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 5 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 6 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 7 Composer.kt\nandroidx/compose/runtime/Updater\n+ 8 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 9 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n+ 10 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,243:1\n1225#2,6:244\n1225#2,6:250\n1225#2,6:256\n1225#2,6:262\n1225#2,6:388\n1225#2,6:395\n1225#2,6:407\n1225#2,6:414\n1225#2,6:421\n149#3:268\n149#3:305\n149#3:338\n149#3:343\n149#3:344\n149#3:345\n149#3:346\n149#3:347\n149#3:348\n149#3:349\n149#3:350\n149#3:351\n149#3:352\n149#3:394\n149#3:401\n149#3:406\n149#3:413\n149#3:420\n86#4:269\n83#4,6:270\n89#4:304\n93#4:430\n79#5,6:276\n86#5,4:291\n90#5,2:301\n79#5,6:309\n86#5,4:324\n90#5,2:334\n94#5:341\n79#5,6:359\n86#5,4:374\n90#5,2:384\n94#5:404\n94#5:429\n368#6,9:282\n377#6:303\n368#6,9:315\n377#6:336\n378#6,2:339\n368#6,9:365\n377#6:386\n378#6,2:402\n378#6,2:427\n4034#7,6:295\n4034#7,6:328\n4034#7,6:378\n99#8,3:306\n102#8:337\n106#8:342\n99#8:353\n97#8,5:354\n102#8:387\n106#8:405\n78#9:431\n111#9,2:432\n81#10:434\n107#10,2:435\n81#10:437\n107#10,2:438\n*S KotlinDebug\n*F\n+ 1 ForgotPasswordScreen.kt\ncom/medq/app/ui/screens/auth/ForgotPasswordScreenKt\n*L\n32#1:244,6\n33#1:250,6\n34#1:256,6\n38#1:262,6\n155#1:388,6\n184#1:395,6\n217#1:407,6\n226#1:414,6\n239#1:421,6\n79#1:268\n82#1:305\n101#1:338\n105#1:343\n109#1:344\n111#1:345\n123#1:346\n134#1:347\n143#1:348\n149#1:349\n150#1:350\n151#1:351\n152#1:352\n159#1:394\n188#1:401\n213#1:406\n222#1:413\n233#1:420\n75#1:269\n75#1:270,6\n75#1:304\n75#1:430\n75#1:276,6\n75#1:291,4\n75#1:301,2\n85#1:309,6\n85#1:324,4\n85#1:334,2\n85#1:341\n146#1:359,6\n146#1:374,4\n146#1:384,2\n146#1:404\n75#1:429\n75#1:282,9\n75#1:303\n85#1:315,9\n85#1:336\n85#1:339,2\n146#1:365,9\n146#1:386\n146#1:402,2\n75#1:427,2\n75#1:295,6\n85#1:328,6\n146#1:378,6\n85#1:306,3\n85#1:337\n85#1:342\n146#1:353\n146#1:354,5\n146#1:387\n146#1:405\n32#1:431\n32#1:432,2\n33#1:434\n33#1:435,2\n34#1:437\n34#1:438,2\n*E\n"})
public final class ForgotPasswordScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void ForgotPasswordScreen(@NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(-2076054528);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(onBack) ? 4 : 2);
      }

      if (($dirty & 3) == 2 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2076054528, $dirty, -1, "com.medq.app.ui.screens.auth.ForgotPasswordScreen (ForgotPasswordScreen.kt:30)");
         }

         $composer.startReplaceGroup(-516042791);
         boolean var7 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var10 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var11 = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableIntState var5 = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         final MutableIntState selectedTab$delegate = var5;
         $composer.startReplaceGroup(-516040265);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var97 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var12 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState showDialog$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState input$delegate = showDialog$delegate;
         $composer.startReplaceGroup(-516038534);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var102 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         showDialog$delegate = $this$cache$iv;
         $composer.startReplaceGroup(-516035988);
         if (ForgotPasswordScreen$lambda$7($this$cache$iv)) {
            $composer.startReplaceGroup(-516035026);
            $i$f$cache = 0;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var102 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var106 = 0;
               Object value$iv = ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$10$lambda$9;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 $this$dp$iv = (Function0)var10000;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0($this$dp$iv, (Function2)ComposableLambdaKt.rememberComposableLambda(-1069695725, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1069695725, $changed, -1, "com.medq.app.ui.screens.auth.ForgotPasswordScreen.<anonymous> (ForgotPasswordScreen.kt:61)");
                     }

                     $composer.startReplaceGroup(1900892538);
                     boolean invalid$iv = $composer.changed(onBack);
                     Function0 var6 = onBack;
                     MutableState var7 = showDialog$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var10 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var11 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$ForgotPasswordScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(Function0 $onBack, MutableState $showDialog$delegate) {
                  ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$8($showDialog$delegate, false);
                  $onBack.invoke();
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Modifier)null, (Function2)null, ComposableSingletons$ForgotPasswordScreenKt.INSTANCE.getLambda-2$app_release(), ComposableSingletons$ForgotPasswordScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(-1529279058, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1529279058, $changed, -1, "com.medq.app.ui.screens.auth.ForgotPasswordScreen.<anonymous> (ForgotPasswordScreen.kt:54)");
                     }

                     String var3 = "A password recovery instruction has been sent to " + ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$4(input$delegate) + ". Please check your inbox.";
                     TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                     long var5 = ColorKt.getSlate600();
                     TextKt.Text--4IGK_g(var3, (Modifier)null, var5, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var4, $composer, 0, 0, 65530);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1794102, 0, 16268);
         }

         $composer.endReplaceGroup();
         Modifier var208 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), ColorKt.getBlueBackground(), (Shape)null, 2, (Object)null);
         int $this$dp$iv = 24;
         $i$f$cache = 0;
         Modifier var84 = PaddingKt.padding-3ABfNKs(var208, Dp.constructor-impl((float)$this$dp$iv));
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getCenterHorizontally();
         $i$f$cache = 384;
         int $i$f$Column = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var84);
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
         int var30 = 6 | 112 & $i$f$cache >> 6;
         ColumnScope var209 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var33 = 0;
         Modifier var210 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var210, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Modifier modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         int $i$f$cache = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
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
         int $changed = 6 | 112 & $i$f$cache >> 6;
         RowScope var211 = (RowScope)RowScopeInstance.INSTANCE;
         int var60 = 0;
         IconButtonKt.IconButton(onBack, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$ForgotPasswordScreenKt.INSTANCE.getLambda-4$app_release(), $composer, 196608 | 14 & $dirty, 30);
         Painter var212 = PainterResources_androidKt.painterResource(drawable.ic_medq_logo, $composer, 0);
         Modifier var10002 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         ImageKt.Image(var212, "MedQ Logo", SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 432, 120);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var213 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 32;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var213, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         $i$f$getDp = 20;
         int $i$f$getDp = 0;
         RoundedCornerShape $this$dp$iv = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
         long var63 = ColorKt.getBluePastel();
         var213 = (Modifier)Modifier.Companion;
         $i$f$Row = 80;
         int $i$f$getDp = 0;
         SurfaceKt.Surface-T9BRK9s(SizeKt.size-3ABfNKs(var213, Dp.constructor-impl((float)$i$f$Row)), (Shape)$this$dp$iv, var63, 0L, 0.0F, 0.0F, (BorderStroke)null, ComposableSingletons$ForgotPasswordScreenKt.INSTANCE.getLambda-5$app_release(), $composer, 12582918, 120);
         var213 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 24;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var213, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $i$f$getDp = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineMedium();
         FontWeight $i$f$getDp = FontWeight.Companion.getBold();
         long var65 = TextUnitKt.getSp(24);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default($i$f$getDp, 0L, var65, $i$f$getDp, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         var63 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g("Forgot Password", (Modifier)null, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 6, 0, 65530);
         var213 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 8;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var213, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
         var63 = ColorKt.getSlate500();
         $i$f$cache = TextAlign.Companion.getCenter-e0LSkKk();
         TextKt.Text--4IGK_g("Enter your registered email or phone number\nto receive a reset link.", (Modifier)null, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, TextAlign.box-impl($i$f$cache), 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 6, 0, 65018);
         var213 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 28;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var213, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         var213 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         $this$dp$iv = 48;
         $i$f$getDp = 0;
         var213 = SizeKt.height-3ABfNKs(var213, Dp.constructor-impl((float)$this$dp$iv));
         long var10001 = Color.Companion.getWhite-0d7_KjU();
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         var213 = BackgroundKt.background-bw27NRU(var213, var10001, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)));
         $this$dp$iv = 4;
         $i$f$getDp = 0;
         Modifier $this$dp$iv = PaddingKt.padding-3ABfNKs(var213, Dp.constructor-impl((float)$this$dp$iv));
         $i$f$getDp = 4;
         int $i$f$getDp = 0;
         Arrangement.Horizontal $i$f$getDp = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
         $i$f$cache = 48;
         $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy($i$f$getDp, verticalAlignment$iv, $composer, 14 & $i$f$cache >> 3 | 112 & $i$f$cache >> 3);
         $changed$iv$iv = 112 & $i$f$cache << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$iv);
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
         $changed = 6 | 112 & $i$f$cache >> 6;
         RowScope $this$ForgotPasswordScreen_u24lambda_u2423_u24lambda_u2416 = (RowScope)RowScopeInstance.INSTANCE;
         var60 = 0;
         $composer.startReplaceGroup(1038457769);
         $i$f$getDp = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var69 = 0;
         Object var221;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var70 = 0;
            Object value$iv = ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$23$lambda$16$lambda$13$lambda$12;
            $composer.updateRememberedValue(value$iv);
            var221 = value$iv;
         } else {
            var221 = it$iv;
         }

         Function0 var72 = (Function0)var221;
         $composer.endReplaceGroup();
         Function0 var222 = var72;
         Modifier var232 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$ForgotPasswordScreen_u24lambda_u2423_u24lambda_u2416, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, 1, (Object)null);
         int $this$dp$iv = 8;
         $this$dp$iv = 0;
         SurfaceKt.Surface-o_FOJdg(var222, var232, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), ForgotPasswordScreen$lambda$1(selectedTab$delegate) == 0 ? ColorKt.getBluePastel() : Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1570733732, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1570733732, $changed, -1, "com.medq.app.ui.screens.auth.ForgotPasswordScreen.<anonymous>.<anonymous>.<anonymous> (ForgotPasswordScreen.kt:161)");
                  }

                  Alignment.Vertical var3 = Alignment.Companion.getCenterVertically();
                  Arrangement.HorizontalOrVertical var4 = Arrangement.INSTANCE.getCenter();
                  MutableIntState var6 = selectedTab$delegate;
                  int $changed$iv = 432;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var4, var3, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                  int var19 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var21 = 0;
                  int var23 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var24 = 14 & $changed$iv$iv$iv >> 6;
                  int var26 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var27 = 6 | 112 & $changed$iv >> 6;
                  RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                  int var30 = 0;
                  ImageVector var31 = EmailKt.getEmail(Filled.INSTANCE);
                  long var32 = ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$1(var6) == 0 ? ColorKt.getBlueAccent() : ColorKt.getSlate500();
                  Modifier var41 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  Modifier var36 = SizeKt.size-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var31, (String)null, var36, var32, $composer, 432, 0);
                  var41 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle var39 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$1(var6) == 0 ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  var32 = ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$1(var6) == 0 ? ColorKt.getBlueAccent() : ColorKt.getSlate500();
                  TextKt.Text--4IGK_g("Email", (Modifier)null, var32, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var39, $composer, 6, 0, 65530);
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
         }, $composer, 54), $composer, 6, 6, 996);
         $composer.startReplaceGroup(1038497705);
         $i$f$getDp = 0;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var69 = 0;
         Object var223;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var198 = 0;
            Object value$iv = ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$23$lambda$16$lambda$15$lambda$14;
            $composer.updateRememberedValue(value$iv);
            var223 = value$iv;
         } else {
            var223 = it$iv;
         }

         Function0 var201 = (Function0)var223;
         $composer.endReplaceGroup();
         Function0 var224 = var201;
         var232 = SizeKt.fillMaxHeight$default(RowScope.weight$default($this$ForgotPasswordScreen_u24lambda_u2423_u24lambda_u2416, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, 1, (Object)null);
         int $this$dp$iv = 8;
         $this$dp$iv = 0;
         SurfaceKt.Surface-o_FOJdg(var224, var232, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), ForgotPasswordScreen$lambda$1(selectedTab$delegate) == 1 ? ColorKt.getBluePastel() : Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(2028923219, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(2028923219, $changed, -1, "com.medq.app.ui.screens.auth.ForgotPasswordScreen.<anonymous>.<anonymous>.<anonymous> (ForgotPasswordScreen.kt:190)");
                  }

                  Alignment.Vertical var3 = Alignment.Companion.getCenterVertically();
                  Arrangement.HorizontalOrVertical var4 = Arrangement.INSTANCE.getCenter();
                  MutableIntState var6 = selectedTab$delegate;
                  int $changed$iv = 432;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var4, var3, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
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
                  int var19 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var21 = 0;
                  int var23 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var24 = 14 & $changed$iv$iv$iv >> 6;
                  int var26 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var27 = 6 | 112 & $changed$iv >> 6;
                  RowScope var10000 = (RowScope)RowScopeInstance.INSTANCE;
                  int var30 = 0;
                  ImageVector var31 = PhoneKt.getPhone(Filled.INSTANCE);
                  long var32 = ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$1(var6) == 1 ? ColorKt.getBlueAccent() : ColorKt.getSlate500();
                  Modifier var41 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  Modifier var36 = SizeKt.size-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv));
                  IconKt.Icon-ww6aTOc(var31, (String)null, var36, var32, $composer, 432, 0);
                  var41 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var41, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle var39 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$1(var6) == 1 ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                  var32 = ForgotPasswordScreenKt.ForgotPasswordScreen$lambda$1(var6) == 1 ? ColorKt.getBlueAccent() : ColorKt.getSlate500();
                  TextKt.Text--4IGK_g("Phone Number", (Modifier)null, var32, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var39, $composer, 6, 0, 65530);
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
         }, $composer, 54), $composer, 6, 6, 996);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var225 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 20;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var225, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var226 = ForgotPasswordScreen$lambda$4(input$delegate);
         $composer.startReplaceGroup(1901066373);
         boolean invalid$iv = false;
         $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var160 = 0;
         Object var235;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var73 = var226;
            $changed$iv$iv = 0;
            Function1 var234 = ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$23$lambda$18$lambda$17;
            var226 = var73;
            Object value$iv = var234;
            $composer.updateRememberedValue(value$iv);
            var235 = value$iv;
         } else {
            var235 = it$iv;
         }

         Function1 var122 = (Function1)var235;
         $composer.endReplaceGroup();
         MedQTextFieldsKt.MedQTextField(var226, var122, (Modifier)null, (String)null, ForgotPasswordScreen$lambda$1(selectedTab$delegate) == 0 ? "Enter your email address" : "Enter your phone number", ForgotPasswordScreen$lambda$1(selectedTab$delegate) == 0 ? EmailKt.getEmail(Filled.INSTANCE) : PhoneKt.getPhone(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 48, 0, 4044);
         Modifier var227 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 24;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var227, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var228 = "Send Reset Link";
         $composer.startReplaceGroup(1901078088);
         invalid$iv = false;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var160 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var203 = "Send Reset Link";
            $changed$iv$iv = 0;
            Function0 var236 = ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$23$lambda$20$lambda$19;
            var228 = var203;
            Object value$iv = var236;
            $composer.updateRememberedValue(value$iv);
            var235 = value$iv;
         } else {
            var235 = it$iv;
         }

         Function0 var124 = (Function0)var235;
         $composer.endReplaceGroup();
         MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var228, var124, (Modifier)null, false, false, (ImageVector)null, 0L, 0L, $composer, 54, 252);
         Modifier var229 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 24;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var229, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle var126 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         var63 = ColorKt.getBlueAccent();
         var229 = (Modifier)Modifier.Companion;
         boolean var238 = false;
         Object var239 = null;
         Object var10003 = null;
         $composer.startReplaceGroup(1901090659);
         $changed$iv$iv = ($dirty & 14) == 4;
         $i$f$Layout = 0;
         Object it$iv = $composer.rememberedValue();
         int var173 = 0;
         Object var10004;
         if (!$changed$iv$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var74 = null;
            Object var75 = null;
            boolean var76 = false;
            Modifier var204 = var229;
            int var175 = 0;
            Function0 value$iv = ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$23$lambda$22$lambda$21;
            var229 = var204;
            var238 = var76;
            var239 = var75;
            var10003 = var74;
            $composer.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 var157 = (Function0)var10004;
         $composer.endReplaceGroup();
         Modifier var152 = ClickableKt.clickable-XHw0xAI$default(var229, var238, (String)var239, (Role)var10003, var157, 7, (Object)null);
         TextKt.Text--4IGK_g("Back to Login", var152, var63, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var126, $composer, 6, 0, 65528);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var231 = $composer.endRestartGroup();
      if (var231 != null) {
         var231.updateScope(ForgotPasswordScreenKt::ForgotPasswordScreen$lambda$24);
      }

   }

   private static final int ForgotPasswordScreen$lambda$1(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void ForgotPasswordScreen$lambda$2(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final String ForgotPasswordScreen$lambda$4(MutableState<String> $input$delegate) {
      State $this$getValue$iv = (State)$input$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void ForgotPasswordScreen$lambda$5(MutableState<String> $input$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $input$delegate.setValue(var1);
   }

   private static final boolean ForgotPasswordScreen$lambda$7(MutableState<Boolean> $showDialog$delegate) {
      State $this$getValue$iv = (State)$showDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void ForgotPasswordScreen$lambda$8(MutableState<Boolean> $showDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showDialog$delegate.setValue(value$iv);
   }

   private static final Unit ForgotPasswordScreen$lambda$10$lambda$9(MutableState $showDialog$delegate) {
      ForgotPasswordScreen$lambda$8($showDialog$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit ForgotPasswordScreen$lambda$23$lambda$16$lambda$13$lambda$12(MutableIntState $selectedTab$delegate) {
      ForgotPasswordScreen$lambda$2($selectedTab$delegate, 0);
      return Unit.INSTANCE;
   }

   private static final Unit ForgotPasswordScreen$lambda$23$lambda$16$lambda$15$lambda$14(MutableIntState $selectedTab$delegate) {
      ForgotPasswordScreen$lambda$2($selectedTab$delegate, 1);
      return Unit.INSTANCE;
   }

   private static final Unit ForgotPasswordScreen$lambda$23$lambda$18$lambda$17(MutableState $input$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      ForgotPasswordScreen$lambda$5($input$delegate, it);
      return Unit.INSTANCE;
   }

   private static final Unit ForgotPasswordScreen$lambda$23$lambda$20$lambda$19(MutableState $input$delegate, MutableState $showDialog$delegate) {
      if (!StringsKt.isBlank((CharSequence)ForgotPasswordScreen$lambda$4($input$delegate))) {
         ForgotPasswordScreen$lambda$8($showDialog$delegate, true);
      }

      return Unit.INSTANCE;
   }

   private static final Unit ForgotPasswordScreen$lambda$23$lambda$22$lambda$21(Function0 $onBack) {
      $onBack.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit ForgotPasswordScreen$lambda$24(Function0 $onBack, int $$changed, Composer $composer, int $force) {
      ForgotPasswordScreen($onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

