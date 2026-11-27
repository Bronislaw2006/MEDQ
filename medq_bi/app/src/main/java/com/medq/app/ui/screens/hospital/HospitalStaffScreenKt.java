package com.medq.app.ui.screens.hospital;

import androidx.compose.foundation.BorderStroke;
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
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.TabKt;
import androidx.compose.material3.TabRowKt;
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
import androidx.compose.ui.window.DialogProperties;
import com.medq.app.data.model.StaffMember;
import com.medq.app.data.model.StaffStatus;
import com.medq.app.data.repository.MedQRepository;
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

V", "app_release", "staffList", "", "Lcom/medq/app/data/model/StaffMember;", "selectedTab", "", "searchQuery", "", "showAddDialog", "", "name", "role", "department", "phone"}
)
@SourceDebugExtension({"SMAP\nHospitalStaffScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HospitalStaffScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalStaffScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 6 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 7 SnapshotIntState.kt\nandroidx/compose/runtime/SnapshotIntStateKt__SnapshotIntStateKt\n*L\n1#1,225:1\n1225#2,6:226\n1225#2,6:232\n1225#2,6:238\n1225#2,3:249\n1228#2,3:255\n1225#2,6:262\n1225#2,6:268\n1225#2,6:274\n1225#2,6:280\n1225#2,6:286\n481#3:244\n480#3,4:245\n484#3,2:252\n488#3:258\n480#4:254\n774#5:259\n865#5,2:260\n81#6:292\n81#6:296\n107#6,2:297\n81#6:299\n107#6,2:300\n81#6:302\n107#6,2:303\n81#6:305\n107#6,2:306\n81#6:308\n107#6,2:309\n81#6:311\n107#6,2:312\n78#7:293\n111#7,2:294\n*S KotlinDebug\n*F\n+ 1 HospitalStaffScreen.kt\ncom/medq/app/ui/screens/hospital/HospitalStaffScreenKt\n*L\n39#1:226,6\n40#1:232,6\n41#1:238,6\n42#1:249,3\n42#1:255,3\n57#1:262,6\n58#1:268,6\n59#1:274,6\n60#1:280,6\n63#1:286,6\n42#1:244\n42#1:245,4\n42#1:252,2\n42#1:258\n42#1:254\n46#1:259\n46#1:260,2\n38#1:292\n40#1:296\n40#1:297,2\n41#1:299\n41#1:300,2\n57#1:302\n57#1:303,2\n58#1:305\n58#1:306,2\n59#1:308\n59#1:309,2\n60#1:311\n60#1:312,2\n39#1:293\n39#1:294,2\n*E\n"})
public final class HospitalStaffScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void HospitalStaffScreen(@NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      $composer = $composer.startRestartGroup(-2102706405);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ((($changed & 8) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-2102706405, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen (HospitalStaffScreen.kt:36)");
         }

         State staffList$delegate = SnapshotStateKt.collectAsState(repository.getAllStaff(), CollectionsKt.emptyList(), (CoroutineContext)null, $composer, 48, 2);
         $composer.startReplaceGroup(2044034263);
         boolean var9 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var12 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var13 = 0;
            Object value$iv = SnapshotIntStateKt.mutableIntStateOf(0);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableIntState var7 = (MutableIntState)var10000;
         $composer.endReplaceGroup();
         final MutableIntState selectedTab$delegate = var7;
         $composer.startReplaceGroup(2044037301);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var43 = 0;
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
         final MutableState searchQuery$delegate = showAddDialog$delegate;
         $composer.startReplaceGroup(2044039128);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var49 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         showAddDialog$delegate = $this$cache$iv;
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var18 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var19 = 0;
            int var20 = 0;
            CoroutineScope var24 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var24);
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
         String[] filtered = new String[]{"All", "Doctors", "Technicians"};
         final List tabs = CollectionsKt.listOf(filtered);
         Iterable $this$filter$iv = (Iterable)HospitalStaffScreen$lambda$0(staffList$delegate);
         int $i$f$filter = 0;
         Collection destination$iv$iv = (Collection)(new ArrayList());
         $i$f$cache = 0;

         for(Object element$iv$iv : $this$filter$iv) {
            StaffMember staff = (StaffMember)element$iv$iv;
            int var81 = 0;
            boolean matchesSearch = StringsKt.isBlank((CharSequence)HospitalStaffScreen$lambda$5(searchQuery$delegate)) || StringsKt.contains((CharSequence)staff.getName(), (CharSequence)HospitalStaffScreen$lambda$5(searchQuery$delegate), true) || StringsKt.contains((CharSequence)staff.getRole(), (CharSequence)HospitalStaffScreen$lambda$5(searchQuery$delegate), true);
            boolean var99;
            switch (HospitalStaffScreen$lambda$2(selectedTab$delegate)) {
               case 1 -> var99 = StringsKt.contains((CharSequence)staff.getRole(), (CharSequence)"Doctor", true) || StringsKt.contains((CharSequence)staff.getRole(), (CharSequence)"Radiologist", true);
               case 2 -> var99 = StringsKt.contains((CharSequence)staff.getRole(), (CharSequence)"Technician", true);
               default -> var99 = true;
            }

            boolean matchesTab = var99;
            if (matchesSearch && matchesTab) {
               destination$iv$iv.add(element$iv$iv);
            }
         }

         final List filtered = (List)destination$iv$iv;
         $composer.startReplaceGroup(2044062352);
         if (HospitalStaffScreen$lambda$8(showAddDialog$delegate)) {
            $composer.startReplaceGroup(2044061589);
            boolean invalid$iv = false;
            $i$f$cache = 0;
            it$iv$iv = $composer.rememberedValue();
            var18 = 0;
            if (it$iv$iv == Composer.Companion.getEmpty()) {
               int var74 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv$iv;
            }

            final MutableState role$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            final MutableState name$delegate = role$delegate;
            $composer.startReplaceGroup(2044063264);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var76 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var82 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("Radiologist", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState department$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            role$delegate = department$delegate;
            $composer.startReplaceGroup(2044065470);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var84 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int var89 = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("Radiology", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            final MutableState phone$delegate = (MutableState)var10000;
            $composer.endReplaceGroup();
            department$delegate = phone$delegate;
            $composer.startReplaceGroup(2044067460);
            $i$f$cache = 0;
            int $i$f$cache = 0;
            Object it$iv = $composer.rememberedValue();
            int var91 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int matchesTab = 0;
               Object value$iv = SnapshotStateKt.mutableStateOf$default("+91 98765 00000", (SnapshotMutationPolicy)null, 2, (Object)null);
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            MutableState $this$cache$iv = (MutableState)var10000;
            $composer.endReplaceGroup();
            phone$delegate = $this$cache$iv;
            $composer.startReplaceGroup(2044070639);
            $i$f$cache = 0;
            $i$f$cache = 0;
            it$iv = $composer.rememberedValue();
            var91 = 0;
            if (it$iv == Composer.Companion.getEmpty()) {
               int value$iv = 0;
               Object value$iv = HospitalStaffScreenKt::HospitalStaffScreen$lambda$24$lambda$23;
               $composer.updateRememberedValue(value$iv);
               var10000 = value$iv;
            } else {
               var10000 = it$iv;
            }

            Function0 var62 = (Function0)var10000;
            $composer.endReplaceGroup();
            AndroidAlertDialog_androidKt.AlertDialog-Oix01E0(var62, (Function2)ComposableLambdaKt.rememberComposableLambda(209671784, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(209671784, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous> (HospitalStaffScreen.kt:73)");
                     }

                     $composer.startReplaceGroup(-1245421386);
                     boolean invalid$iv = $composer.changedInstance(scope) | $composer.changedInstance(repository);
                     CoroutineScope var6 = scope;
                     MutableState var7 = name$delegate;
                     MedQRepository var8 = repository;
                     MutableState var9 = role$delegate;
                     MutableState var10 = department$delegate;
                     MutableState var11 = phone$delegate;
                     MutableState var12 = showAddDialog$delegate;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var15 = 0;
                     Object var10000;
                     if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                        var10000 = it$iv;
                     } else {
                        int var16 = 0;
                        Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                        $composer.updateRememberedValue(value$iv);
                        var10000 = value$iv;
                     }

                     Function0 var3 = (Function0)var10000;
                     $composer.endReplaceGroup();
                     ButtonKt.Button(var3, (Modifier)null, false, (Shape)null, ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 805306368, 494);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(CoroutineScope $scope, final MutableState $name$delegate, final MedQRepository $repository, final MutableState $role$delegate, final MutableState $department$delegate, final MutableState $phone$delegate, final MutableState $showAddDialog$delegate) {
                  if (!StringsKt.isBlank((CharSequence)HospitalStaffScreenKt.HospitalStaffScreen$lambda$12($name$delegate))) {
                     BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                        int label;

                        public final Object invokeSuspend(Object $result) {
                           Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 String var10002 = UUID.randomUUID().toString();
                                 Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                                 StaffMember member = new StaffMember("st_" + StringsKt.take(var10002, 6), HospitalStaffScreenKt.HospitalStaffScreen$lambda$12($name$delegate), HospitalStaffScreenKt.HospitalStaffScreen$lambda$15($role$delegate), HospitalStaffScreenKt.HospitalStaffScreen$lambda$18($department$delegate), (StaffStatus)null, HospitalStaffScreenKt.HospitalStaffScreen$lambda$21($phone$delegate), (String)null, 80, (DefaultConstructorMarker)null);
                                 MedQRepository var10000 = $repository;
                                 Continuation var4 = (Continuation)this;
                                 this.label = 1;
                                 if (var10000.addStaff(member, var4) == var3) {
                                    return var3;
                                 }
                                 break;
                              case 1:
                                 ResultKt.throwOnFailure($result);
                                 break;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           HospitalStaffScreenKt.HospitalStaffScreen$lambda$9($showAddDialog$delegate, false);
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
            }, $composer, 54), (Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(2140797418, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2140797418, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous> (HospitalStaffScreen.kt:95)");
                     }

                     $composer.startReplaceGroup(-1245392562);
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
                     ButtonKt.OutlinedButton(var3, (Modifier)null, false, (Shape)null, (ButtonColors)null, (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-2$app_release(), $composer, 805306374, 510);
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                     }
                  }

               }

               private static final Unit invoke$lambda$1$lambda$0(MutableState $showAddDialog$delegate) {
                  HospitalStaffScreenKt.HospitalStaffScreen$lambda$9($showAddDialog$delegate, false);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Function2)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)ComposableLambdaKt.rememberComposableLambda(742518573, true, new Function2<Composer, Integer, Unit>() {
               @Composable
               @ComposableTarget(
                  applier = "androidx.compose.ui.UiComposable"
               )
               public final void invoke(Composer $composer, int $changed) {
                  if (($changed & 3) == 2 && $composer.getSkipping()) {
                     $composer.skipToGroupEnd();
                  } else {
                     if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(742518573, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous> (HospitalStaffScreen.kt:65)");
                     }

                     int $this$dp$iv = 10;
                     int $i$f$getDp = 0;
                     Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                     MutableState var6 = name$delegate;
                     MutableState var7 = role$delegate;
                     MutableState var8 = department$delegate;
                     MutableState var9 = phone$delegate;
                     int $changed$iv = 48;
                     int $i$f$Column = 0;
                     ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                     Modifier modifier$iv = (Modifier)Modifier.Companion;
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
                     ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                     int var33 = 0;
                     String var69 = HospitalStaffScreenKt.HospitalStaffScreen$lambda$12(var6);
                     $composer.startReplaceGroup(-523401055);
                     boolean invalid$iv = false;
                     int $i$f$cache = 0;
                     Object it$iv = $composer.rememberedValue();
                     int var38 = 0;
                     Object var73;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var39 = var69;
                        int var40 = 0;
                        Function1 var10001 = <undefinedtype>::invoke$lambda$8$lambda$1$lambda$0;
                        var69 = var39;
                        Object value$iv = var10001;
                        $composer.updateRememberedValue(value$iv);
                        var73 = value$iv;
                     } else {
                        var73 = it$iv;
                     }

                     Function1 var42 = (Function1)var73;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var69, var42, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-4$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var69 = HospitalStaffScreenKt.HospitalStaffScreen$lambda$15(var7);
                     $composer.startReplaceGroup(-523397375);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var38 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var57 = var69;
                        int var60 = 0;
                        Function1 var74 = <undefinedtype>::invoke$lambda$8$lambda$3$lambda$2;
                        var69 = var57;
                        Object value$iv = var74;
                        $composer.updateRememberedValue(value$iv);
                        var73 = value$iv;
                     } else {
                        var73 = it$iv;
                     }

                     var42 = (Function1)var73;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var69, var42, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-5$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var69 = HospitalStaffScreenKt.HospitalStaffScreen$lambda$18(var8);
                     $composer.startReplaceGroup(-523393689);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var38 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var58 = var69;
                        int var61 = 0;
                        Function1 var76 = <undefinedtype>::invoke$lambda$8$lambda$5$lambda$4;
                        var69 = var58;
                        Object value$iv = var76;
                        $composer.updateRememberedValue(value$iv);
                        var73 = value$iv;
                     } else {
                        var73 = it$iv;
                     }

                     var42 = (Function1)var73;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var69, var42, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-6$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
                     var69 = HospitalStaffScreenKt.HospitalStaffScreen$lambda$21(var9);
                     $composer.startReplaceGroup(-523389790);
                     invalid$iv = false;
                     $i$f$cache = 0;
                     it$iv = $composer.rememberedValue();
                     var38 = 0;
                     if (it$iv == Composer.Companion.getEmpty()) {
                        String var59 = var69;
                        int var62 = 0;
                        Function1 var78 = <undefinedtype>::invoke$lambda$8$lambda$7$lambda$6;
                        var69 = var59;
                        Object value$iv = var78;
                        $composer.updateRememberedValue(value$iv);
                        var73 = value$iv;
                     } else {
                        var73 = it$iv;
                     }

                     var42 = (Function1)var73;
                     $composer.endReplaceGroup();
                     OutlinedTextFieldKt.OutlinedTextField(var69, var42, (Modifier)null, false, false, (TextStyle)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-7$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, (KeyboardOptions)null, (KeyboardActions)null, false, 0, 0, (MutableInteractionSource)null, (Shape)null, (TextFieldColors)null, $composer, 1572912, 0, 0, 8388540);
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

               private static final Unit invoke$lambda$8$lambda$1$lambda$0(MutableState $name$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalStaffScreenKt.HospitalStaffScreen$lambda$13($name$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$8$lambda$3$lambda$2(MutableState $role$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalStaffScreenKt.HospitalStaffScreen$lambda$16($role$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$8$lambda$5$lambda$4(MutableState $department$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalStaffScreenKt.HospitalStaffScreen$lambda$19($department$delegate, it);
                  return Unit.INSTANCE;
               }

               private static final Unit invoke$lambda$8$lambda$7$lambda$6(MutableState $phone$delegate, String it) {
                  Intrinsics.checkNotNullParameter(it, "it");
                  HospitalStaffScreenKt.HospitalStaffScreen$lambda$22($phone$delegate, it);
                  return Unit.INSTANCE;
               }
            }, $composer, 54), (Shape)null, 0L, 0L, 0L, 0L, 0.0F, (DialogProperties)null, $composer, 1772598, 0, 16276);
         }

         $composer.endReplaceGroup();
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)ComposableLambdaKt.rememberComposableLambda(707149015, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(707149015, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous> (HospitalStaffScreen.kt:102)");
                  }

                  MedQTopBarsKt.MedQTopBar("Staff Management", onBack, (Function2)ComposableLambdaKt.rememberComposableLambda(-1464114267, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-1464114267, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous>.<anonymous> (HospitalStaffScreen.kt:106)");
                           }

                           int $this$dp$iv = 8;
                           int $i$f$getDp = 0;
                           RoundedCornerShape var3 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                           ButtonColors var16 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), 0L, 0L, 0L, $composer, ButtonDefaults.$stable << 12, 14);
                           int $this$dp$iv = 10;
                           int $i$f$getDp = 0;
                           float var10000 = Dp.constructor-impl((float)$this$dp$iv);
                           $this$dp$iv = 0;
                           $i$f$getDp = 0;
                           PaddingValues var17 = PaddingKt.PaddingValues-YgX7TsA(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           Modifier var23 = (Modifier)Modifier.Companion;
                           $i$f$getDp = 34;
                           int $i$f$getDp = 0;
                           Modifier var19 = SizeKt.height-3ABfNKs(var23, Dp.constructor-impl((float)$i$f$getDp));
                           $composer.startReplaceGroup(-523345172);
                           boolean var9 = false;
                           MutableState var10 = showAddDialog$delegate;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var13 = 0;
                           Object var24;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var14 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var24 = value$iv;
                           } else {
                              var24 = it$iv;
                           }

                           Function0 var22 = (Function0)var24;
                           $composer.endReplaceGroup();
                           ButtonKt.Button(var22, var19, false, (Shape)var3, var16, (ButtonElevation)null, (BorderStroke)null, var17, (MutableInteractionSource)null, ComposableSingletons$HospitalStaffScreenKt.INSTANCE.getLambda-8$app_release(), $composer, 817889334, 356);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$1$lambda$0(MutableState $showAddDialog$delegate) {
                        HospitalStaffScreenKt.HospitalStaffScreen$lambda$9($showAddDialog$delegate, true);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), (Modifier)null, $composer, 390, 8);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, 0, ColorKt.getBlueBackground(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(793947884, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(793947884, $dirty, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous> (HospitalStaffScreen.kt:122)");
                  }

                  Modifier modifier$iv = PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues);
                  List var8 = filtered;
                  final MutableIntState var9 = selectedTab$delegate;
                  final List var10 = tabs;
                  MutableState var11 = searchQuery$delegate;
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
                  int var24 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var26x = 0;
                  int var28 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var29 = 14 & $changed$iv$iv$iv >> 6;
                  int var31 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var32 = 6 | 112 & $changed$iv >> 6;
                  ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var35 = 0;
                  TabRowKt.TabRow-pAZo6Ak(HospitalStaffScreenKt.HospitalStaffScreen$lambda$2(var9), (Modifier)null, Color.Companion.getWhite-0d7_KjU(), ColorKt.getBlueAccent(), (Function3)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-66862342, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-66862342, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous>.<anonymous>.<anonymous> (HospitalStaffScreen.kt:132)");
                           }

                           Iterable $this$forEachIndexed$iv = (Iterable)var10;
                           final MutableIntState var4 = var9;
                           int $i$f$forEachIndexed = 0;
                           int index$iv = 0;

                           for(Object item$iv : $this$forEachIndexed$iv) {
                              final int var9x = index$iv++;
                              if (var9x < 0) {
                                 CollectionsKt.throwIndexOverflow();
                              }

                              final String title = (String)item$iv;
                              int var12 = 0;
                              boolean var23 = HospitalStaffScreenKt.HospitalStaffScreen$lambda$2(var4) == var9x;
                              $composer.startReplaceGroup(-840222871);
                              boolean invalid$iv = $composer.changed(var9x);
                              int $i$f$cache = 0;
                              Object it$iv = $composer.rememberedValue();
                              int var17 = 0;
                              Object var10001;
                              if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                                 var10001 = it$iv;
                              } else {
                                 boolean var18 = var23;
                                 int var19 = 0;
                                 Function0 value$iv = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                                 var23 = var18;
                                 $composer.updateRememberedValue(value$iv);
                                 var10001 = value$iv;
                              }

                              Function0 var22 = (Function0)var10001;
                              $composer.endReplaceGroup();
                              TabKt.Tab-wqdebIU(var23, var22, (Modifier)null, false, (Function2)ComposableLambdaKt.rememberComposableLambda(-884160442, true, new Function2<Composer, Integer, Unit>() {
                                 @Composable
                                 @ComposableTarget(
                                    applier = "androidx.compose.ui.UiComposable"
                                 )
                                 public final void invoke(Composer $composer, int $changed) {
                                    if (($changed & 3) == 2 && $composer.getSkipping()) {
                                       $composer.skipToGroupEnd();
                                    } else {
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventStart(-884160442, $changed, -1, "com.medq.app.ui.screens.hospital.HospitalStaffScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (HospitalStaffScreen.kt:137)");
                                       }

                                       TextKt.Text--4IGK_g(title, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium(), 0L, 0L, HospitalStaffScreenKt.HospitalStaffScreen$lambda$2(var4) == var9x ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null), $composer, 0, 0, 65534);
                                       if (ComposerKt.isTraceInProgress()) {
                                          ComposerKt.traceEventEnd();
                                       }
                                    }

                                 }
                              }, $composer, 54), (Function2)null, 0L, 0L, (MutableInteractionSource)null, $composer, 24576, 492);
                           }

                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }

                     private static final Unit invoke$lambda$2$lambda$1$lambda$0(int $index, MutableIntState $selectedTab$delegate) {
                        HospitalStaffScreenKt.HospitalStaffScreen$lambda$3($selectedTab$delegate, $index);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 1573248, 50);
                  Modifier var101 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var101, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var101 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 4;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-VpY3zN4(var101, var10001, Dp.constructor-impl((float)$this$dp$iv));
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
                  int var56 = 14 & $changed$iv$iv$ivx >> 6;
                  int var58 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var59 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var103 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var62 = 0;
                  String var104 = HospitalStaffScreenKt.HospitalStaffScreen$lambda$5(var11);
                  $composer.startReplaceGroup(1510601927);
                  boolean var64 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var67 = 0;
                  Object var108;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     String var68 = var104;
                     int var69 = 0;
                     Function1 var107 = <undefinedtype>::invoke$lambda$6$lambda$2$lambda$1$lambda$0;
                     var104 = var68;
                     Object value$iv = var107;
                     $composer.updateRememberedValue(value$iv);
                     var108 = value$iv;
                  } else {
                     var108 = it$iv;
                  }

                  Function1 var71 = (Function1)var108;
                  $composer.endReplaceGroup();
                  MedQTextFieldsKt.MedQSearchBar(var104, var71, (Modifier)null, "Search staff by name or role...", (Function0)null, $composer, 3120, 20);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var105 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 8;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var105, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  var105 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  var108 = null;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  float var10002 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 6;
                  $i$f$getDp = 0;
                  PaddingValues var110 = PaddingKt.PaddingValues-YgX7TsA(var10002, Dp.constructor-impl((float)$this$dp$iv));
                  boolean var10003 = false;
                  $this$dp$iv = 10;
                  $i$f$getDp = 0;
                  Arrangement.Vertical var10004 = (Arrangement.Vertical)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  Object var10005 = null;
                  Object var10006 = null;
                  boolean var10007 = false;
                  $composer.startReplaceGroup(-523267960);
                  propagateMinConstraints$iv = $composer.changedInstance(var8);
                  $changed$iv = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var99 = 0;
                  Object var10008;
                  if (!propagateMinConstraints$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10008 = it$iv;
                  } else {
                     boolean var72 = false;
                     Object var73 = null;
                     Object var74 = null;
                     Arrangement.Vertical var75 = var10004;
                     boolean var76 = false;
                     PaddingValues var77 = var110;
                     Object var78 = null;
                     Modifier var79 = var105;
                     $changed$iv$ivx = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$4;
                     var105 = var79;
                     var108 = var78;
                     var110 = var77;
                     var10003 = var76;
                     var10004 = var75;
                     var10005 = var74;
                     var10006 = var73;
                     var10007 = var72;
                     $composer.updateRememberedValue(value$iv);
                     var10008 = value$iv;
                  }

                  Function1 var88 = (Function1)var10008;
                  $composer.endReplaceGroup();
                  LazyDslKt.LazyColumn(var105, (LazyListState)var108, var110, var10003, var10004, (Alignment.Horizontal)var10005, (FlingBehavior)var10006, var10007, var88, $composer, 24966, 234);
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

            private static final Unit invoke$lambda$6$lambda$2$lambda$1$lambda$0(MutableState $searchQuery$delegate, String it) {
               Intrinsics.checkNotNullParameter(it, "it");
               HospitalStaffScreenKt.HospitalStaffScreen$lambda$6($searchQuery$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$6$lambda$5$lambda$4(List $filtered, LazyListScope $this$LazyColumn) {
               Intrinsics.checkNotNullParameter($this$LazyColumn, "$this$LazyColumn");
               Function1 key$iv = null;
               Function1 contentType$iv = HospitalStaffScreenKt$HospitalStaffScreen$6$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$1.INSTANCE;
               int $i$f$items = 0;
               $this$LazyColumn.items($filtered.size(), (Function1)null, new HospitalStaffScreenKt$HospitalStaffScreen$6$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$3(contentType$iv, $filtered), (Function4)ComposableLambdaKt.composableLambdaInstance(-632812321, true, new HospitalStaffScreenKt$HospitalStaffScreen$6$invoke$lambda$6$lambda$5$lambda$4$$inlined$items$default$4($filtered)));
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 805306416, 445);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var105 = $composer.endRestartGroup();
      if (var105 != null) {
         var105.updateScope(HospitalStaffScreenKt::HospitalStaffScreen$lambda$25);
      }

   }

   private static final List<StaffMember> HospitalStaffScreen$lambda$0(State<? extends List<StaffMember>> $staffList$delegate) {
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (List)$staffList$delegate.getValue();
   }

   private static final int HospitalStaffScreen$lambda$2(MutableIntState $selectedTab$delegate) {
      IntState $this$getValue$iv = (IntState)$selectedTab$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return $this$getValue$iv.getIntValue();
   }

   private static final void HospitalStaffScreen$lambda$3(MutableIntState $selectedTab$delegate, int var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedTab$delegate.setIntValue(var1);
   }

   private static final String HospitalStaffScreen$lambda$5(MutableState<String> $searchQuery$delegate) {
      State $this$getValue$iv = (State)$searchQuery$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalStaffScreen$lambda$6(MutableState<String> $searchQuery$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $searchQuery$delegate.setValue(var1);
   }

   private static final boolean HospitalStaffScreen$lambda$8(MutableState<Boolean> $showAddDialog$delegate) {
      State $this$getValue$iv = (State)$showAddDialog$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void HospitalStaffScreen$lambda$9(MutableState<Boolean> $showAddDialog$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $showAddDialog$delegate.setValue(value$iv);
   }

   private static final String HospitalStaffScreen$lambda$12(MutableState<String> $name$delegate) {
      State $this$getValue$iv = (State)$name$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalStaffScreen$lambda$13(MutableState<String> $name$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $name$delegate.setValue(var1);
   }

   private static final String HospitalStaffScreen$lambda$15(MutableState<String> $role$delegate) {
      State $this$getValue$iv = (State)$role$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalStaffScreen$lambda$16(MutableState<String> $role$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $role$delegate.setValue(var1);
   }

   private static final String HospitalStaffScreen$lambda$18(MutableState<String> $department$delegate) {
      State $this$getValue$iv = (State)$department$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalStaffScreen$lambda$19(MutableState<String> $department$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $department$delegate.setValue(var1);
   }

   private static final String HospitalStaffScreen$lambda$21(MutableState<String> $phone$delegate) {
      State $this$getValue$iv = (State)$phone$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void HospitalStaffScreen$lambda$22(MutableState<String> $phone$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $phone$delegate.setValue(var1);
   }

   private static final Unit HospitalStaffScreen$lambda$24$lambda$23(MutableState $showAddDialog$delegate) {
      HospitalStaffScreen$lambda$9($showAddDialog$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit HospitalStaffScreen$lambda$25(MedQRepository $repository, Function0 $onBack, int $$changed, Composer $composer, int $force) {
      HospitalStaffScreen($repository, $onBack, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

