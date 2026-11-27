package com.medq.app.ui.screens.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScope;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import com.medq.app.R.drawable;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H\u0007Â¢\u0006\u0002\u0010\u0007Â¨\u0006\b"},
   d2 = {"SplashScreen", "", "repository", "Lcom/medq/app/data/repository/MedQRepository;", "onNavigateNext", "Lkotlin/Function1;", "", "(Lcom/medq/app/data/repository/MedQRepository;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "app_release"}
)
@SourceDebugExtension({"SMAP\nSplashScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SplashScreen.kt\ncom/medq/app/ui/screens/auth/SplashScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 4 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 5 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 6 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,62:1\n1225#2,6:63\n71#3:69\n68#3,6:70\n74#3:104\n78#3:108\n79#4,6:76\n86#4,4:91\n90#4,2:101\n94#4:107\n368#5,9:82\n377#5:103\n378#5,2:105\n4034#6,6:95\n*S KotlinDebug\n*F\n+ 1 SplashScreen.kt\ncom/medq/app/ui/screens/auth/SplashScreenKt\n*L\n28#1:63,6\n48#1:69\n48#1:70,6\n48#1:104\n48#1:108\n48#1:76,6\n48#1:91,4\n48#1:101,2\n48#1:107\n48#1:82,9\n48#1:103\n48#1:105,2\n48#1:95,6\n*E\n"})
public final class SplashScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void SplashScreen(@NotNull final MedQRepository repository, @NotNull final Function1<? super String, Unit> onNavigateNext, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onNavigateNext, "onNavigateNext");
      $composer = $composer.startRestartGroup(849109084);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ((($changed & 8) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onNavigateNext) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(849109084, $dirty, -1, "com.medq.app.ui.screens.auth.SplashScreen (SplashScreen.kt:26)");
         }

         Unit var10000 = Unit.INSTANCE;
         $composer.startReplaceGroup(1141130660);
         boolean invalid$iv = (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(repository)) | ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var10 = 0;
         Object var43;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var43 = it$iv;
         } else {
            Unit var32 = var10000;
            int var11 = 0;
            Function2 var10001 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
               boolean Z$0;
               Object L$0;
               int label;

               public final Object invokeSuspend(Object $result) {
                  boolean onboardingDone;
                  String currentUserId;
                  Object var10000;
                  label74: {
                     Object var5;
                     label75: {
                        label60: {
                           label59: {
                              var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              switch (this.label) {
                                 case 0:
                                    ResultKt.throwOnFailure($result);
                                    MedQRepository var8 = repository;
                                    Continuation var10001 = (Continuation)this;
                                    this.label = 1;
                                    if (var8.ensureInitialized(var10001) == var5) {
                                       return var5;
                                    }
                                    break;
                                 case 1:
                                    ResultKt.throwOnFailure($result);
                                    break;
                                 case 2:
                                    ResultKt.throwOnFailure($result);
                                    break label59;
                                 case 3:
                                    ResultKt.throwOnFailure($result);
                                    var10000 = $result;
                                    break label60;
                                 case 4:
                                    onboardingDone = this.Z$0;
                                    ResultKt.throwOnFailure($result);
                                    var10000 = $result;
                                    break label75;
                                 case 5:
                                    onboardingDone = this.Z$0;
                                    currentUserId = (String)this.L$0;
                                    ResultKt.throwOnFailure($result);
                                    var10000 = $result;
                                    break label74;
                                 default:
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              Continuation var12 = (Continuation)this;
                              this.label = 2;
                              if (DelayKt.delay(2000L, var12) == var5) {
                                 return var5;
                              }
                           }

                           Flow var9 = repository.getDataStore().isOnboardingCompleted();
                           Continuation var13 = (Continuation)this;
                           this.label = 3;
                           var10000 = FlowKt.first(var9, var13);
                           if (var10000 == var5) {
                              return var5;
                           }
                        }

                        onboardingDone = (Boolean)var10000;
                        Flow var10 = repository.getDataStore().getCurrentUserId();
                        Continuation var14 = (Continuation)this;
                        this.Z$0 = onboardingDone;
                        this.label = 4;
                        var10000 = FlowKt.first(var10, var14);
                        if (var10000 == var5) {
                           return var5;
                        }
                     }

                     currentUserId = (String)var10000;
                     Flow var11 = repository.getDataStore().getCurrentUserRole();
                     Continuation var15 = (Continuation)this;
                     this.L$0 = currentUserId;
                     this.Z$0 = onboardingDone;
                     this.label = 5;
                     var10000 = FlowKt.first(var11, var15);
                     if (var10000 == var5) {
                        return var5;
                     }
                  }

                  String currentRole = (String)var10000;
                  if (!onboardingDone) {
                     onNavigateNext.invoke("onboarding");
                  } else if (currentUserId != null && currentRole != null) {
                     if (Intrinsics.areEqual(currentRole, "HOSPITAL")) {
                        onNavigateNext.invoke("hospital_home");
                     } else {
                        onNavigateNext.invoke("patient_home");
                     }
                  } else {
                     onNavigateNext.invoke("role_selection");
                  }

                  return Unit.INSTANCE;
               }

               public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                  return (Continuation)(new <anonymous constructor>($completion));
               }

               public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                  return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
               }
            };
            var10000 = var32;
            Object value$iv = var10001;
            $composer.updateRememberedValue(value$iv);
            var43 = value$iv;
         }

         Function2 var5 = (Function2)var43;
         $composer.endReplaceGroup();
         EffectsKt.LaunchedEffect(var10000, var5, $composer, 6);
         Modifier var34 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), ColorKt.getNavyDark(), (Shape)null, 2, (Object)null);
         $i$f$cache = 6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$iv);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var34);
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
         int var28 = 6 | 112 & $i$f$cache >> 6;
         BoxScope var41 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var31 = 0;
         ImageKt.Image(PainterResources_androidKt.painterResource(drawable.bg_splash, $composer, 0), "MedQ - Your Health, Connected", SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Alignment)null, ContentScale.Companion.getCrop(), 0.0F, (ColorFilter)null, $composer, 25008, 104);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var42 = $composer.endRestartGroup();
      if (var42 != null) {
         var42.updateScope(SplashScreenKt::SplashScreen$lambda$2);
      }

   }

   private static final Unit SplashScreen$lambda$2(MedQRepository $repository, Function1 $onNavigateNext, int $$changed, Composer $composer, int $force) {
      SplashScreen($repository, $onNavigateNext, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

