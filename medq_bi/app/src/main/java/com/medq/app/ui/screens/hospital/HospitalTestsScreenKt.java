package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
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
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.window.DialogProperties;
import com.medq.app.data.model.DiagnosticTest;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQBottomNavKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.components.MedQTopBarsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;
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

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007Â¢\u0006\u0002\u0010\u0007Â¨\u0006\bÂ²\u0006\u0010\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u008a\u0084\u0002Â²\u0006\n\u0010\f\u001a\u00020\u0006X\u008a\u008e\u0002Â²\u0006\n\u0010\r\u001a\u00020\u0006X\u008a\u008e\u0002Â²\u0006\n\u0010\u000e\u001a\u00020\u000fX\u008a\u008e\u0002Â²\u0006\f\u0010\u0010\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002Â²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002Â²\u0006\n\u0010\u0012\u001a\u00020\u0006X\u008a\u008e\u0002Â²\u0006\n\u0010\u0013\u001a\u00020\u0006X\u008a\u008e\u0002Â²\u0006\n\u0010\u0014\u001a\u00020\u0006X\u008a\u008e\u0002Â²\u0006\n\u0010\u0015\u001a\u00020\u0006X\u008a\u008e\u0002Â²\u0006\n\u0010\u0016\u001a\u00020\u0006X\u008a\u008e\u0002"},
   d2 = {"HospitalTestsScreen", "", "repository", "Lcom/medq/app/data/repository/MedQRepository;", "onNavigate", "Lkotlin/Function1;", "", "(Lcom/medq/app/data/repository/MedQRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release", "tests", "", "Lcom/medq/app/data/model/DiagnosticTest;", "selectedCategory", "searchQuery", "showAddDialog", "", "testToEdit", "testToDelete", "name", "category", "priceStr", "durationStr", "description"}
)
@SourceDebugExtension({"SMAP\nHospitalTestsScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalTestsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalTestsScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,279:1\n1225#2,6:280\n1225#2,6:286\n1225#2,6:292\n1225#2,6:298\n1225#2,6:304\n1225#2,3:315\n1228#2,3:321\n1225#2,6:328\n1225#2,6:334\n1225#2,6:340\n1225#2,6:346\n1225#2,6:352\n1225#2,6:358\n1225#2,6:364\n481#3:310\n480#3,4:311\n484#3,2:318\n488#3:324\n480#4:320\n774#5:325\n865#5,2:326\n81#6:370\n81#6:371\n107#6,2:372\n81#6:374\n107#6,2:375\n81#6:377\n107#6,2:378\n81#6:380\n107#6,2:381\n81#6:383\n107#6,2:384\n81#6:386\n107#6,2:387\n81#6:389\n107#6,2:390\n81#6:392\n107#6,2:393\n81#6:395\n107#6,2:396\n81#6:398\n107#6,2:399\n*S KotlinDebug\n*F\n+ 1 HospitalTestsScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalTestsScreenKt\n*L\n37#1:280,6\n38#1:286,6\n39#1:292,6\n40#1:298,6\n41#1:304,6\n42#1:315,3\n42#1:321,3\n54#1:328,6\n55#1:334,6\n56#1:340,6\n57#1:346,6\n58#1:352,6\n61#1:358,6\n134#1:364,6\n42#1:310\n42#1:311,4\n42#1:318,2\n42#1:324\n42#1:320\n46#1:325\n46#1:326,2\n36#1:370\n37#1:371\n37#1:372,2\n38#1:374\n38#1:375,2\n39#1:377\n39#1:378,2\n40#1:380\n40#1:381,2\n41#1:383\n41#1:384,2\n54#1:386\n54#1:387,2\n55#1:389\n55#1:390,2\n56#1:392\n56#1:393,2\n57#1:395\n57#1:396,2\n58#1:398\n58#1:399,2\n*E\n"})
public final class HospitalTestsScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalTestsScreen(@NotNull final MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigate, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
      $composer = $composer.startRestartGroup(1659117978);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changedInstance(repository) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onNavigate) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1659117978, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen (HospitalTestsScreen.kt:34)");
         }

         State tests$delegate = SnapshotStateKt.collectAsState(repository.getAllTests(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(1350709657);
         boolean var9 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("All", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState searchQuery$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         final MutableState selectedCategory$delegate = searchQuery$delegate;
         $composer.startReplaceGroup(1350711510);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var47 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState showAddDialog$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         searchQuery$delegate = showAddDialog$delegate;
         $composer.startReplaceGroup(1350713337);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var55 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState testToEdit$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         showAddDialog$delegate = testToEdit$delegate;
         $composer.startReplaceGroup(1350715177);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var63 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState testToDelete$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         testToEdit$delegate = testToDelete$delegate;
         $composer.startReplaceGroup(1350717577);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var69 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default((Object)null, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         testToDelete$delegate = $this$cache$iv;
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var20 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var21 = 0;
            int var22 = 0;
            CoroutineScope var29 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var29);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope scope = wrapper$iv;
         String[] filtered = new String[]{"All", "Imaging", "Radiology", "Pathology", "Blood Tests", "Cardiology"};
         final List categories = CollectionsKt.listOf(filtered);
         Iterable $this$filter$iv = (Iterable)HospitalTestsScreen$lambda$0(tests$delegate);
         int $i$f$filter = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         $i$f$cache = 0;

         for(Object element$iv$iv : $this$filter$iv) {
            DiagnosticTest it = (DiagnosticTest)element$iv$iv;
            int var103 = 0;
            if ((StringsKt.isBlank((CharSequence)HospitalTestsScreen$lambda$5(searchQuery$delegate)) || StringsKt.contains((CharSequence)it.getName(), (CharSequence)HospitalTestsScreen$lambda$5(searchQuery$delegate), true)) && (Intrinsics.areEqual(HospitalTestsScreen$lambda$2(selectedCategory$delegate), "All") || StringsKt.contains((CharSequence)it.getCategory(), (CharSequence)HospitalTestsScreen$lambda$2(selectedCategory$delegate), true))) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List filtered = (List)destination$iv$iv;
         $composer.startReplaceGroup(1350736292);
         if (HospitalTestsScreen$lambda$8(showAddDialog$delegate) || HospitalTestsScreen$lambda$11(testToEdit$delegate) != null) {
            final DiagnosticTest currentEditing = HospitalTestsScreen$lambda$11(testToEdit$delegate);
            $composer.startReplaceGroup(1350735662);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var97 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               label157: {
                  int var104 = 0;
                  if (currentEditing != null) {
                     var132 = currentEditing.getName();
                     if (var132 != null) {
                        break label157;
                     }
                  }

                  var132 = "";
               }

               Object value$iv = SnapshotStateKt.mutableStateOf$default(var132, (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState category$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            final MutableState name$delegate = category$delegate;
            $composer.startReplaceGroup(1350738233);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var105 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               label150: {
                  int it$iv = 0;
                  if (currentEditing != null) {
                     var134 = currentEditing.getCategory();
                     if (var134 != null) {
                        break label150;
                     }
                  }

                  var134 = "Imaging";
               }

               Object value$iv = SnapshotStateKt.mutableStateOf$default(var134, (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState priceStr$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            category$delegate = priceStr$delegate;
            $composer.startReplaceGroup(1350741160);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int $i$f$cache = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               label143: {
                  int value$iv = 0;
                  if (currentEditing != null) {
                     var136 = Integer.valueOf((int)currentEditing.getPrice()).toString();
                     if (var136 != null) {
                        break label143;
                     }
                  }

                  var136 = "1500";
               }

               Object value$iv = SnapshotStateKt.mutableStateOf$default(var136, (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState durationStr$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            priceStr$delegate = durationStr$delegate;
            $composer.startReplaceGroup(1350744647);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var118 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               label136: {
                  int var121 = 0;
                  if (currentEditing != null) {
                     var138 = Integer.valueOf(currentEditing.getDurationMinutes()).toString();
                     if (var138 != null) {
                        break label136;
                     }
                  }

                  var138 = "30";
               }

               Object value$iv = SnapshotStateKt.mutableStateOf$default(var138, (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState description$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            durationStr$delegate = description$delegate;
            $composer.startReplaceGroup(1350748106);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var122 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               label129: {
                  int var124 = 0;
                  if (currentEditing != null) {
                     var140 = currentEditing.getDescription();
                     if (var140 != null) {
                        break label129;
                     }
                  }

                  var140 = "Diagnostic procedure.";
               }

               Object value$iv = SnapshotStateKt.mutableStateOf$default(var140, (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            MutableState $this$cache$iv = (MutableState)var10000;
            $composer.endReplaceGroup();
            description$delegate = $this$cache$iv;
            $composer.startReplaceGroup(1350752494);
            $i$f$cache = 0;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var122 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var125 = 0;
               Object value$iv = HospitalTestsScreenKt::HospitalTestsScreen$lambda$33$lambda$32;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 var94 = (Function0)var10000;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(var94, (Function2)ComposableLambdaKt.rememberComposableLambda(-323471129, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-323471129, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:80)");
                     }

                     $composer.startReplaceGroup(-1402008122);
                     boolean invalid$iv = $composer.changedInstance(scope) | $composer.changed(currentEditing) | $composer.changedInstance(repository);
                     CoroutineScope var6 = scope;
                     MutableState var7 = name$delegate;
                     DiagnosticTest var8 = currentEditing;
                     MedQRepository var9 = repository;
                     MutableState var10 = priceStr$delegate;
                     MutableState var11 = durationStr$delegate;
                     MutableState var12 = category$delegate;
                     MutableState var13 = description$delegate;
                     MutableState var14 = showAddDialog$delegate;
                     MutableState var15 = testToEdit$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var18 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var19 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, final MutableState $name$delegate, final DiagnosticTest $currentEditing, final MedQRepository $repository, final MutableState $priceStr$delegate, final MutableState $durationStr$delegate, final MutableState $category$delegate, final MutableState $description$delegate, final MutableState $showAddDialog$delegate, final MutableState $testToEdit$delegate) {
                  if (!StringsKt.isBlank((CharSequence)HospitalTestsScreenKt.HospitalTestsScreen$lambda$18($name$delegate))) {
                     BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                        int label;

                        public final Object invokeSuspend(Object $result) {
                           Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 Double var10000 = StringsKt.toDoubleOrNull(HospitalTestsScreenKt.HospitalTestsScreen$lambda$24($priceStr$delegate));
                                 double price = var10000 != null ? var10000 : (double)1000.0F;
                                 Integer var10 = StringsKt.toIntOrNull(HospitalTestsScreenKt.HospitalTestsScreen$lambda$27($durationStr$delegate));
                                 int duration = var10 != null ? var10 : 30;
                                 if ($currentEditing != null) {
                                    MedQRepository var12 = $repository;
                                    String var9 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$18($name$delegate);
                                    String var6 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$21($category$delegate);
                                    String var7 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$30($description$delegate);
                                    DiagnosticTest var10001 = DiagnosticTest.copy$default($currentEditing, (String)null, (String)null, var9, var6, var7, price, duration, (String)null, false, 387, (Object)null);
                                    Continuation var14 = (Continuation)this;
                                    this.label = 1;
                                    if (var12.updateTest(var10001, var14) == var8) {
                                       return var8;
                                    }
                                 } else {
                                    String var10002 = UUID.randomUUID().toString();
                                    Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                                    DiagnosticTest newTest = new DiagnosticTest("t_" + StringsKt.take(var10002, 6), "c1", HospitalTestsScreenKt.HospitalTestsScreen$lambda$18($name$delegate), HospitalTestsScreenKt.HospitalTestsScreen$lambda$21($category$delegate), HospitalTestsScreenKt.HospitalTestsScreen$lambda$30($description$delegate), price, duration, (String)null, false, 384, (DefaultConstructorMarker)null);
                                    MedQRepository var11 = $repository;
                                    Continuation var13 = (Continuation)this;
                                    this.label = 2;
                                    if (var11.addTest(newTest, var13) == var8) {
                                       return var8;
                                    }
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              case 2:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           HospitalTestsScreenKt.HospitalTestsScreen$lambda$9($showAddDialog$delegate, false);
                           HospitalTestsScreenKt.HospitalTestsScreen$lambda$12($testToEdit$delegate, (DiagnosticTest)null);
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

                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1607654505, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1607654505, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:119)");
                     }

                     $composer.startReplaceGroup(-1401947015);
                     boolean var5 = false;
                     MutableState var6 = showAddDialog$delegate;
                     MutableState var7 = testToEdit$delegate;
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

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $showAddDialog$delegate, MutableState $testToEdit$delegate) {
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$9($showAddDialog$delegate, false);
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$12($testToEdit$delegate, (DiagnosticTest)null);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-756187157, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-756187157, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:65)");
                     }

                     TextKt.Text--4IGK_g(currentEditing != null ? "Edit Diagnostic Test" : "Add Diagnostic Test", (Modifier)null, 0L, 0L, (FontStyle)null, FontWeight.Companion.getBold(), (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 196608, 0, 131038);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }
            }, $composer, 54), (Function2)ComposableLambdaKt.rememberComposableLambda(209375660, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(209375660, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:68)");
                     }

                     Modifier modifier$iv = ScrollKt.verticalScroll$default((Modifier)Modifier.Companion, ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                     int $this$dp$iv = 10;
                     int $i$f$getDp = 0;
                     Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     MutableState var6 = name$delegate;
                     MutableState var7 = category$delegate;
                     MutableState var8 = priceStr$delegate;
                     MutableState var9 = durationStr$delegate;
                     MutableState var10 = description$delegate;
                     int $changed$iv = 48;
                     int $i$f$Column = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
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
                     ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                     int var31 = 6 | 112 & $changed$iv >> 6;
                     ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                     int var34 = 0;
                     String var78 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$18(var6);
                     $composer.startReplaceGroup(464520290);
                     boolean invalid$iv = false;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var39 = 0;
                     Object var83;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var40 = var78;
                        int var41 = 0;
                        Function1 var10001 = <undefinedtype>::invoke$lambda$10$lambda$1$lambda$0;
                        var78 = var40;
                        Object value$iv = var10001;
                        $composer.updateRememberedValue(value$iv);
                        var83 = value$iv;
                     } else {
                        var83 = it$iv;
                     }

                     Function1 var43 = (Function1)var83;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var78, var43, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var78 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$21(var7);
                     $composer.startReplaceGroup(464524070);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var39 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var62 = var78;
                        int var66 = 0;
                        Function1 var84 = <undefinedtype>::invoke$lambda$10$lambda$3$lambda$2;
                        var78 = var62;
                        Object value$iv = var84;
                        $composer.updateRememberedValue(value$iv);
                        var83 = value$iv;
                     } else {
                        var83 = it$iv;
                     }

                     var43 = (Function1)var83;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var78, var43, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-4$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var78 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$24(var8);
                     $composer.startReplaceGroup(464527942);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var39 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var63 = var78;
                        int var67 = 0;
                        Function1 var86 = <undefinedtype>::invoke$lambda$10$lambda$5$lambda$4;
                        var78 = var63;
                        Object value$iv = var86;
                        $composer.updateRememberedValue(value$iv);
                        var83 = value$iv;
                     } else {
                        var83 = it$iv;
                     }

                     var43 = (Function1)var83;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var78, var43, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-5$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var78 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$27(var9);
                     $composer.startReplaceGroup(464531945);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var39 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var64 = var78;
                        int var68 = 0;
                        Function1 var88 = <undefinedtype>::invoke$lambda$10$lambda$7$lambda$6;
                        var78 = var64;
                        Object value$iv = var88;
                        $composer.updateRememberedValue(value$iv);
                        var83 = value$iv;
                     } else {
                        var83 = it$iv;
                     }

                     var43 = (Function1)var83;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var78, var43, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-6$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var78 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$30(var10);
                     $composer.startReplaceGroup(464536233);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var39 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var65 = var78;
                        int var69 = 0;
                        Function1 var90 = <undefinedtype>::invoke$lambda$10$lambda$9$lambda$8;
                        var78 = var65;
                        Object value$iv = var90;
                        $composer.updateRememberedValue(value$iv);
                        var83 = value$iv;
                     } else {
                        var83 = it$iv;
                     }

                     var43 = (Function1)var83;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var78, var43, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-7$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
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

               private static final Unit invoke$lambda$10$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$19($name$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$10$lambda$3$lambda$2(MutableState $category$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$22($category$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$10$lambda$5$lambda$4(MutableState $priceStr$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$25($priceStr$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$10$lambda$7$lambda$6(MutableState $durationStr$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$28($durationStr$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$10$lambda$9$lambda$8(MutableState $description$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$31($description$delegate, it);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         $composer.startReplaceGroup(1350861901);
         if (HospitalTestsScreen$lambda$14(testToDelete$delegate) != null) {
            DiagnosticTest var143 = HospitalTestsScreen$lambda$14(testToDelete$delegate);
            Intrinsics.checkNotNull(var143);
            final DiagnosticTest target = var143;
            $composer.startReplaceGroup(1350864718);
            boolean invalid$iv = false;
            $i$f$cache = 0;
            it$iv$iv = $composer.rememberedValue();
            var20 = 0;
            if (it$iv$iv == Composer.Companion.getEmpty()) {
               int $this$cache$iv = 0;
               Object value$iv = HospitalTestsScreenKt::HospitalTestsScreen$lambda$35$lambda$34;
               $composer.updateRememberedValue(value$iv);
               var143 = (DiagnosticTest)value$iv;
            } else {
               var143 = (DiagnosticTest)it$iv$iv;
            }

            Function0 name$delegate = (Function0)var143;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(name$delegate, (Function2)ComposableLambdaKt.rememberComposableLambda(679721040, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(679721040, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:137)");
                     }

                     $composer.startReplaceGroup(-1401926760);
                     boolean invalid$iv = $composer.changedInstance(scope) | $composer.changedInstance(repository) | $composer.changed(target);
                     CoroutineScope var6 = scope;
                     MedQRepository var7 = repository;
                     DiagnosticTest var8 = target;
                     MutableState var9 = testToDelete$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var12 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var13 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getDangerRed(), 0L, 0L, 0L, $composer, 6 | ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-8$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, final MedQRepository $repository, final DiagnosticTest $target, final MutableState $testToDelete$delegate) {
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              MedQRepository var10000 = $repository;
                              DiagnosticTest var10001 = $target;
                              Continuation var10002 = (Continuation)this;
                              this.label = 1;
                              if (var10000.deleteTest(var10001, var10002) == var2) {
                                 return var2;
                              }
                              break;
                           case 1:
                              ResultKt.throwOnFailure($result);
                              break;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        HospitalTestsScreenKt.HospitalTestsScreen$lambda$15($testToDelete$delegate, (DiagnosticTest)null);
                        return Unit.INSTANCE;
                     }

                     public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)(new <anonymous constructor>($completion));
                     }

                     public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                        return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                     }
                  }, 3, (Object)null);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(1065583442, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1065583442, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:150)");
                     }

                     $composer.startReplaceGroup(-1401912851);
                     boolean var5 = false;
                     MutableState var6 = testToDelete$delegate;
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
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-9$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $testToDelete$delegate) {
                  HospitalTestsScreenKt.HospitalTestsScreen$lambda$15($testToDelete$delegate, (DiagnosticTest)null);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-10$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(1644377045, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1644377045, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:135)");
                     }

                     TextKt.Text--4IGK_g("Are you sure you want to remove " + target.getName() + " from the test catalogue?", (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 0, 0, 131070);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(174006102, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(174006102, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:157)");
                  }

                  MedQTopBarsKt.MedQTopBar("Tests Management", (Function0)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1997257180, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-1997257180, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous>.<anonymous> (HospitalTestsScreen.kt:160)");
                           }

                           $composer.startReplaceGroup(464646765);
                           boolean var5 = false;
                           MutableState var6 = showAddDialog$delegate;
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
                           IconButtonKt.IconButton(var3, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$HospitalTestsScreenKt.INSTANCE.getLambda-11$app_release(), $composer, 196614, 30);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$1$lambda$0(MutableState $showAddDialog$delegate) {
                        HospitalTestsScreenKt.HospitalTestsScreen$lambda$9($showAddDialog$delegate, true);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), (Modifier)null, $composer, 390, 10);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)ComposableLambdaKt.rememberComposableLambda(1512769525, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1512769525, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:167)");
                  }

                  MedQBottomNavKt.MedQBottomNavBar(MedQBottomNavKt.getHospitalNavItems(), "hospital_tests", onNavigate, (Modifier)null, $composer, 48, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(260804971, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(260804971, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalTestsScreen.<anonymous> (HospitalTestsScreen.kt:175)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  List var8 = filtered;
                  MutableState var9 = searchQuery$delegate;
                  List var10 = categories;
                  MutableState var11 = selectedCategory$delegate;
                  MutableState var12 = testToEdit$delegate;
                  MutableState var13 = testToDelete$delegate;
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
                  int var26 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var28 = 0;
                  int var30 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var31 = 14 & $changed$iv$iv$iv >> 6;
                  int var33 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var34 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var37 = 0;
                  Modifier var120 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-VpY3zN4(var120, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  int $changed$iv = 6;
                  int $i$f$Box = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
                  Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
                  boolean propagateMinConstraints$iv = false;
                  MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
                  int $changed$iv$ivx = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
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
                  int var53x = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var55 = 0;
                  int var57 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var58 = 14 & $changed$iv$iv$ivx >> 6;
                  int var60 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var61 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var121 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var64 = 0;
                  String var122 = HospitalTestsScreenKt.HospitalTestsScreen$lambda$5(var9);
                  $composer.startReplaceGroup(939466600);
                  boolean var66 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var69 = 0;
                  Object var127;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var70 = var122;
                     int var71 = 0;
                     Function1 var126 = <undefinedtype>::invoke$lambda$10$lambda$2$lambda$1$lambda$0;
                     var122 = var70;
                     Object value$iv = var126;
                     $composer.updateRememberedValue(value$iv);
                     var127 = value$iv;
                  } else {
                     var127 = it$iv;
                  }

                  Function1 var73 = (Function1)var127;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQSearchBar(var122, var73, (Modifier)null, "Search tests...", (Function0)null, $composer, 3120, 20);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var123 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  var123 = PaddingKt.padding-VpY3zN4$default(var123, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 1, (Object)null);
                  var127 = null;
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
                  $composer.startReplaceGroup(464685716);
                  propagateMinConstraints$iv = false;
                  $changed$iv = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var107 = 0;
                  Object var10008;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     boolean var74 = false;
                     Object var75 = null;
                     Object var76 = null;
                     Arrangement.Horizontal var77 = var10004;
                     boolean var78 = false;
                     PaddingValues var79 = var10002;
                     Object var80 = null;
                     Modifier var81 = var123;
                     $changed$iv$ivx = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$10$lambda$6$lambda$5;
                     var123 = var81;
                     var127 = var80;
                     var10002 = var79;
                     var10003 = var78;
                     var10004 = var77;
                     var10005 = var76;
                     var10006 = var75;
                     var10007 = var74;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  } else {
                     var10008 = it$iv;
                  }

                  Function1 $this$dp$ivxx = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyRow(var123, (LazyListState)var127, var10002, var10003, var10004, (Alignment.Vertical)var10005, (FlingBehavior)var10006, var10007, $this$dp$ivxx, $composer, 100688262, 234);
                  var123 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  var127 = null;
                  int $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var130 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  PaddingValues var131 = PaddingKt.PaddingValues-YgX7TsA(var130, Dp.constructor-impl((float)$this$dp$iv));
                  var10003 = false;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Vertical var133 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  var10005 = null;
                  var10006 = null;
                  var10007 = false;
                  $composer.startReplaceGroup(464730101);
                  propagateMinConstraints$iv = $composer.changedInstance(var8);
                  $changed$iv = 0;
                  it$iv = $composer.rememberedValue();
                  var107 = 0;
                  if (!propagateMinConstraints$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var111 = false;
                     Object var112 = null;
                     Object var113 = null;
                     Arrangement.Vertical var114 = var133;
                     boolean var115 = false;
                     PaddingValues var116 = var131;
                     Object var117 = null;
                     Modifier var118 = var123;
                     $changed$iv$ivx = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$10$lambda$9$lambda$8;
                     var123 = var118;
                     var127 = var117;
                     var131 = var116;
                     var10003 = var115;
                     var133 = var114;
                     var10005 = var113;
                     var10006 = var112;
                     var10007 = var111;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var92 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var123, (LazyListState)var127, var131, var10003, var133, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var92, $composer, 24966, 234);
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

            private static final Unit invoke$lambda$10$lambda$2$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalTestsScreenKt.HospitalTestsScreen$lambda$6($searchQuery$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$10$lambda$6$lambda$5(List $categories, MutableState $selectedCategory$delegate, LazyListScope $this$LazyRow) {
               Intrinsics.checkNotNullParameter($this$LazyRow, "$this$LazyRow");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalTestsScreenKt$HospitalTestsScreen$12$invoke$lambda$10$lambda$6$lambda$5$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyRow.items($categories.size(), (Function1)null, new HospitalTestsScreenKt$HospitalTestsScreen$12$invoke$lambda$10$lambda$6$lambda$5$$inlined$items$default$3(contentType$iv, $categories), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalTestsScreenKt$HospitalTestsScreen$12$invoke$lambda$10$lambda$6$lambda$5$$inlined$items$default$4($categories, $selectedCategory$delegate)));
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$10$lambda$9$lambda$8(List $filtered, MutableState $testToEdit$delegate, MutableState $testToDelete$delegate, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalTestsScreenKt$HospitalTestsScreen$12$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items($filtered.size(), (Function1)null, new HospitalTestsScreenKt$HospitalTestsScreen$12$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$3(contentType$iv, $filtered), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalTestsScreenKt$HospitalTestsScreen$12$invoke$lambda$10$lambda$9$lambda$8$$inlined$items$default$4($filtered, $testToEdit$delegate, $testToDelete$delegate)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 806879664, 441);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var145 = $composer.endRestartGroup();
      if (var145 != null) {
         var145.updateScope(HospitalTestsScreenKt::HospitalTestsScreen$lambda$36);
      }

   }

   private static final List<DiagnosticTest> HospitalTestsScreen$lambda$0(State<? extends List<DiagnosticTest>> $tests$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$tests$delegate.getValue();
   }

   private static final String HospitalTestsScreen$lambda$2(MutableState<String> $selectedCategory$delegate) {
      State $this$getValue$iv = (State)$selectedCategory$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$3(MutableState<String> $selectedCategory$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedCategory$delegate.setValue(var1);
   }

   private static final String HospitalTestsScreen$lambda$5(MutableState<String> $searchQuery$delegate) {
      State $this$getValue$iv = (State)$searchQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$6(MutableState<String> $searchQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $searchQuery$delegate.setValue(var1);
   }

   private static final boolean HospitalTestsScreen$lambda$8(MutableState<Boolean> $showAddDialog$delegate) {
      State $this$getValue$iv = (State)$showAddDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$9(MutableState<Boolean> $showAddDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showAddDialog$delegate.setValue(value$iv);
   }

   private static final DiagnosticTest HospitalTestsScreen$lambda$11(MutableState<DiagnosticTest> $testToEdit$delegate) {
      State $this$getValue$iv = (State)$testToEdit$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DiagnosticTest)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$12(MutableState<DiagnosticTest> $testToEdit$delegate, DiagnosticTest var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $testToEdit$delegate.setValue(var1);
   }

   private static final DiagnosticTest HospitalTestsScreen$lambda$14(MutableState<DiagnosticTest> $testToDelete$delegate) {
      State $this$getValue$iv = (State)$testToDelete$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (DiagnosticTest)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$15(MutableState<DiagnosticTest> $testToDelete$delegate, DiagnosticTest var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $testToDelete$delegate.setValue(var1);
   }

   private static final String HospitalTestsScreen$lambda$18(MutableState<String> $name$delegate) {
      State $this$getValue$iv = (State)$name$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$19(MutableState<String> $name$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $name$delegate.setValue(var1);
   }

   private static final String HospitalTestsScreen$lambda$21(MutableState<String> $category$delegate) {
      State $this$getValue$iv = (State)$category$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$22(MutableState<String> $category$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $category$delegate.setValue(var1);
   }

   private static final String HospitalTestsScreen$lambda$24(MutableState<String> $priceStr$delegate) {
      State $this$getValue$iv = (State)$priceStr$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$25(MutableState<String> $priceStr$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $priceStr$delegate.setValue(var1);
   }

   private static final String HospitalTestsScreen$lambda$27(MutableState<String> $durationStr$delegate) {
      State $this$getValue$iv = (State)$durationStr$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$28(MutableState<String> $durationStr$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $durationStr$delegate.setValue(var1);
   }

   private static final String HospitalTestsScreen$lambda$30(MutableState<String> $description$delegate) {
      State $this$getValue$iv = (State)$description$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalTestsScreen$lambda$31(MutableState<String> $description$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $description$delegate.setValue(var1);
   }

   private static final Unit HospitalTestsScreen$lambda$33$lambda$32(MutableState $showAddDialog$delegate, MutableState $testToEdit$delegate) {
      HospitalTestsScreen$lambda$9($showAddDialog$delegate, false);
      HospitalTestsScreen$lambda$12($testToEdit$delegate, (DiagnosticTest)null);
      return Unit.INSTANCE;
   }

   private static final Unit HospitalTestsScreen$lambda$35$lambda$34(MutableState $testToDelete$delegate) {
      HospitalTestsScreen$lambda$15($testToDelete$delegate, (DiagnosticTest)null);
      return Unit.INSTANCE;
   }

   private static final Unit HospitalTestsScreen$lambda$36(MedQRepository $repository, Function1 $onNavigate, int $$changed, Composer $composer, int $force) {
      HospitalTestsScreen($repository, $onNavigate, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   // $FF: synthetic method
   public static final String access$HospitalTestsScreen$lambda$2(MutableState $selectedCategory$delegate) {
      return HospitalTestsScreen$lambda$2($selectedCategory$delegate);
   }
}

