package com.medq.app.ui.screens.patient;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.CompositionScopedCoroutineScopeCanceller;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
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
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "inputText"}
)
@SourceDebugExtension({"SMAP\nAskMedQScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AskMedQScreen.kt\ncom/medq/app/ui/screens/patient/AskMedQScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,264:1\n1225#2,6:265\n1225#2,6:271\n1225#2,3:282\n1228#2,3:288\n481#3:277\n480#3,4:278\n484#3,2:285\n488#3:291\n480#4:287\n81#5:292\n107#5,2:293\n*S KotlinDebug\n*F\n+ 1 AskMedQScreen.kt\ncom/medq/app/ui/screens/patient/AskMedQScreenKt\n*L\n43#1:265,6\n51#1:271,6\n53#1:282,3\n53#1:288,3\n53#1:277\n53#1:278,4\n53#1:285,2\n53#1:291\n53#1:287\n51#1:292\n51#1:293,2\n*E\n"})
public final class AskMedQScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void AskMedQScreen(@NotNull final Function0<Unit> onBack, @NotNull Function1<? super String, Unit> onNavigate, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(2016000032);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(onBack) ? 4 : 2);
      }

      if (($dirty & 3) == 2 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(2016000032, $dirty, -1, "com.medq.app.ui.screens.patient.AskMedQScreen (AskMedQScreen.kt:41)");
         }

         $composer.startReplaceGroup(-737158434);
         boolean var8 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var11 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var12 = 0;
            ChatMessage[] var13 = new ChatMessage[]{new ChatMessage((String)null, "Hi! I'm MedQ, your health assistant. How can I help you today?", false, (String)null, 9, (DefaultConstructorMarker)null)};
            Object value$iv = SnapshotStateKt.mutableStateListOf(var13);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         SnapshotStateList var6 = (SnapshotStateList)var10000;
         $composer.endReplaceGroup();
         final SnapshotStateList messages = var6;
         $composer.startReplaceGroup(-737151096);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var34 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int value$iv = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState inputText$delegate = $this$cache$iv;
         final LazyListState listState = LazyListStateKt.rememberLazyListState(0, 0, $composer, 0, 3);
         $i$f$cache = 0;
         int $i$f$rememberCoroutineScope = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var17 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var18 = 0;
            int var19 = 0;
            CoroutineScope var22 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var22);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         String[] var30 = new String[]{"Explain my test report", "Medicine reminders", "Book a test", "General health tips"};
         final List suggestions = CollectionsKt.listOf(var30);
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(447343836, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(447343836, $changed, -1, "com.medq.app.ui.screens.patient.AskMedQScreen.<anonymous> (AskMedQScreen.kt:94)");
                  }

                  MedQTopBarsKt.MedQTopBar("Ask MedQ", onBack, (Function2)ComposableLambdaKt.rememberComposableLambda(2081475370, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(2081475370, $changed, -1, "com.medq.app.ui.screens.patient.AskMedQScreen.<anonymous>.<anonymous> (AskMedQScreen.kt:98)");
                           }

                           $composer.startReplaceGroup(-402717902);
                           boolean var5 = false;
                           SnapshotStateList var6 = messages;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var9 = 0;
                           Object var10000;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var10 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var10000 = value$iv;
                           } else {
                              var10000 = it$iv;
                           }

                           Function0 var3 = (Function0)var10000;
                           $composer.endReplaceGroup();
                           IconButtonKt.IconButton(var3, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$AskMedQScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 196614, 30);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$1$lambda$0(SnapshotStateList $messages) {
                        $messages.clear();
                        $messages.add(new ChatMessage((String)null, "Hi! I'm MedQ, your health assistant. How can I help you today?", false, (String)null, 9, (DefaultConstructorMarker)null));
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), (Modifier)null, $composer, 390, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)ComposableLambdaKt.rememberComposableLambda(-1866461381, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-1866461381, $changed, -1, "com.medq.app.ui.screens.patient.AskMedQScreen.<anonymous> (AskMedQScreen.kt:108)");
                  }

                  Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  long var10002 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  SurfaceKt.Surface-T9BRK9s(var10000, (Shape)null, var10002, 0L, 0.0F, Dp.constructor-impl((float)$this$dp$iv), (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1834631424, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(1834631424, $changed, -1, "com.medq.app.ui.screens.patient.AskMedQScreen.<anonymous>.<anonymous> (AskMedQScreen.kt:113)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 12;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           CoroutineScope var6 = wrapper$iv;
                           LazyListState var7 = listState;
                           MutableState var8 = inputText$delegate;
                           SnapshotStateList var9 = messages;
                           int $changed$iv = 6;
                           int $i$f$Column = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                           Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                           Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                           MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$ivx = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
                           Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$iv = 6 | 896 & $changed$iv$ivx << 6;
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
                           int var24x = 0;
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
                           ColumnScope var108 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                           int var33 = 0;
                           TextStyle var34 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(10), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                           long var35 = ColorKt.getSlate400();
                           Modifier.Companion var37 = Modifier.Companion;
                           int $this$dp$iv = 6;
                           int $i$f$getDp = 0;
                           float var40 = Dp.constructor-impl((float)$this$dp$iv);
                           $i$f$getDp = 4;
                           int $i$f$getDp = 0;
                           float $changed$iv$iv = Dp.constructor-impl((float)$i$f$getDp);
                           Modifier var42 = PaddingKt.padding-qDBjuR0$default((Modifier)var37, $changed$iv$iv, 0.0F, 0.0F, var40, 6, (Object)null);
                           TextKt.Text--4IGK_g("MedQ AI provides general health information and does not replace medical diagnosis.", var42, var35, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var34, $composer, 390, 0, 65528);
                           Modifier var86 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           short var94 = 390;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & var94 >> 3 | 112 & var94 >> 3);
                           int var89 = 112 & var94 << 3;
                           $i$f$getDp = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           $i$f$getDp = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var86);
                           Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                           int $changed$iv$iv$ivx = 6 | 896 & var89 << 6;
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
                           int var51 = 0;
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                           Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                           int var53 = 0;
                           int var55 = 0;
                           if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), $i$f$getDp)) {
                              $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue($i$f$getDp);
                              $this$Layout_u24lambda_u240$iv$iv.apply($i$f$getDp, block$iv$iv$iv);
                           }

                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var56 = 14 & $changed$iv$iv$ivx >> 6;
                           int var58 = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var59 = 6 | 112 & var94 >> 6;
                           RowScope $this$invoke_u24lambda_u245_u24lambda_u244 = (RowScope)RowScopeInstance.INSTANCE;
                           int var62 = 0;
                           String var63 = AskMedQScreenKt.AskMedQScreen$lambda$2(var8);
                           Modifier var64 = RowScope.weight$default($this$invoke_u24lambda_u245_u24lambda_u244, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                           int $this$dp$iv = 24;
                           int $i$f$getDp = 0;
                           RoundedCornerShape var67 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                           OutlinedTextFieldDefaults it$iv = OutlinedTextFieldDefaults.INSTANCE;
                           long var68 = ColorKt.getBlueAccent();
                           long var70 = ColorKt.getSlate200();
                           long var72 = Color.Companion.getWhite-0d7_KjU();
                           long var74 = Color.Companion.getWhite-0d7_KjU();
                           TextFieldColors $i$f$cache = it$iv.colors-0hiis_0(0L, 0L, 0L, 0L, var72, var74, 0L, 0L, 0L, 0L, (TextSelectionColors)null, var68, var70, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 221184, 432, 0, 0, 3072, 2147477455, 4095);
                           String var109 = var63;
                           $composer.startReplaceGroup(-42106985);
                           int invalid$iv = 0;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var80 = 0;
                           Object var113;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var82 = 0;
                              Function1 var10001 = <undefinedtype>::invoke$lambda$5$lambda$4$lambda$1$lambda$0;
                              var109 = var63;
                              Object value$iv = var10001;
                              $composer.updateRememberedValue(value$iv);
                              var113 = value$iv;
                           } else {
                              var113 = it$iv;
                           }

                           Function1 var103 = (Function1)var113;
                           $composer.endReplaceGroup();
                           OutlinedTextFieldKt.OutlinedTextField(var109, var103, var64, false, false, (TextStyle)null, (Function2)null, ComposableSingletons$AskMedQScreenKt.INSTANCE.getLambda-2$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, true, 0, 0, (MutableInteractionSource)null, (Shape)var67, $i$f$cache, $composer, 12582960, 12582912, 0, 1965944);
                           Modifier var110 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 8;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var110, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           $composer.startReplaceGroup(-42080797);
                           boolean var105 = $composer.changedInstance(var6) | $composer.changed(var7);
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int $this$cache$ivx = 0;
                           Object var111;
                           if (!var105 && it$iv != Composer.Companion.getEmpty()) {
                              var111 = it$iv;
                           } else {
                              invalid$iv = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$5$lambda$4$lambda$3$lambda$2;
                              $composer.updateRememberedValue(value$iv);
                              var111 = value$iv;
                           }

                           Function0 var96 = (Function0)var111;
                           $composer.endReplaceGroup();
                           Function0 var112 = var96;
                           Modifier var114 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 48;
                           $i$f$getDp = 0;
                           IconButtonKt.IconButton(var112, BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-3ABfNKs(var114, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), ColorKt.getNavyDark(), (Shape)null, 2, (Object)null), false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$AskMedQScreenKt.INSTANCE.getLambda-3$app_release(), $composer, 196608, 28);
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

                     private static final Unit invoke$lambda$5$lambda$4$lambda$1$lambda$0(MutableState $inputText$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        AskMedQScreenKt.AskMedQScreen$lambda$3($inputText$delegate, it);
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$5$lambda$4$lambda$3$lambda$2(MutableState $inputText$delegate, SnapshotStateList $messages, CoroutineScope $scope, LazyListState $listState) {
                        AskMedQScreenKt.AskMedQScreen$sendUserMessage($messages, $scope, $inputText$delegate, $listState, AskMedQScreenKt.AskMedQScreen$lambda$2($inputText$delegate));
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12779910, 90);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-2101794255, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(PaddingValues paddingValues, Composer $composer, int $changed) {
               Intrinsics.checkNotNullParameter(paddingValues, "paddingValues");
               int $dirty = $changed;
               if (($changed & 6) == 0) {
                  $dirty = $changed | ($composer.changed(paddingValues) ? 4 : 2);
               }

               if (($dirty & 19) == 18 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-2101794255, $dirty, -1, "com.medq.app.ui.screens.patient.AskMedQScreen.<anonymous> (AskMedQScreen.kt:159)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  CoroutineScope var8 = wrapper$iv;
                  LazyListState var9 = listState;
                  List var10 = suggestions;
                  SnapshotStateList var11 = messages;
                  MutableState var12 = inputText$delegate;
                  int $changed$iv = 0;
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
                  int var30 = 14 & $changed$iv$iv$iv >> 6;
                  int var32 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var33 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope $this$invoke_u24lambda_u2412 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var36 = 0;
                  Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  var10000 = PaddingKt.padding-VpY3zN4$default(var10000, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null);
                  Object var10001 = null;
                  $this$dp$iv = 16;
                  $i$f$getDp = 0;
                  PaddingValues var10002 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
                  boolean var10003 = false;
                  $this$dp$iv = 8;
                  $i$f$getDp = 0;
                  Arrangement.Horizontal var10004 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(-402610941);
                  int $this$dp$iv = $composer.changedInstance(var8) | $composer.changed(var9);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var42 = 0;
                  Object var10008;
                  if (!$this$dp$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var43 = false;
                     Object var44 = null;
                     Object var45 = null;
                     Arrangement.Horizontal var46 = var10004;
                     boolean var47 = false;
                     PaddingValues var48 = var10002;
                     Object var49 = null;
                     Modifier var50 = var10000;
                     int var51 = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$12$lambda$3$lambda$2;
                     var10000 = var50;
                     var10001 = var49;
                     var10002 = var48;
                     var10003 = var47;
                     var10004 = var46;
                     var10005 = var45;
                     var10006 = var44;
                     var10007 = var43;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var59 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyRow(var10000, (LazyListState)var10001, var10002, var10003, var10004, (Alignment.Vertical)var10005, (FlingBehavior)var10006, var10007, var59, $composer, 24966, 234);
                  Modifier var60 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default($this$invoke_u24lambda_u2412, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, 1, (Object)null);
                  $this$dp$iv = 16;
                  $i$f$cache = 0;
                  float var81 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 8;
                  $i$f$cache = 0;
                  PaddingValues $this$cache$iv = PaddingKt.PaddingValues-YgX7TsA(var81, Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$cache = 12;
                  int $i$f$getDp = 0;
                  Arrangement.HorizontalOrVertical var66 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$cache));
                  Modifier var82 = var60;
                  LazyListState var83 = var9;
                  var10002 = $this$cache$iv;
                  var10003 = false;
                  Arrangement.Vertical var86 = (Arrangement.Vertical)var66;
                  var10005 = null;
                  var10006 = null;
                  var10007 = false;
                  $composer.startReplaceGroup(-402570761);
                  var42 = 0;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var54 = 0;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     boolean var73 = false;
                     Object var74 = null;
                     Object var75 = null;
                     Arrangement.Vertical var76 = var86;
                     boolean var77 = false;
                     int var55 = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$12$lambda$11$lambda$10;
                     var82 = var60;
                     var83 = var9;
                     var10002 = $this$cache$iv;
                     var10003 = var77;
                     var86 = var76;
                     var10005 = var75;
                     var10006 = var74;
                     var10007 = var73;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  } else {
                     var10008 = it$iv;
                  }

                  Function1 var70 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var82, var83, var10002, var10003, var86, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var70, $composer, 100688256, 232);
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

            private static final Unit invoke$lambda$12$lambda$3$lambda$2(List $suggestions, CoroutineScope $scope, LazyListState $listState, SnapshotStateList $messages, MutableState $inputText$delegate, LazyListScope $this$LazyRow) {
               Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
               Function1 key$iv = null;
               Function1 contentType$iv = AskMedQScreenKt$AskMedQScreen$3$invoke$lambda$12$lambda$3$lambda$2$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyRow.items($suggestions.size(), (Function1)null, new AskMedQScreenKt$AskMedQScreen$3$invoke$lambda$12$lambda$3$lambda$2$$inlined$items$default$3(contentType$iv, $suggestions), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new AskMedQScreenKt$AskMedQScreen$3$invoke$lambda$12$lambda$3$lambda$2$$inlined$items$default$4($suggestions, $scope, $listState, $messages, $inputText$delegate)));
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$12$lambda$11$lambda$10(SnapshotStateList $messages, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = AskMedQScreenKt$AskMedQScreen$3$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items(((List)$messages).size(), (Function1)null, new AskMedQScreenKt$AskMedQScreen$3$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$3(contentType$iv, (List)$messages), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new AskMedQScreenKt$AskMedQScreen$3$invoke$lambda$12$lambda$11$lambda$10$$inlined$items$default$4((List)$messages)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 806879664, 441);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var41 = $composer.endRestartGroup();
      if (var41 != null) {
         var41.updateScope(AskMedQScreenKt::AskMedQScreen$lambda$4);
      }

   }

   private static final String AskMedQScreen$lambda$2(MutableState<String> $inputText$delegate) {
      State $this$getValue$iv = (State)$inputText$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void AskMedQScreen$lambda$3(MutableState<String> $inputText$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $inputText$delegate.setValue(var1);
   }

   private static final void AskMedQScreen$sendUserMessage(final SnapshotStateList<ChatMessage> messages, CoroutineScope scope, MutableState<String> inputText$delegate, final LazyListState listState, String msg) {
      if (!StringsKt.isBlank((CharSequence)msg)) {
         messages.add(new ChatMessage((String)null, msg, true, (String)null, 9, (DefaultConstructorMarker)null));
         AskMedQScreen$lambda$3(inputText$delegate, "");
         String var10000 = msg.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var10000, "toLowerCase(...)");
         String lower = var10000;
         String botReply = !StringsKt.contains$default((CharSequence)lower, (CharSequence)"report", false, 2, (Object)null) && !StringsKt.contains$default((CharSequence)lower, (CharSequence)"mri", false, 2, (Object)null) ? (!StringsKt.contains$default((CharSequence)lower, (CharSequence)"medicine", false, 2, (Object)null) && !StringsKt.contains$default((CharSequence)lower, (CharSequence)"pill", false, 2, (Object)null) && !StringsKt.contains$default((CharSequence)lower, (CharSequence)"dose", false, 2, (Object)null) ? (!StringsKt.contains$default((CharSequence)lower, (CharSequence)"book", false, 2, (Object)null) && !StringsKt.contains$default((CharSequence)lower, (CharSequence)"appointment", false, 2, (Object)null) ? (!StringsKt.contains$default((CharSequence)lower, (CharSequence)"tip", false, 2, (Object)null) && !StringsKt.contains$default((CharSequence)lower, (CharSequence)"health", false, 2, (Object)null) ? "I understand! As your MedQ assistant, I can help explain your diagnostic findings, track medicines, or navigate bookings. Please let me know how I can assist." : "Tip: Consistent hydration, 7-8 hours of sleep, and adhering to scheduled daily medication times significantly boost cardiovascular and metabolic health.") : "You can book diagnostic tests at nearby centers like HarborView Imaging Centre or Medanta Diagnostics. Common options include MRI Brain, CT Scan, X-Ray, and Complete Blood Count (CBC).") : "You have 1 pending dose today: Vitamin D3 (1 tablet at 8:00 PM). Metformin 500mg was marked as taken this morning at 8:00 AM.") : "Your latest MRI Brain report from 15 Nov 2025 at HarborView Imaging Centre showed normal findings with no intracranial lesions or ischemic events detected. You can review and download the full clinical PDF under 'My Reports'.";
         messages.add(new ChatMessage((String)null, botReply, false, (String)null, 9, (DefaultConstructorMarker)null));
         BuildersKt.launch$default(scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     LazyListState var10000 = listState;
                     int var10001 = messages.size() - 1;
                     Continuation var10003 = (Continuation)this;
                     this.label = 1;
                     if (LazyListState.animateScrollToItem$default(var10000, var10001, 0, var10003, 2, (Object)null) == var2) {
                        return var2;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     break;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               return Unit.INSTANCE;
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
               return (Continuation)(new <anonymous constructor>($completion));
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
               return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
         }, 3, (Object)null);
      }
   }

   private static final Unit AskMedQScreen$lambda$4(Function0 $onBack, Function1 $onNavigate, int $$changed, Composer $composer, int $force) {
      AskMedQScreen($onBack, $onNavigate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

