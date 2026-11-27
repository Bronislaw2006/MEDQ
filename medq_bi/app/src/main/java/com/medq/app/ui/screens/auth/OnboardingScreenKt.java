package com.medq.app.ui.screens.auth;

import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.Easing;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.gestures.TargetedFlingBehavior;
import androidx.compose.foundation.gestures.snapping.SnapPosition;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.pager.PageSize;
import androidx.compose.foundation.pager.PagerKt;
import androidx.compose.foundation.pager.PagerScope;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.PagerStateKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonElevation;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.MaterialTheme;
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
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Path;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.font.GenericFontFamily;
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
import com.medq.app.R.drawable;
import com.medq.app.data.local.DataStoreManager;
import com.medq.app.data.repository.MedQRepository;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release"}
)
@SourceDebugExtension({"SMAP\nOnboardingScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnboardingScreen.kt\ncom/medq/app/ui/screens/auth/OnboardingScreenKt\n+ 2 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 3 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 6 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 7 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 8 Composer.kt\nandroidx/compose/runtime/Updater\n+ 9 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 10 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 11 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 12 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,303:1\n481#2:304\n480#2,4:305\n484#2,2:312\n488#2:318\n1225#3,3:309\n1228#3,3:315\n1225#3,6:319\n1225#3,6:434\n1225#3,6:477\n1225#3,6:646\n480#4:314\n71#5:325\n68#5,6:326\n74#5:360\n71#5:397\n68#5,6:398\n74#5:432\n71#5:441\n69#5,5:442\n74#5:475\n71#5:484\n68#5,6:485\n74#5:519\n78#5:523\n78#5:527\n78#5:531\n78#5:670\n79#6,6:332\n86#6,4:347\n90#6,2:357\n79#6,6:368\n86#6,4:383\n90#6,2:393\n79#6,6:404\n86#6,4:419\n90#6,2:429\n79#6,6:447\n86#6,4:462\n90#6,2:472\n79#6,6:491\n86#6,4:506\n90#6,2:516\n94#6:522\n94#6:526\n94#6:530\n79#6,6:539\n86#6,4:554\n90#6,2:564\n79#6,6:575\n86#6,4:590\n90#6,2:600\n79#6,6:609\n86#6,4:624\n90#6,2:634\n94#6:644\n94#6:657\n94#6:661\n94#6:665\n94#6:669\n368#7,9:338\n377#7:359\n368#7,9:374\n377#7:395\n368#7,9:410\n377#7:431\n368#7,9:453\n377#7:474\n368#7,9:497\n377#7:518\n378#7,2:520\n378#7,2:524\n378#7,2:528\n368#7,9:545\n377#7:566\n368#7,9:581\n377#7:602\n368#7,9:615\n377#7:636\n378#7,2:642\n378#7,2:655\n378#7,2:659\n378#7,2:663\n378#7,2:667\n4034#8,6:351\n4034#8,6:387\n4034#8,6:423\n4034#8,6:466\n4034#8,6:510\n4034#8,6:558\n4034#8,6:594\n4034#8,6:628\n86#9:361\n83#9,6:362\n89#9:396\n86#9:533\n84#9,5:534\n89#9:567\n86#9:568\n83#9,6:569\n89#9:603\n93#9:658\n93#9:662\n93#9:666\n149#10:433\n149#10:440\n149#10:476\n149#10:483\n149#10:532\n149#10:604\n149#10:605\n149#10:639\n149#10:640\n149#10:652\n149#10:653\n149#10:654\n99#11,3:606\n102#11:637\n106#11:645\n1863#12:638\n1864#12:641\n*S KotlinDebug\n*F\n+ 1 OnboardingScreen.kt\ncom/medq/app/ui/screens/auth/OnboardingScreenKt\n*L\n58#1:304\n58#1:305,4\n58#1:312,2\n58#1:318\n58#1:309,3\n58#1:315,3\n81#1:319,6\n122#1:434,6\n155#1:477,6\n270#1:646,6\n58#1:314\n90#1:325\n90#1:326,6\n90#1:360\n99#1:397\n99#1:398,6\n99#1:432\n144#1:441\n144#1:442,5\n144#1:475\n151#1:484\n151#1:485,6\n151#1:519\n151#1:523\n144#1:527\n99#1:531\n90#1:670\n90#1:332,6\n90#1:347,4\n90#1:357,2\n95#1:368,6\n95#1:383,4\n95#1:393,2\n99#1:404,6\n99#1:419,4\n99#1:429,2\n144#1:447,6\n144#1:462,4\n144#1:472,2\n151#1:491,6\n151#1:506,4\n151#1:516,2\n151#1:522\n144#1:526\n99#1:530\n171#1:539,6\n171#1:554,4\n171#1:564,2\n243#1:575,6\n243#1:590,4\n243#1:600,2\n248#1:609,6\n248#1:624,4\n248#1:634,2\n248#1:644\n243#1:657\n171#1:661\n95#1:665\n90#1:669\n90#1:338,9\n90#1:359\n95#1:374,9\n95#1:395\n99#1:410,9\n99#1:431\n144#1:453,9\n144#1:474\n151#1:497,9\n151#1:518\n151#1:520,2\n144#1:524,2\n99#1:528,2\n171#1:545,9\n171#1:566\n243#1:581,9\n243#1:602\n248#1:615,9\n248#1:636\n248#1:642,2\n243#1:655,2\n171#1:659,2\n95#1:663,2\n90#1:667,2\n90#1:351,6\n95#1:387,6\n99#1:423,6\n144#1:466,6\n151#1:510,6\n171#1:558,6\n243#1:594,6\n248#1:628,6\n95#1:361\n95#1:362,6\n95#1:396\n171#1:533\n171#1:534,5\n171#1:567\n243#1:568\n243#1:569,6\n243#1:603\n243#1:658\n171#1:662\n95#1:666\n120#1:433\n148#1:440\n153#1:476\n156#1:483\n176#1:532\n249#1:604\n251#1:605\n258#1:639\n259#1:640\n281#1:652\n282#1:653\n297#1:654\n248#1:606,3\n248#1:637\n248#1:645\n253#1:638\n253#1:641\n*E\n"})
public final class OnboardingScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void OnboardingScreen(@NotNull MedQRepository repository, @NotNull Function0<Unit> onFinish, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onFinish, "onFinish");
      $composer = $composer.startRestartGroup(-1784839939);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ((($changed & 8) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= $composer.changedInstance(onFinish) ? 32 : 16;
      }

      if (($dirty & 19) == 18 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1784839939, $dirty, -1, "com.medq.app.ui.screens.auth.OnboardingScreen (OnboardingScreen.kt:56)");
         }

         boolean var7 = false;
         int $i$f$rememberCoroutineScope = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var14 = 0;
         Object var10000;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            int var16 = 0;
            EmptyCoroutineContext value$iv = EmptyCoroutineContext.INSTANCE;
            CoroutineScope var157 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)value$iv, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var157);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         CoroutineScope scope = wrapper$iv;
         OnboardingSlideData[] pagerState = new OnboardingSlideData[]{new OnboardingSlideData(drawable.img_onboarding_doctor, "Smarter Healthcare.\nA Healthier ", "You.", (String)null, "Book tests, manage medicines, track your health and more â€” all in one secure platform.", 8, (DefaultConstructorMarker)null), new OnboardingSlideData(drawable.img_onboarding_diagnostics, "Diagnostics Made ", "Simple.", (String)null, "Find trusted centres, compare diagnostic tests, check slots and book instantly.", 8, (DefaultConstructorMarker)null), new OnboardingSlideData(drawable.img_onboarding_health, "Your Health,\nBetter ", "Organized.", (String)null, "Keep track of daily medicines, view digital reports and manage appointments in one place.", 8, (DefaultConstructorMarker)null)};
         final List slides = CollectionsKt.listOf(pagerState);
         byte var301 = 0;
         float var10001 = 0.0F;
         $composer.startReplaceGroup(487365412);
         boolean propagateMinConstraints$iv = $composer.changed(slides);
         invalid$iv$iv = (boolean)0;
         Object it$iv = $composer.rememberedValue();
         int var169 = 0;
         Object var10002;
         if (!propagateMinConstraints$iv && it$iv != Composer.Companion.getEmpty()) {
            var10002 = it$iv;
         } else {
            float var155 = 0.0F;
            byte var154 = 0;
            var14 = 0;
            Function0 value$iv = OnboardingScreenKt::OnboardingScreen$lambda$1$lambda$0;
            var301 = var154;
            var10001 = var155;
            $composer.updateRememberedValue(value$iv);
            var10002 = value$iv;
         }

         Function0 modifier$iv = (Function0)var10002;
         $composer.endReplaceGroup();
         PagerState pagerState = PagerStateKt.rememberPagerState(var301, var10001, modifier$iv, $composer, 0, 3);
         Modifier var163 = BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         invalid$iv$iv = (boolean)6;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         propagateMinConstraints$iv = false;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, propagateMinConstraints$iv);
         var14 = 112 & invalid$iv$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var163);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & var14 << 6;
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
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var31 = 6 | 112 & invalid$iv$iv >> 6;
         BoxScope var302 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var34 = 0;
         Modifier modifier$iv = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         byte $changed$iv = 6;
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
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var58 = 6 | 112 & $changed$iv >> 6;
         ColumnScope $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var61 = 0;
         Modifier modifier$iv = ColumnScope.weight$default($this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416, SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), 1.15F, false, 2, (Object)null);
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
         BoxScope $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var88 = 0;
         PagerKt.HorizontalPager-oI3XNZo(pagerState, SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (PaddingValues)null, (PageSize)null, 0, 0.0F, (Alignment.Vertical)null, (TargetedFlingBehavior)null, false, false, (Function1)null, (NestedScrollConnection)null, (SnapPosition)null, (Function4)ComposableLambdaKt.rememberComposableLambda(-576412071, true, new Function4<PagerScope, Integer, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(PagerScope $this$HorizontalPager, int page, Composer $composer, int $changed) {
               Intrinsics.checkNotNullParameter($this$HorizontalPager, "$this$HorizontalPager");
               if (ComposerKt.isTraceInProgress()) {
                  ComposerKt.traceEventStart(-576412071, $changed, -1, "com.medq.app.ui.screens.auth.OnboardingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:107)");
               }

               ImageKt.Image(PainterResources_androidKt.painterResource(((OnboardingSlideData)slides.get(page)).getImageRes(), $composer, 0), "Healthcare photography", SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Alignment)null, ContentScale.Companion.getCrop(), 0.0F, (ColorFilter)null, $composer, 25008, 104);
               if (ComposerKt.isTraceInProgress()) {
                  ComposerKt.traceEventEnd();
               }

            }
         }, $composer, 54), $composer, 48, 3072, 8188);
         Modifier var319 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         int $this$dp$iv = 70;
         int $i$f$getDp = 0;
         Modifier var303 = $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249.align(SizeKt.height-3ABfNKs(var319, Dp.constructor-impl((float)$this$dp$iv)), Alignment.Companion.getBottomCenter());
         $composer.startReplaceGroup(860922751);
         boolean propagateMinConstraints$iv = (boolean)0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var94 = 0;
         Object var321;
         if (it$iv == Composer.Companion.getEmpty()) {
            Modifier var95 = var303;
            int var96 = 0;
            Function1 var320 = OnboardingScreenKt::OnboardingScreen$lambda$17$lambda$16$lambda$9$lambda$4$lambda$3;
            var303 = var95;
            Object value$iv = var320;
            $composer.updateRememberedValue(value$iv);
            var321 = value$iv;
         } else {
            var321 = it$iv;
         }

         Function1 $this$dp$iv = (Function1)var321;
         $composer.endReplaceGroup();
         CanvasKt.Canvas(var303, $this$dp$iv, $composer, 48);
         var303 = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null));
         int $this$dp$iv = 20;
         $i$f$getDp = 0;
         float var322 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 12;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var303, var322, Dp.constructor-impl((float)$this$dp$iv));
         Alignment $i$f$getDp = Alignment.Companion.getTopEnd();
         $i$f$cache = 48;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         propagateMinConstraints$iv = (boolean)0;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy($i$f$getDp, propagateMinConstraints$iv);
         int $i$f$Layout = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $i$f$ReusableComposeNode = 6 | 896 & $i$f$Layout << 6;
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
         int var110 = 14 & $i$f$ReusableComposeNode >> 6;
         int var112 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var113 = 6 | 112 & $i$f$cache >> 6;
         BoxScope var305 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var116 = 0;
         Modifier var306 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 18;
         int $i$f$getDp = 0;
         var306 = BackgroundKt.background-bw27NRU$default(ClipKt.clip(var306, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv))), ColorKt.Color(1713252667), (Shape)null, 2, (Object)null);
         boolean var323 = false;
         var10002 = null;
         Object var10003 = null;
         $composer.startReplaceGroup(1135878985);
         boolean invalid$iv = $composer.changedInstance(scope) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(repository)) | ($dirty & 112) == 32;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var122 = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var123 = null;
            Object var124 = null;
            boolean var125 = false;
            Modifier var126 = var306;
            int var127 = 0;
            Function0 value$iv = OnboardingScreenKt::OnboardingScreen$lambda$17$lambda$16$lambda$9$lambda$8$lambda$6$lambda$5;
            var306 = var126;
            var323 = var125;
            var10002 = var124;
            var10003 = var123;
            $composer.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 $this$dp$iv = (Function0)var10004;
         $composer.endReplaceGroup();
         var306 = ClickableKt.clickable-XHw0xAI$default(var306, var323, (String)var10002, (Role)var10003, $this$dp$iv, 7, (Object)null);
         int $this$dp$iv = 18;
         $i$f$getDp = 0;
         float var324 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 6;
         $i$f$getDp = 0;
         Modifier $i$f$getDp = PaddingKt.padding-VpY3zN4(var306, var324, Dp.constructor-impl((float)$this$dp$iv));
         $i$f$cache = 0;
         int $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 733328855, "CC(Box)P(2,1,3)72@3384L130:Box.kt#2w3rfo");
         Alignment contentAlignment$iv = Alignment.Companion.getTopStart();
         invalid$iv = (boolean)0;
         MeasurePolicy measurePolicy$iv = BoxKt.maybeCachedBoxMeasurePolicy(contentAlignment$iv, invalid$iv);
         int $changed$iv$iv = 112 & $i$f$cache << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $i$f$getDp);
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
         int var137 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var139 = 0;
         int var141 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var144 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
         int var145 = 6 | 112 & $i$f$cache >> 6;
         BoxScope var309 = (BoxScope)BoxScopeInstance.INSTANCE;
         int var148 = 0;
         long var330 = Color.Companion.getWhite-0d7_KjU();
         TextStyle var149 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
         FontWeight var150 = FontWeight.Companion.getMedium();
         long var151 = TextUnitKt.getSp(13);
         TextKt.Text--4IGK_g("Skip", (Modifier)null, var330, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(var149, 0L, var151, var150, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null), $composer, 390, 0, 65530);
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
         Modifier var310 = BackgroundKt.background-bw27NRU$default(ColumnScope.weight$default($this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416, SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), 0.95F, false, 2, (Object)null), Color.Companion.getWhite-0d7_KjU(), (Shape)null, 2, (Object)null);
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         var324 = Dp.constructor-impl((float)$this$dp$iv);
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var310, var324, Dp.constructor-impl((float)$this$dp$iv));
         Arrangement.Vertical verticalArrangement$iv = (Arrangement.Vertical)Arrangement.INSTANCE.getSpaceBetween();
         $changed$iv = 48;
         $i$f$Box = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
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
         ColumnScope var311 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         var88 = 0;
         CrossfadeKt.Crossfade(pagerState.getCurrentPage(), (Modifier)null, (FiniteAnimationSpec)AnimationSpecKt.tween$default(300, 0, (Easing)null, 6, (Object)null), "slideContent", (Function3)ComposableLambdaKt.rememberComposableLambda(1465181317, true, new Function3<Integer, Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(int page, Composer $composer, int $changed) {
               int $dirty = $changed;
               if (($changed & 6) == 0) {
                  $dirty = $changed | ($composer.changed(page) ? 4 : 2);
               }

               if (($dirty & 19) == 18 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(1465181317, $dirty, -1, "com.medq.app.ui.screens.auth.OnboardingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:184)");
                  }

                  OnboardingSlideData currentSlide = (OnboardingSlideData)slides.get(page);
                  byte $changed$iv = 0;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Modifier modifier$iv = (Modifier)Modifier.Companion;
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
                  ColumnScope var10000 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var32 = 0;
                  Modifier var89 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 4;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var89, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $this$dp$iv = 0;
                  AnnotatedString.Builder $i$f$getDp = new AnnotatedString.Builder(0, 1, (DefaultConstructorMarker)null);
                  int var36 = 0;
                  AnnotatedString.Builder $this$withStyle$iv = $i$f$getDp;
                  long var38 = com.medq.app.ui.theme.ColorKt.getSlate900();
                  FontWeight var40 = FontWeight.Companion.getBold();
                  long var41 = TextUnitKt.getSp(28);
                  GenericFontFamily var43 = FontFamily.Companion.getSerif();
                  SpanStyle style$iv = new SpanStyle(var38, var41, var40, (FontStyle)null, (FontSynthesis)null, (FontFamily)var43, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (PlatformSpanStyle)null, (DrawStyle)null, 65496, (DefaultConstructorMarker)null);
                  int $i$f$withStyle = 0;
                  int index$iv = $i$f$getDp.pushStyle(style$iv);

                  try {
                     int var47 = 0;
                     $this$withStyle$iv.append(currentSlide.getTitlePrefix());
                     Unit $this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u240 = Unit.INSTANCE;
                  } finally {
                     $i$f$getDp.pop(index$iv);
                  }

                  $this$withStyle$iv = $i$f$getDp;
                  var38 = com.medq.app.ui.theme.ColorKt.getNavyDark();
                  FontWeight index$ivx = FontWeight.Companion.getBold();
                  var41 = TextUnitKt.getSp(28);
                  var43 = FontFamily.Companion.getSerif();
                  style$iv = new SpanStyle(var38, var41, index$ivx, (FontStyle)null, (FontSynthesis)null, (FontFamily)var43, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (PlatformSpanStyle)null, (DrawStyle)null, 65496, (DefaultConstructorMarker)null);
                  $i$f$withStyle = 0;
                  int var74 = $i$f$getDp.pushStyle(style$iv);

                  try {
                     int var87 = 0;
                     $this$withStyle$iv.append(currentSlide.getTitleHighlight());
                     Unit $this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u241 = Unit.INSTANCE;
                  } finally {
                     $i$f$getDp.pop(var74);
                  }

                  if (((CharSequence)currentSlide.getTitleSuffix()).length() > 0) {
                     $this$withStyle$iv = $i$f$getDp;
                     var38 = com.medq.app.ui.theme.ColorKt.getSlate900();
                     FontWeight var75 = FontWeight.Companion.getBold();
                     var41 = TextUnitKt.getSp(28);
                     var43 = FontFamily.Companion.getSerif();
                     style$iv = new SpanStyle(var38, var41, var75, (FontStyle)null, (FontSynthesis)null, (FontFamily)var43, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (PlatformSpanStyle)null, (DrawStyle)null, 65496, (DefaultConstructorMarker)null);
                     $i$f$withStyle = 0;
                     int index$iv = $i$f$getDp.pushStyle(style$iv);

                     try {
                        int var88 = 0;
                        $this$withStyle$iv.append(currentSlide.getTitleSuffix());
                        Unit $this$invoke_u24lambda_u244_u24lambda_u243_u24lambda_u242 = Unit.INSTANCE;
                     } finally {
                        $i$f$getDp.pop(index$iv);
                     }
                  }

                  TextKt.Text-IbK3jfQ($i$f$getDp.toAnnotatedString(), (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, TextUnitKt.getSp(36), 0, false, 0, 0, (Map)null, (Function1)null, (TextStyle)null, $composer, 0, 6, 261118);
                  var89 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var89, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  String var64 = currentSlide.getDescription();
                  TextStyle $this$invoke_u24lambda_u244_u24lambda_u243 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyLarge(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, TextUnitKt.getSp(22), (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16646141, (Object)null);
                  long var48 = com.medq.app.ui.theme.ColorKt.getSlate500();
                  TextKt.Text--4IGK_g(var64, (Modifier)null, var48, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$invoke_u24lambda_u244_u24lambda_u243, $composer, 0, 0, 65530);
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
         }, $composer, 54), $composer, 28032, 2);
         modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Alignment.Horizontal contentAlignment$iv = Alignment.Companion.getCenterHorizontally();
         propagateMinConstraints$iv = (boolean)390;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, contentAlignment$iv, $composer, 14 & propagateMinConstraints$iv >> 3 | 112 & propagateMinConstraints$iv >> 3);
         int var222 = 112 & propagateMinConstraints$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         $i$f$Layout = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$iv);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int $changed$iv$iv$iv = 6 | 896 & var222 << 6;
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

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var233 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var235 = 0;
         int $this$set_impl_u24lambda_u240$iv$iv$iv = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), $i$f$Layout)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue($i$f$Layout);
            $this$Layout_u24lambda_u240$iv$iv.apply($i$f$Layout, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         var109 = 14 & $changed$iv$iv$iv >> 6;
         int $composer$iv = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         var112 = 6 | 112 & propagateMinConstraints$iv >> 6;
         var311 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u248 = 0;
         var116 = 8;
         int $i$f$getDp = 0;
         Arrangement.HorizontalOrVertical contentAlignment$iv = Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)var116));
         Alignment.Vertical $this$dp$iv = Alignment.Companion.getCenterVertically();
         Modifier var313 = (Modifier)Modifier.Companion;
         invalid$iv = (boolean)22;
         $i$f$cache = 0;
         Modifier $i$f$getDp = PaddingKt.padding-qDBjuR0$default(var313, 0.0F, 0.0F, 0.0F, Dp.constructor-impl((float)invalid$iv), 7, (Object)null);
         invalid$iv = (boolean)438;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)contentAlignment$iv, $this$dp$iv, $composer, 14 & invalid$iv >> 3 | 112 & invalid$iv >> 3);
         int $changed$iv$iv = 112 & invalid$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $i$f$getDp);
         Function0 factory$iv$iv$iv = ComposeUiNode.Companion.getConstructor();
         int value$iv = 6 | 896 & $changed$iv$iv << 6;
         $i$f$Layout = 0;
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
         int var283 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var285 = 0;
         $i$f$ReusableComposeNode = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & value$iv >> 6;
         int var288 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         var139 = 6 | 112 & invalid$iv >> 6;
         Composer $this$set_impl_u24lambda_u240$iv$iv$iv = $composer;
         RowScope var314 = (RowScope)RowScopeInstance.INSTANCE;
         $changed$iv = 0;
         $composer.startReplaceGroup(494122493);
         Iterable $this$forEach$iv = (Iterable)CollectionsKt.getIndices((Collection)slides);
         var144 = 0;
         Iterator var292 = $this$forEach$iv.iterator();

         while(var292.hasNext()) {
            int element$iv = ((IntIterator)var292).nextInt();
            var148 = 0;
            boolean isActive = element$iv == pagerState.getCurrentPage();
            Modifier var315 = (Modifier)Modifier.Companion;
            if (isActive) {
               int $this$dp$iv = 22;
               int $i$f$getDp = 0;
               var324 = Dp.constructor-impl((float)$this$dp$iv);
            } else {
               int $this$dp$iv = 7;
               int $i$f$getDp = 0;
               var324 = Dp.constructor-impl((float)$this$dp$iv);
            }

            int $this$dp$iv = 7;
            int $i$f$getDp = 0;
            BoxKt.Box(BackgroundKt.background-bw27NRU$default(ClipKt.clip(SizeKt.size-VpY3zN4(var315, var324, Dp.constructor-impl((float)$this$dp$iv)), (Shape)RoundedCornerShapeKt.getCircleShape()), isActive ? com.medq.app.ui.theme.ColorKt.getNavyDark() : com.medq.app.ui.theme.ColorKt.getSlate300(), (Shape)null, 2, (Object)null), $this$set_impl_u24lambda_u240$iv$iv$iv, 0);
         }

         $this$set_impl_u24lambda_u240$iv$iv$iv.endReplaceGroup();
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         final boolean isLastPage = pagerState.getCurrentPage() == CollectionsKt.getLastIndex(slides);
         $composer.startReplaceGroup(1136049506);
         invalid$iv = $composer.changed(isLastPage) | $composer.changedInstance(scope) | (($dirty & 14) == 4 || ($dirty & 8) != 0 && $composer.changedInstance(repository)) | ($dirty & 112) == 32 | $composer.changed(pagerState);
         $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         $changed$iv$iv = 0;
         Object var316;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var316 = it$iv;
         } else {
            $i$f$Layout = 0;
            Object value$iv = OnboardingScreenKt::OnboardingScreen$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12;
            $composer.updateRememberedValue(value$iv);
            var316 = value$iv;
         }

         Function0 $this$dp$iv = (Function0)var316;
         $composer.endReplaceGroup();
         Function0 var317 = $this$dp$iv;
         Modifier var327 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         int $this$dp$iv = 52;
         int $i$f$getDp = 0;
         var327 = SizeKt.height-3ABfNKs(var327, Dp.constructor-impl((float)$this$dp$iv));
         $this$dp$iv = 14;
         $i$f$getDp = 0;
         ButtonKt.Button(var317, var327, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(com.medq.app.ui.theme.ColorKt.getNavyDark(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer, 48 | ButtonDefaults.$stable << 12, 12), (ButtonElevation)null, (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-1556409051, true, new Function3<RowScope, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-1556409051, $changed, -1, "com.medq.app.ui.screens.auth.OnboardingScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (OnboardingScreen.kt:287)");
                  }

                  String var10000 = isLastPage ? "Get Started" : "Next â†’";
                  TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                  FontWeight var5 = FontWeight.Companion.getSemiBold();
                  long var6 = TextUnitKt.getSp(16);
                  TextKt.Text--4IGK_g(var10000, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(var4, 0L, var6, var5, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null), $composer, 0, 0, 65534);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), $composer, 805306416, 484);
         Modifier var318 = (Modifier)Modifier.Companion;
         $this$dp$iv = 16;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var318, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var159 = $composer.endRestartGroup();
      if (var159 != null) {
         var159.updateScope(OnboardingScreenKt::OnboardingScreen$lambda$18);
      }

   }

   private static final int OnboardingScreen$lambda$1$lambda$0(List $slides) {
      return $slides.size();
   }

   private static final void OnboardingScreen$completeOnboarding(CoroutineScope scope, final MedQRepository $repository, final Function0<Unit> $onFinish) {
      BuildersKt.launch$default(scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DataStoreManager var10000 = $repository.getDataStore();
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.setOnboardingCompleted(true, var10002) == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            $onFinish.invoke();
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

   private static final Unit OnboardingScreen$lambda$17$lambda$16$lambda$9$lambda$4$lambda$3(DrawScope $this$Canvas) {
      Intrinsics.checkNotNullParameter($this$Canvas, "$this$Canvas");
      float w = Size.getWidth-impl($this$Canvas.getSize-NH-jbRc());
      float h = Size.getHeight-impl($this$Canvas.getSize-NH-jbRc());
      Path $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242 = AndroidPath_androidKt.Path();
      int var6 = 0;
      $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242.moveTo(0.0F, h);
      $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242.lineTo(0.0F, h * 0.45F);
      $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242.cubicTo(w * 0.25F, h * 0.05F, w * 0.7F, h * 0.85F, w, h * 0.2F);
      $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242.lineTo(w, h);
      $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242.close();
      DrawScope.drawPath-LG529CI$default($this$Canvas, $this$OnboardingScreen_u24lambda_u2417_u24lambda_u2416_u24lambda_u249_u24lambda_u244_u24lambda_u243_u24lambda_u242, Color.Companion.getWhite-0d7_KjU(), 0.0F, (DrawStyle)null, (ColorFilter)null, 0, 60, (Object)null);
      return Unit.INSTANCE;
   }

   private static final Unit OnboardingScreen$lambda$17$lambda$16$lambda$9$lambda$8$lambda$6$lambda$5(CoroutineScope $scope, MedQRepository $repository, Function0 $onFinish) {
      OnboardingScreen$completeOnboarding($scope, $repository, $onFinish);
      return Unit.INSTANCE;
   }

   private static final Unit OnboardingScreen$lambda$17$lambda$16$lambda$15$lambda$14$lambda$13$lambda$12(boolean $isLastPage, CoroutineScope $scope, MedQRepository $repository, Function0 $onFinish, final PagerState $pagerState) {
      if ($isLastPage) {
         OnboardingScreen$completeOnboarding($scope, $repository, $onFinish);
      } else {
         BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            int label;

            public final Object invokeSuspend(Object $result) {
               Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     PagerState var10000 = $pagerState;
                     int var10001 = $pagerState.getCurrentPage() + 1;
                     Continuation var10004 = (Continuation)this;
                     this.label = 1;
                     if (PagerState.animateScrollToPage$default(var10000, var10001, 0.0F, (AnimationSpec)null, var10004, 6, (Object)null) == var2) {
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

      return Unit.INSTANCE;
   }

   private static final Unit OnboardingScreen$lambda$18(MedQRepository $repository, Function0 $onFinish, int $$changed, Composer $composer, int $force) {
      OnboardingScreen($repository, $onFinish, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

