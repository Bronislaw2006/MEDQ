package com.medq.app.ui.screens.patient;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.StarKt;
import androidx.compose.material3.IconButtonDefaults;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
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
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.Brush.Companion;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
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
import com.medq.app.data.model.DiagnosticCenter;
import com.medq.app.data.model.DiagnosticTest;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.BadgeStyle;
import com.medq.app.ui.components.MedQBadgesKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "center", "Lcom/medq/app/data/model/DiagnosticCenter;", "tests", "", "Lcom/medq/app/data/model/DiagnosticTest;", "selectedTab", "", "selectedCategory", "searchQuery"}
)
@SourceDebugExtension({"SMAP\nDiagnosticCenterDetailScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DiagnosticCenterDetailScreen.kt\ncom/medq/app/ui/screens/patient/DiagnosticCenterDetailScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 5 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,392:1\n1225#2,6:393\n1225#2,6:399\n1225#2,6:405\n1225#2,6:411\n1225#2,6:417\n774#3:423\n865#3,2:424\n81#4:426\n107#4,2:427\n81#4:429\n81#4:433\n107#4,2:434\n81#4:436\n107#4,2:437\n78#5:430\n111#5,2:431\n*S KotlinDebug\n*F\n+ 1 DiagnosticCenterDetailScreen.kt\ncom/medq/app/ui/screens/patient/DiagnosticCenterDetailScreenKt\n*L\n43#1:393,6\n45#1:399,6\n46#1:405,6\n47#1:411,6\n49#1:417,6\n57#1:423\n57#1:424,2\n43#1:426\n43#1:427,2\n44#1:429\n46#1:433\n46#1:434,2\n47#1:436\n47#1:437,2\n45#1:430\n45#1:431,2\n*E\n"})
public final class DiagnosticCenterDetailScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void DiagnosticCenterDetailScreen(@NotNull final String centerId, @NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @NotNull final Function1<? super String, Unit> onTestSelected, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      Intrinsics.checkNotNullParameter(onTestSelected, "onTestSelected");
      $composer = $composer.startRestartGroup(1899862292);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(centerId) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= (($changed & 64) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onTestSelected) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1899862292, $dirty, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen (DiagnosticCenterDetailScreen.kt:41)");
         }

         $composer.startReplaceGroup(2089219118);
         boolean var10 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var13 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState var8 = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState center$delegate = var8;
         State tests$delegate = SnapshotStateKt.collectAsState(repository.getTestsForCenter(centerId), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(2089224539);
         boolean invalid$iv = false;
         var13 = 0;
         Object it$iv = $composer.rememberedValue();
         int var15 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableIntState selectedCategory$delegate = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         final MutableIntState selectedTab$delegate = selectedCategory$delegate;
         $composer.startReplaceGroup(2089227968);
         var13 = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var50 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("Popular", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState searchQuery$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState selectedCategory$delegate = searchQuery$delegate;
         $composer.startReplaceGroup(2089229945);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var55 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         searchQuery$delegate = $this$cache$iv;
         String var64 = centerId;
         $composer.startReplaceGroup(2089231991);
         $i$f$cache = (($dirty & 112) == 32 || ($dirty & 64) != 0 && $composer.changedInstance(repository)) | ($dirty & 14) == 4;
         $i$f$cache = 0;
         it$iv = $composer.rememberedValue();
         var55 = 0;
         Object var68;
         if (!$i$f$cache && it$iv != Composer.Companion.getEmpty()) {
            var68 = it$iv;
         } else {
            int var58 = 0;
            Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               Object L$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  MutableState var7;
                  DiagnosticCenter var10;
                  label26: {
                     MutableState var2;
                     label29: {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var5;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var2 = center$delegate;
                              var5 = repository;
                              String var10001 = centerId;
                              Continuation var10002 = (Continuation)this;
                              this.L$0 = var2;
                              this.label = 1;
                              var5 = (MedQRepository)var5.getCenterById(var10001, var10002);
                              if (var5 == var3) {
                                 return var3;
                              }
                              break;
                           case 1:
                              var2 = (MutableState)this.L$0;
                              ResultKt.throwOnFailure($result);
                              var5 = (MedQRepository)$result;
                              break;
                           case 2:
                              var2 = (MutableState)this.L$0;
                              ResultKt.throwOnFailure($result);
                              var10000 = $result;
                              break label29;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var10 = var5;
                        var7 = var2;
                        var10 = var10;
                        if (var10 != null) {
                           break label26;
                        }

                        var2 = var2;
                        var5 = repository;
                        Continuation var12 = (Continuation)this;
                        this.L$0 = var2;
                        this.label = 2;
                        var10000 = var5.getCenterById("c1", var12);
                        if (var10000 == var3) {
                           return var3;
                        }
                     }

                     var10 = (DiagnosticCenter)var10000;
                     var7 = var2;
                     var10 = var10;
                  }

                  DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$2(var7, var10);
                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            };
            var64 = centerId;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var68 = value$iv;
         }

         Function2 currentCenter = (Function2)var68;
         $composer.endReplaceGroup();
         EffectsKt.LaunchedEffect(var64, currentCenter, $composer, 14 & $dirty);
         DiagnosticCenter var65 = DiagnosticCenterDetailScreen$lambda$1(center$delegate);
         if (var65 == null) {
            if (ComposerKt.isTraceInProgress()) {
               ComposerKt.traceEventEnd();
            }

            ScopeUpdateScope var66 = $composer.endRestartGroup();
            if (var66 != null) {
               var66.updateScope(DiagnosticCenterDetailScreenKt::DiagnosticCenterDetailScreen$lambda$14);
            }

            return;
         }

         final DiagnosticCenter currentCenter = var65;
         String[] displayedTests = new String[]{"Popular", "Blood Tests", "Imaging", "Heart", "Wellness", "Others"};
         final List testCategories = CollectionsKt.listOf(displayedTests);
         Iterable $this$filter$iv = (Iterable)DiagnosticCenterDetailScreen$lambda$3(tests$delegate);
         int $i$f$filter = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         int $i$f$filterTo = 0;

         for(Object element$iv$iv : $this$filter$iv) {
            DiagnosticTest test = (DiagnosticTest)element$iv$iv;
            int var23 = 0;
            if ((StringsKt.isBlank((CharSequence)DiagnosticCenterDetailScreen$lambda$11(searchQuery$delegate)) || StringsKt.contains((CharSequence)test.getName(), (CharSequence)DiagnosticCenterDetailScreen$lambda$11(searchQuery$delegate), true)) && (Intrinsics.areEqual(DiagnosticCenterDetailScreen$lambda$8(selectedCategory$delegate), "Popular") || StringsKt.contains((CharSequence)test.getCategory(), (CharSequence)DiagnosticCenterDetailScreen$lambda$8(selectedCategory$delegate), true))) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List displayedTests = (List)destination$iv$iv;
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(641586341, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(641586341, $dirty, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous> (DiagnosticCenterDetailScreen.kt:64)");
                  }

                  Modifier var10000 = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  Object var10001 = null;
                  int $this$dp$iv = 24;
                  int $i$f$getDp = 0;
                  PaddingValues var10002 = PaddingKt.PaddingValues-a9UjIt4$default(0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 7, (Object)null);
                  boolean var10003 = false;
                  Object var10004 = null;
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(-772895448);
                  boolean invalid$iv = $composer.changed(currentCenter) | $composer.changed(onBack) | $composer.changedInstance(displayedTests) | $composer.changed(onTestSelected);
                  List var8 = displayedTests;
                  DiagnosticCenter var9 = currentCenter;
                  Function0 var10 = onBack;
                  MutableIntState var11 = selectedTab$delegate;
                  MutableState var12 = searchQuery$delegate;
                  List var13 = testCategories;
                  MutableState var14 = selectedCategory$delegate;
                  Function1 var15 = onTestSelected;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var18 = 0;
                  Object var10008;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var28x = false;
                     Object var27 = null;
                     Object var26 = null;
                     Object var25 = null;
                     boolean var24 = false;
                     PaddingValues var23 = var10002;
                     Object var22 = null;
                     Modifier var21 = var10000;
                     int var19 = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$2$lambda$1;
                     var10000 = var21;
                     var10001 = var22;
                     var10002 = var23;
                     var10003 = var24;
                     var10004 = var25;
                     var10005 = var26;
                     var10006 = var27;
                     var10007 = var28x;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var30 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var10000, (LazyListState)var10001, var10002, var10003, (Arrangement.Vertical)var10004, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var30, $composer, 384, 250);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }

            private static final Unit invoke$lambda$2$lambda$1(List $displayedTests, final DiagnosticCenter $currentCenter, final Function0 $onBack, final MutableIntState $selectedTab$delegate, final MutableState $searchQuery$delegate, final List $testCategories, final MutableState $selectedCategory$delegate, Function1 $onTestSelected, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               LazyListScope.item$default($this$LazyColumn, (Object)null, (Object)null, (Function3)ComposableLambdaKt.composableLambdaInstance(-15464903, true, new Function3<LazyItemScope, Composer, Integer, Unit>() {
                  @Composable
                  @ComposableTarget(
                     applier = "androidx.compose.ui.UiComposable"
                  )
                  public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                     Intrinsics.checkNotNullParameter($this$item, "$this$item");
                     if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                     } else {
                        if (ComposerKt.isTraceInProgress()) {
                           ComposerKt.traceEventStart(-15464903, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:72)");
                        }

                        Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                        int $this$dp$iv = 200;
                        int $i$f$getDp = 0;
                        Modifier modifier$iv = SizeKt.height-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                        DiagnosticCenter var7 = $currentCenter;
                        Function0 var8 = $onBack;
                        int $changed$iv = 6;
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
                        Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                        int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$iv << 6;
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

                        label86: {
                           Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                           int var26 = 14 & $changed$iv$iv$ivx >> 6;
                           int var28x = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                           int var29 = 6 | 112 & $changed$iv >> 6;
                           BoxScope var82 = (BoxScope)BoxScopeInstance.INSTANCE;
                           int var32 = 0;
                           if (var33 != null) {
                              switch (var33) {
                                 case "center_fallback":
                                    var83 = drawable.center_fallback;
                                    break label86;
                                 case "center_lifecare":
                                    var83 = drawable.center_lifecare;
                                    break label86;
                                 case "center_harborview":
                                    var83 = drawable.center_harborview;
                                    break label86;
                                 case "center_cityscan":
                                    var83 = drawable.center_cityscan;
                                    break label86;
                                 case "center_medanta":
                                    var83 = drawable.center_medanta;
                                    break label86;
                              }
                           }

                           var83 = drawable.center_fallback;
                        }

                        int fallbackResId = var83;
                        CharSequence var70 = (CharSequence)var7.getPhotoUrl();
                        if (var70 != null && !StringsKt.isBlank(var70)) {
                           $composer.startReplaceGroup(-1454095197);
                           String var71 = var7.getPhotoUrl();
                           String var35 = var7.getName();
                           Modifier var36 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           ContentScale var37 = ContentScale.Companion.getCrop();
                           Painter var38 = PainterResources_androidKt.painterResource(fallbackResId, $composer, 0);
                           Painter var39 = PainterResources_androidKt.painterResource(fallbackResId, $composer, 0);
                           SingletonAsyncImageKt.AsyncImage-Vb_qNX0(var71, var35, var36, var38, var39, (Painter)null, (Function1)null, (Function1)null, (Function1)null, (Alignment)null, var37, 0.0F, (ColorFilter)null, 0, false, (EqualityDelegate)null, $composer, 384, 6, 64480);
                           $composer.endReplaceGroup();
                        } else {
                           $composer.startReplaceGroup(-1453607567);
                           ImageKt.Image(PainterResources_androidKt.painterResource(fallbackResId, $composer, 0), var7.getName(), SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Alignment)null, ContentScale.Companion.getCrop(), 0.0F, (ColorFilter)null, $composer, 24960, 104);
                           $composer.endReplaceGroup();
                        }

                        var10000 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                        Brush.Companion var10001 = Brush.Companion;
                        Color[] var72 = new Color[]{Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.getNavyDark(), 0.5F, 0.0F, 0.0F, 0.0F, 14, (Object)null)), Color.box-impl(Color.Companion.getTransparent-0d7_KjU()), Color.box-impl(Color.copy-wmQWz5c$default(ColorKt.getNavyDark(), 0.7F, 0.0F, 0.0F, 0.0F, 14, (Object)null))};
                        BoxKt.Box(BackgroundKt.background$default(var10000, Companion.verticalGradient-8A-3gB4$default(var10001, CollectionsKt.listOf(var72), 0.0F, 0.0F, 0, 14, (Object)null), (Shape)null, 0.0F, 6, (Object)null), $composer, 0);
                        var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                        int $this$dp$iv = 16;
                        int $i$f$getDp = 0;
                        Modifier var74 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                        Arrangement.Horizontal var76 = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                        Alignment.Vertical var77 = Alignment.Companion.getCenterVertically();
                        short var78 = 438;
                        int $i$f$Row = 0;
                        ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(var76, var77, $composer, 14 & var78 >> 3 | 112 & var78 >> 3);
                        int $changed$iv$ivx = 112 & var78 << 3;
                        int $i$f$Layout = 0;
                        ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                        int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                        CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                        Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var74);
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
                        int var54 = 14 & $changed$iv$iv$iv >> 6;
                        int var56 = 0;
                        ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                        int var57 = 6 | 112 & var78 >> 6;
                        RowScope var86 = (RowScope)RowScopeInstance.INSTANCE;
                        int var60 = 0;
                        IconButtonKt.IconButton(var8, (Modifier)null, false, IconButtonDefaults.INSTANCE.iconButtonColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, (Object)null), 0L, 0L, 0L, $composer, 6 | IconButtonDefaults.$stable << 12, 14), (MutableInteractionSource)null, ComposableSingletons$DiagnosticCenterDetailScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 196608, 22);
                        $composer.startReplaceGroup(1088945030);
                        boolean var62 = false;
                        int $i$f$cache = 0;
                        Object it$iv = $composer.rememberedValue();
                        int var65 = 0;
                        Object var87;
                        if (it$iv == Composer.Companion.getEmpty()) {
                           int var66 = 0;
                           Object value$iv = <undefinedtype>::invoke$lambda$3$lambda$2$lambda$1$lambda$0;
                           $composer.updateRememberedValue(value$iv);
                           var87 = value$iv;
                        } else {
                           var87 = it$iv;
                        }

                        Function0 var67 = (Function0)var87;
                        $composer.endReplaceGroup();
                        IconButtonKt.IconButton(var67, (Modifier)null, false, IconButtonDefaults.INSTANCE.iconButtonColors-ro_MJ88(Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, (Object)null), 0L, 0L, 0L, $composer, 6 | IconButtonDefaults.$stable << 12, 14), (MutableInteractionSource)null, ComposableSingletons$DiagnosticCenterDetailScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 196614, 22);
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

                  private static final Unit invoke$lambda$3$lambda$2$lambda$1$lambda$0() {
                     return Unit.INSTANCE;
                  }
               }), 3, (Object)null);
               LazyListScope.item$default($this$LazyColumn, (Object)null, (Object)null, (Function3)ComposableLambdaKt.composableLambdaInstance(1330931888, true, new Function3<LazyItemScope, Composer, Integer, Unit>() {
                  @Composable
                  @ComposableTarget(
                     applier = "androidx.compose.ui.UiComposable"
                  )
                  public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                     Intrinsics.checkNotNullParameter($this$item, "$this$item");
                     if (($changed & 17) == 16 && $composer.getSkipping()) {
                        $composer.skipToGroupEnd();
                     } else {
                        if (ComposerKt.isTraceInProgress()) {
                           ComposerKt.traceEventStart(1330931888, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:154)");
                        }

                        Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                        int $this$dp$iv = -16;
                        int $i$f$getDp = 0;
                        var10000 = OffsetKt.offset-VpY3zN4$default(var10000, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null);
                        $this$dp$iv = 20;
                        $i$f$getDp = 0;
                        float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                        $this$dp$iv = 20;
                        $i$f$getDp = 0;
                        SurfaceKt.Surface-T9BRK9s(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-a9UjIt4$default(var10001, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 12, (Object)null), Color.Companion.getWhite-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1986690443, true, new Function2<Composer, Integer, Unit>() {
                           @Composable
                           @ComposableTarget(
                              applier = "androidx.compose.ui.UiComposable"
                           )
                           public final void invoke(Composer $composer, int $changed) {
                              if (($changed & 3) == 2 && $composer.getSkipping()) {
                                 $composer.skipToGroupEnd();
                              } else {
                                 if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1986690443, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:161)");
                                 }

                                 Modifier var10000 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 20;
                                 int $i$f$getDp = 0;
                                 Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                                 DiagnosticCenter var6 = $currentCenter;
                                 final MutableIntState var7 = $selectedTab$delegate;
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
                                 int var28x = 6 | 112 & $changed$iv >> 6;
                                 ColumnScope var120 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                 int var31 = 0;
                                 String var32 = var6.getName();
                                 TextStyle var33 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineSmall();
                                 FontWeight var34x = FontWeight.Companion.getBold();
                                 long var35 = TextUnitKt.getSp(20);
                                 TextStyle var37 = TextStyle.copy-p1EtxEg$default(var33, 0L, var35, var34x, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                                 long var38 = ColorKt.getSlate900();
                                 TextKt.Text--4IGK_g(var32, (Modifier)null, var38, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var37, $composer, 0, 0, 65530);
                                 Modifier var121 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 6;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var121, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 Alignment.Vertical $i$f$getDpxxxxxx = Alignment.Companion.getCenterVertically();
                                 int $changed$iv = 384;
                                 int $i$f$Row = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                 Modifier modifier$iv = (Modifier)Modifier.Companion;
                                 Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                                 MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, $i$f$getDpxxxxxx, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                                 int $changed$iv$ivxx = 112 & $changed$iv << 3;
                                 int $i$f$Layout = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                 int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                                 CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                 Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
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
                                 int var51 = 0;
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                 Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                 int var53 = 0;
                                 int var55 = 0;
                                 if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                    $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                                 }

                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                 int $changed$ivxx = 14 & $changed$iv$iv$ivxx >> 6;
                                 int var58 = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                 int $changedxx = 6 | 112 & $changed$iv >> 6;
                                 RowScope var122 = (RowScope)RowScopeInstance.INSTANCE;
                                 int var62 = 0;
                                 ImageVector var63 = StarKt.getStar(Filled.INSTANCE);
                                 long var64 = ColorKt.getWarningAmber();
                                 Modifier var123 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 16;
                                 int $i$f$getDp = 0;
                                 Modifier var68 = SizeKt.size-3ABfNKs(var123, Dp.constructor-impl((float)$this$dp$iv));
                                 IconKt.Icon-ww6aTOc(var63, (String)null, var68, var64, $composer, 432, 0);
                                 var123 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 4;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.width-3ABfNKs(var123, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 double var125 = var6.getRating();
                                 String var115 = var125 + " (" + var6.getReviewsCount() + " reviews)";
                                 TextStyle var117 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, 0L, FontWeight.Companion.getSemiBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                                 long var70 = ColorKt.getSlate700();
                                 TextKt.Text--4IGK_g(var115, (Modifier)null, var70, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var117, $composer, 0, 0, 65530);
                                 var115 = " â€¢ " + var6.getDistanceKm() + " km";
                                 var117 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                                 var70 = ColorKt.getSlate500();
                                 TextKt.Text--4IGK_g(var115, (Modifier)null, var70, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var117, $composer, 0, 0, 65530);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 $composer.endNode();
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 Modifier var126 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 10;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var126, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 String $this$dp$ivxxxxx = var6.getAddress();
                                 TextStyle $this$dp$ivx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                                 var38 = ColorKt.getSlate600();
                                 TextKt.Text--4IGK_g($this$dp$ivxxxxx, (Modifier)null, var38, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivx, $composer, 0, 0, 65530);
                                 var126 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 14;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var126, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 $i$f$getDp = 8;
                                 int $i$f$getDp = 0;
                                 Arrangement.HorizontalOrVertical var79 = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                                 Modifier var92 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                                 $changed$iv = 54;
                                 $i$f$Row = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                                 Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                                 measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var79, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                                 $changed$iv$ivxx = 112 & $changed$iv << 3;
                                 $i$f$Layout = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                                 compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                                 localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                                 materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var92);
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
                                 var51 = 0;
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                                 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                                 var53 = 0;
                                 var55 = 0;
                                 if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                                    $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                                    $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                                 }

                                 Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                                 $changed$ivxx = 14 & $changed$iv$iv$ivxx >> 6;
                                 var58 = 0;
                                 ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                                 $changedxx = 6 | 112 & $changed$iv >> 6;
                                 RowScope var128 = (RowScope)RowScopeInstance.INSTANCE;
                                 var62 = 0;
                                 MedQBadgesKt.MedQStatusBadge("NABL Accredited", BadgeStyle.INFO, (Modifier)null, $composer, 54, 4);
                                 MedQBadgesKt.MedQStatusBadge("Home Sample", BadgeStyle.SUCCESS, (Modifier)null, $composer, 54, 4);
                                 MedQBadgesKt.MedQStatusBadge("Reports in 24h", BadgeStyle.NEUTRAL, (Modifier)null, $composer, 54, 4);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 $composer.endNode();
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 ComposerKt.sourceInformationMarkerEnd($composer);
                                 Modifier var129 = (Modifier)Modifier.Companion;
                                 int $this$dp$iv = 18;
                                 int $i$f$getDp = 0;
                                 SpacerKt.Spacer(SizeKt.height-3ABfNKs(var129, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                 TabRowKt.TabRow-pAZo6Ak(DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$5(var7), (Modifier)null, Color.Companion.getTransparent-0d7_KjU(), ColorKt.getBlueAccent(), (Function3)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(516745405, true, new Function2<Composer, Integer, Unit>() {
                                    @Composable
                                    @ComposableTarget(
                                       applier = "androidx.compose.ui.UiComposable"
                                    )
                                    public final void invoke(Composer $composer, int $changed) {
                                       if (($changed & 3) == 2 && $composer.getSkipping()) {
                                          $composer.skipToGroupEnd();
                                       } else {
                                          if (ComposerKt.isTraceInProgress()) {
                                             ComposerKt.traceEventStart(516745405, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:221)");
                                          }

                                          boolean var10000 = DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$5(var7) == 0;
                                          $composer.startReplaceGroup(1232192550);
                                          boolean invalid$iv = false;
                                          MutableIntState var6 = var7;
                                          int $i$f$cache = 0;
                                          Object it$iv = $composer.rememberedValue();
                                          int var9 = 0;
                                          Object var10001;
                                          if (it$iv == Composer.Companion.getEmpty()) {
                                             boolean var12 = var10000;
                                             int var10 = 0;
                                             Function0 value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                                             var10000 = var12;
                                             $composer.updateRememberedValue(value$iv);
                                             var10001 = value$iv;
                                          } else {
                                             var10001 = it$iv;
                                          }

                                          Function0 var3 = (Function0)var10001;
                                          $composer.endReplaceGroup();
                                          TabKt.Tab-wqdebIU(var10000, var3, (Modifier)null, false, ComposableSingletons$DiagnosticCenterDetailScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)null, 0L, 0L, (MutableInteractionSource)null, $composer, 24624, 492);
                                          var10000 = DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$5(var7) == 1;
                                          $composer.startReplaceGroup(1232201798);
                                          invalid$iv = false;
                                          var6 = var7;
                                          $i$f$cache = 0;
                                          it$iv = $composer.rememberedValue();
                                          var9 = 0;
                                          if (it$iv == Composer.Companion.getEmpty()) {
                                             boolean var28x = var10000;
                                             int var26 = 0;
                                             Function0 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
                                             var10000 = var28x;
                                             $composer.updateRememberedValue(value$iv);
                                             var10001 = value$iv;
                                          } else {
                                             var10001 = it$iv;
                                          }

                                          var3 = (Function0)var10001;
                                          $composer.endReplaceGroup();
                                          TabKt.Tab-wqdebIU(var10000, var3, (Modifier)null, false, ComposableSingletons$DiagnosticCenterDetailScreenKt.INSTANCE.getLambda-4$app_release(), (Function2)null, 0L, 0L, (MutableInteractionSource)null, $composer, 24624, 492);
                                          var10000 = DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$5(var7) == 2;
                                          $composer.startReplaceGroup(1232210694);
                                          invalid$iv = false;
                                          var6 = var7;
                                          $i$f$cache = 0;
                                          it$iv = $composer.rememberedValue();
                                          var9 = 0;
                                          if (it$iv == Composer.Companion.getEmpty()) {
                                             boolean var29 = var10000;
                                             int var27 = 0;
                                             Function0 value$iv = <undefinedtype>::invoke$lambda$5$lambda$4;
                                             var10000 = var29;
                                             $composer.updateRememberedValue(value$iv);
                                             var10001 = value$iv;
                                          } else {
                                             var10001 = it$iv;
                                          }

                                          var3 = (Function0)var10001;
                                          $composer.endReplaceGroup();
                                          TabKt.Tab-wqdebIU(var10000, var3, (Modifier)null, false, ComposableSingletons$DiagnosticCenterDetailScreenKt.INSTANCE.getLambda-5$app_release(), (Function2)null, 0L, 0L, (MutableInteractionSource)null, $composer, 24624, 492);
                                          if (ComposerKt.isTraceInProgress()) {
                                             ComposerKt.traceEventEnd();
                                          }
                                       }

                                    }

                                    private static final Unit invoke$lambda$1$lambda$0(MutableIntState $selectedTab$delegatex) {
                                       DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$6($selectedTab$delegate, 0);
                                       return Unit.INSTANCE;
                                    }

                                    private static final Unit invoke$lambda$3$lambda$2(MutableIntState $selectedTab$delegatex) {
                                       DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$6($selectedTab$delegate, 1);
                                       return Unit.INSTANCE;
                                    }

                                    private static final Unit invoke$lambda$5$lambda$4(MutableIntState $selectedTab$delegatex) {
                                       DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$6($selectedTab$delegate, 2);
                                       return Unit.INSTANCE;
                                    }
                                 }, $composer, 54), $composer, 1573248, 50);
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
                        }, $composer, 54), $composer, 12583302, 120);
                        if (ComposerKt.isTraceInProgress()) {
                           ComposerKt.traceEventEnd();
                        }
                     }

                  }
               }), 3, (Object)null);
               if (DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$5($selectedTab$delegate) == 0) {
                  LazyListScope.item$default($this$LazyColumn, (Object)null, (Object)null, (Function3)ComposableLambdaKt.composableLambdaInstance(-1898072620, true, new Function3<LazyItemScope, Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-1898072620, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:244)");
                           }

                           Modifier var10000 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 20;
                           int $i$f$getDp = 0;
                           float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                           $this$dp$iv = 6;
                           $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                           MutableState var7 = $searchQuery$delegate;
                           int $changed$iv = 6;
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
                           ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                           int var28x = 6 | 112 & $changed$iv >> 6;
                           BoxScope var45 = (BoxScope)BoxScopeInstance.INSTANCE;
                           int var31 = 0;
                           String var46 = DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$11(var7);
                           $composer.startReplaceGroup(-323763767);
                           boolean var33 = false;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var36 = 0;
                           Object var48;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              String var37 = var46;
                              int var38 = 0;
                              Function1 var47 = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                              var46 = var37;
                              Object value$iv = var47;
                              $composer.updateRememberedValue(value$iv);
                              var48 = value$iv;
                           } else {
                              var48 = it$iv;
                           }

                           Function1 var40 = (Function1)var48;
                           $composer.endReplaceGroup();
                           MedQTextFieldsKt.MedQSearchBar(var46, var40, (Modifier)null, "Search tests...", (Function0)null, $composer, 3120, 20);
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

                     private static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $searchQuery$delegatex, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$12($searchQuery$delegate, it);
                        return Unit.INSTANCE;
                     }
                  }), 3, (Object)null);
                  LazyListScope.item$default($this$LazyColumn, (Object)null, (Object)null, (Function3)ComposableLambdaKt.composableLambdaInstance(1373286283, true, new Function3<LazyItemScope, Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(1373286283, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:255)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 8;
                           int $i$f$getDp = 0;
                           var10000 = PaddingKt.padding-VpY3zN4$default(var10000, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null);
                           Object var10001 = null;
                           $this$dp$iv = 20;
                           $i$f$getDp = 0;
                           PaddingValues var10002 = PaddingKt.PaddingValues-YgX7TsA$default(Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
                           boolean var10003 = false;
                           $this$dp$iv = 8;
                           $i$f$getDp = 0;
                           Arrangement.Horizontal var10004 = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                           Object var10005 = null;
                           Object var10006 = null;
                           boolean var10007 = false;
                           $composer.startReplaceGroup(498653833);
                           boolean var6 = false;
                           List var7 = $testCategories;
                           MutableState var8 = $selectedCategory$delegate;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var11 = 0;
                           Object var10008;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              boolean var21 = false;
                              Object var20 = null;
                              Object var19 = null;
                              Arrangement.Horizontal var18 = var10004;
                              boolean var17 = false;
                              PaddingValues var16 = var10002;
                              Object var15 = null;
                              Modifier var14 = var10000;
                              int var12 = 0;
                              Function1 value$iv = <undefinedtype>::invoke$lambda$3$lambda$2;
                              var10000 = var14;
                              var10001 = var15;
                              var10002 = var16;
                              var10003 = var17;
                              var10004 = var18;
                              var10005 = var19;
                              var10006 = var20;
                              var10007 = var21;
                              $composer.updateRememberedValue(value$iv);
                              var10008 = value$iv;
                           } else {
                              var10008 = it$iv;
                           }

                           Function1 var25 = (Function1)var10008;
                           $composer.endReplaceGroup();
                           LazyDslKt.LazyRow(var10000, (LazyListState)var10001, var10002, var10003, var10004, (Alignment.Vertical)var10005, (FlingBehavior)var10006, var10007, var25, $composer, 100688262, 234);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$3$lambda$2(List $testCategoriesx, MutableState $selectedCategory$delegatex, LazyListScope $this$LazyRow) {
                        Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
                        Function1 key$iv = null;
                        Function1 contentType$iv = DiagnosticCenterDetailScreenKt$DiagnosticCenterDetailScreen$2$1$1$4$invoke$lambda$3$lambda$2$$inlined$items$default$1.INSTANCE;
                        int $i$f$items = 0;
                        $this$LazyRow.items($testCategories.size(), (Function1)null, new DiagnosticCenterDetailScreenKt$DiagnosticCenterDetailScreen$2$1$1$4$invoke$lambda$3$lambda$2$$inlined$items$default$3(contentType$iv, $testCategories), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new DiagnosticCenterDetailScreenKt$DiagnosticCenterDetailScreen$2$1$1$4$invoke$lambda$3$lambda$2$$inlined$items$default$4($testCategories, $selectedCategory$delegate)));
                        return Unit.INSTANCE;
                     }
                  }), 3, (Object)null);
                  Function1 key$iv = null;
                  Function1 contentType$iv = DiagnosticCenterDetailScreenKt$DiagnosticCenterDetailScreen$2$invoke$lambda$2$lambda$1$$inlined$items$default$1.INSTANCE;
                  int $i$f$items = 0;
                  $this$LazyColumn.items($displayedTests.size(), (Function1)null, new DiagnosticCenterDetailScreenKt$DiagnosticCenterDetailScreen$2$invoke$lambda$2$lambda$1$$inlined$items$default$3(contentType$iv, $displayedTests), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new DiagnosticCenterDetailScreenKt$DiagnosticCenterDetailScreen$2$invoke$lambda$2$lambda$1$$inlined$items$default$4($displayedTests, $onTestSelected)));
               } else if (DiagnosticCenterDetailScreenKt.DiagnosticCenterDetailScreen$lambda$5($selectedTab$delegate) == 1) {
                  LazyListScope.item$default($this$LazyColumn, (Object)null, (Object)null, (Function3)ComposableLambdaKt.composableLambdaInstance(602917949, true, new Function3<LazyItemScope, Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(LazyItemScope $this$item, Composer $composer, int $changed) {
                        Intrinsics.checkNotNullParameter($this$item, "$this$item");
                        if (($changed & 17) == 16 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(602917949, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:339)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 20;
                           int $i$f$getDp = 0;
                           var10000 = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           $this$dp$iv = 16;
                           $i$f$getDp = 0;
                           SurfaceKt.Surface-T9BRK9s(var10000, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), Color.Companion.getWhite-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (Function2)ComposableLambdaKt.rememberComposableLambda(622971736, true, new Function2<Composer, Integer, Unit>() {
                              @Composable
                              @ComposableTarget(
                                 applier = "androidx.compose.ui.UiComposable"
                              )
                              public final void invoke(Composer $composer, int $changed) {
                                 if (($changed & 3) == 2 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                 } else {
                                    if (ComposerKt.isTraceInProgress()) {
                                       ComposerKt.traceEventStart(622971736, $changed, -1, "com.medq.app.ui.screens.patient.DiagnosticCenterDetailScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DiagnosticCenterDetailScreen.kt:346)");
                                    }

                                    Modifier var10000 = (Modifier)Modifier.Companion;
                                    int $this$dp$iv = 16;
                                    int $i$f$getDp = 0;
                                    Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                                    DiagnosticCenter var6 = $currentCenter;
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
                                    ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                                    int var27 = 6 | 112 & $changed$iv >> 6;
                                    ColumnScope var46 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                                    int var30 = 0;
                                    String var31 = "About " + var6.getName();
                                    TextStyle var32 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
                                    long var33 = ColorKt.getSlate900();
                                    TextKt.Text--4IGK_g(var31, (Modifier)null, var33, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var32, $composer, 0, 0, 65530);
                                    Modifier var47 = (Modifier)Modifier.Companion;
                                    int $this$dp$iv = 8;
                                    int $i$f$getDp = 0;
                                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(var47, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                    TextStyle var40 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                                    long var35 = ColorKt.getSlate600();
                                    TextKt.Text--4IGK_g("HarborView Imaging Centre is a state-of-the-art diagnostic facility offering MRI, CT, digital radiography, ultrasound, and high-accuracy clinical pathology testing. Equipped with Siemens and GE 1.5T MRI scanners, managed by experienced radiologists.", (Modifier)null, var35, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var40, $composer, 6, 0, 65530);
                                    var47 = (Modifier)Modifier.Companion;
                                    int $this$dp$iv = 14;
                                    $i$f$getDp = 0;
                                    SpacerKt.Spacer(SizeKt.height-3ABfNKs(var47, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                                    FontWeight var42 = FontWeight.Companion.getSemiBold();
                                    var35 = ColorKt.getSlate800();
                                    TextKt.Text--4IGK_g("Operating Hours: 24/7", (Modifier)null, var35, 0L, (FontStyle)null, var42, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 196614, 0, 131034);
                                    TextKt.Text--4IGK_g("Contact: " + var6.getPhone(), (Modifier)null, ColorKt.getSlate600(), 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 0, 0, 131066);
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
                           }, $composer, 54), $composer, 12583302, 120);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }
                  }), 3, (Object)null);
               } else {
                  LazyListScope.item$default($this$LazyColumn, (Object)null, (Object)null, ComposableSingletons$DiagnosticCenterDetailScreenKt.INSTANCE.getLambda-7$app_release(), 3, (Object)null);
               }

               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306368, 447);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var67 = $composer.endRestartGroup();
      if (var67 != null) {
         var67.updateScope(DiagnosticCenterDetailScreenKt::DiagnosticCenterDetailScreen$lambda$16);
      }

   }

   private static final DiagnosticCenter DiagnosticCenterDetailScreen$lambda$1(MutableState<DiagnosticCenter> $center$delegate) {
      State $this$getValue$iv = (State)$center$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DiagnosticCenter)$this$getValue$iv.getValue();
   }

   private static final void DiagnosticCenterDetailScreen$lambda$2(MutableState<DiagnosticCenter> $center$delegate, DiagnosticCenter var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $center$delegate.setValue(var1);
   }

   private static final List<DiagnosticTest> DiagnosticCenterDetailScreen$lambda$3(State<? extends List<DiagnosticTest>> $tests$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$tests$delegate.getValue();
   }

   private static final int DiagnosticCenterDetailScreen$lambda$5(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void DiagnosticCenterDetailScreen$lambda$6(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final String DiagnosticCenterDetailScreen$lambda$8(MutableState<String> $selectedCategory$delegate) {
      State $this$getValue$iv = (State)$selectedCategory$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DiagnosticCenterDetailScreen$lambda$9(MutableState<String> $selectedCategory$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedCategory$delegate.setValue(var1);
   }

   private static final String DiagnosticCenterDetailScreen$lambda$11(MutableState<String> $searchQuery$delegate) {
      State $this$getValue$iv = (State)$searchQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void DiagnosticCenterDetailScreen$lambda$12(MutableState<String> $searchQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $searchQuery$delegate.setValue(var1);
   }

   private static final Unit DiagnosticCenterDetailScreen$lambda$14(String $centerId, MedQRepository $repository, Function0 $onBack, Function1 $onTestSelected, int $$changed, Composer $composer, int $force) {
      DiagnosticCenterDetailScreen($centerId, $repository, $onBack, $onTestSelected, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit DiagnosticCenterDetailScreen$lambda$16(String $centerId, MedQRepository $repository, Function0 $onBack, Function1 $onTestSelected, int $$changed, Composer $composer, int $force) {
      DiagnosticCenterDetailScreen($centerId, $repository, $onBack, $onTestSelected, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   // $FF: synthetic method
   public static final String access$DiagnosticCenterDetailScreen$lambda$8(MutableState $selectedCategory$delegate) {
      return DiagnosticCenterDetailScreen$lambda$8($selectedCategory$delegate);
   }
}

