package com.medq.app.ui.screens.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.gestures.FlingBehavior;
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
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.PhoneKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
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
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotMutationPolicy;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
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
import com.medq.app.R.drawable;
import com.medq.app.data.local.DataStoreManager;
import com.medq.app.data.model.User;
import com.medq.app.data.model.UserRole;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.components.MedQButtonsKt;
import com.medq.app.ui.components.MedQTextFieldsKt;
import com.medq.app.ui.theme.ColorKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

V", "app_release", "name", "", "email", "phone", "password", "isError", "", "errorMessage"}
)
@SourceDebugExtension({"SMAP\nSignUpScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignUpScreen.kt\ncom/medq/app/ui/screens/auth/SignUpScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 6 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 11 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,170:1\n1225#2,6:171\n1225#2,6:177\n1225#2,6:183\n1225#2,6:189\n1225#2,6:195\n1225#2,6:201\n1225#2,3:212\n1228#2,3:218\n1225#2,6:301\n1225#2,6:308\n1225#2,6:315\n1225#2,6:322\n1225#2,6:329\n1225#2,6:371\n481#3:207\n480#3,4:208\n484#3,2:215\n488#3:221\n480#4:217\n149#5:222\n149#5:259\n149#5:292\n149#5:297\n149#5:298\n149#5:300\n149#5:307\n149#5:314\n149#5:321\n149#5:328\n149#5:335\n86#6:223\n83#6,6:224\n89#6:258\n93#6:384\n79#7,6:230\n86#7,4:245\n90#7,2:255\n79#7,6:263\n86#7,4:278\n90#7,2:288\n94#7:295\n79#7,6:342\n86#7,4:357\n90#7,2:367\n94#7:379\n94#7:383\n368#8,9:236\n377#8:257\n368#8,9:269\n377#8:290\n378#8,2:293\n368#8,9:348\n377#8:369\n378#8,2:377\n378#8,2:381\n4034#9,6:249\n4034#9,6:282\n4034#9,6:361\n99#10,3:260\n102#10:291\n106#10:296\n99#10:336\n97#10,5:337\n102#10:370\n106#10:380\n1#11:299\n81#12:385\n107#12,2:386\n81#12:388\n107#12,2:389\n81#12:391\n107#12,2:392\n81#12:394\n107#12,2:395\n81#12:397\n107#12,2:398\n81#12:400\n107#12,2:401\n*S KotlinDebug\n*F\n+ 1 SignUpScreen.kt\ncom/medq/app/ui/screens/auth/SignUpScreenKt\n*L\n39#1:171,6\n40#1:177,6\n41#1:183,6\n42#1:189,6\n43#1:195,6\n44#1:201,6\n45#1:212,3\n45#1:218,3\n98#1:301,6\n107#1:308,6\n116#1:315,6\n125#1:322,6\n136#1:329,6\n165#1:371,6\n45#1:207\n45#1:208,4\n45#1:215,2\n45#1:221\n45#1:217\n52#1:222\n54#1:259\n71#1:292\n75#1:297\n86#1:298\n94#1:300\n103#1:307\n112#1:314\n121#1:321\n132#1:328\n150#1:335\n47#1:223\n47#1:224,6\n47#1:258\n47#1:384\n47#1:230,6\n47#1:245,4\n47#1:255,2\n56#1:263,6\n56#1:278,4\n56#1:288,2\n56#1:295\n152#1:342,6\n152#1:357,4\n152#1:367,2\n152#1:379\n47#1:383\n47#1:236,9\n47#1:257\n56#1:269,9\n56#1:290\n56#1:293,2\n152#1:348,9\n152#1:369\n152#1:377,2\n47#1:381,2\n47#1:249,6\n56#1:282,6\n152#1:361,6\n56#1:260,3\n56#1:291\n56#1:296\n152#1:336\n152#1:337,5\n152#1:370\n152#1:380\n39#1:385\n39#1:386,2\n40#1:388\n40#1:389,2\n41#1:391\n41#1:392,2\n42#1:394\n42#1:395,2\n43#1:397\n43#1:398,2\n44#1:400\n44#1:401,2\n*E\n"})
public final class SignUpScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void SignUpScreen(@NotNull UserRole role, @NotNull MedQRepository repository, @NotNull Function0<Unit> onBack, @NotNull Function1<? super UserRole, Unit> onSignUpSuccess, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(role, "role");
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      Intrinsics.checkNotNullParameter(onSignUpSuccess, "onSignUpSuccess");
      $composer = $composer.startRestartGroup(-75377231);
      int $dirty = $changed;
      if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(role) ? 4 : 2);
      }

      if (($changed & 48) == 0) {
         $dirty |= (($changed & 64) == 0 ? $composer.changed(repository) : $composer.changedInstance(repository)) ? 32 : 16;
      }

      if (($changed & 384) == 0) {
         $dirty |= $composer.changedInstance(onBack) ? 256 : 128;
      }

      if (($changed & 3072) == 0) {
         $dirty |= $composer.changedInstance(onSignUpSuccess) ? 2048 : 1024;
      }

      if (($dirty & 1171) == 1170 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-75377231, $dirty, -1, "com.medq.app.ui.screens.auth.SignUpScreen (SignUpScreen.kt:37)");
         }

         $composer.startReplaceGroup(689726033);
         boolean var10 = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var13 = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var14 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState email$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         MutableState name$delegate = email$delegate;
         $composer.startReplaceGroup(689727601);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var114 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var15 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState phone$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         email$delegate = phone$delegate;
         $composer.startReplaceGroup(689729169);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var121 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var16 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState password$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         phone$delegate = password$delegate;
         $composer.startReplaceGroup(689730833);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var129 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var17 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState isError$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         password$delegate = isError$delegate;
         $composer.startReplaceGroup(689732468);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var135 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var18 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState errorMessage$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         isError$delegate = errorMessage$delegate;
         $composer.startReplaceGroup(689734353);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var139 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         errorMessage$delegate = $this$cache$iv;
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var22 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var23 = 0;
            int var24 = 0;
            EmptyCoroutineContext var93 = EmptyCoroutineContext.INSTANCE;
            CoroutineScope var94 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)var93, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var94);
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
         Modifier var251 = ScrollKt.verticalScroll$default(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), ColorKt.getBlueBackground(), (Shape)null, 2, (Object)null), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
         $i$f$cache = 24;
         $i$f$cache = 0;
         Modifier $this$dp$iv = PaddingKt.padding-3ABfNKs(var251, Dp.constructor-impl((float)$i$f$cache));
         byte composer$iv = 0;
         var139 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
         Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
         Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
         MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & composer$iv >> 3 | 112 & composer$iv >> 3);
         $i$f$cache = 112 & composer$iv << 3;
         int $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         var22 = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$iv);
         Function0 wrapper$iv = ComposeUiNode.Companion.getConstructor();
         int wrapper$iv = 6 | 896 & $i$f$cache << 6;
         int $i$f$ReusableComposeNode = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
         if (!($composer.getApplier() instanceof Applier)) {
            ComposablesKt.invalidApplier();
         }

         $composer.startReusableNode();
         if ($composer.getInserting()) {
            $composer.createNode(wrapper$iv);
         } else {
            $composer.useNode();
         }

         Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
         int var29 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var31 = 0;
         int var33 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), var22)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(var22);
            $this$Layout_u24lambda_u240$iv$iv.apply(var22, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int var34 = 14 & wrapper$iv >> 6;
         int var36 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
         int var37 = 6 | 112 & composer$iv >> 6;
         ColumnScope var252 = (ColumnScope)ColumnScopeInstance.INSTANCE;
         int var40 = 0;
         Modifier var253 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 12;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var253, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Modifier modifier$iv = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
         int $changed$iv = 438;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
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
         int var56 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         int var58 = 0;
         int var60 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         int $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         int var63 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         int $changed = 6 | 112 & $changed$iv >> 6;
         RowScope var254 = (RowScope)RowScopeInstance.INSTANCE;
         int var67 = 0;
         IconButtonKt.IconButton(onBack, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$SignUpScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 196608 | 14 & $dirty >> 6, 30);
         Painter var255 = PainterResources_androidKt.painterResource(drawable.ic_medq_logo, $composer, 0);
         Modifier var10002 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 36;
         int $i$f$getDp = 0;
         ImageKt.Image(var255, "MedQ Logo", SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 432, 120);
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.endNode();
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         ComposerKt.sourceInformationMarkerEnd($composer);
         Modifier var256 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var256, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         TextStyle $i$f$getDp = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineMedium();
         FontWeight it = FontWeight.Companion.getBold();
         long var70 = TextUnitKt.getSp(26);
         TextStyle $this$dp$iv = TextStyle.copy-p1EtxEg$default($i$f$getDp, 0L, var70, it, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
         long var72 = ColorKt.getSlate900();
         TextKt.Text--4IGK_g("Create Account", (Modifier)null, var72, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$iv, $composer, 6, 0, 65530);
         var256 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 4;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var256, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var258 = role.name().toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var258, "toLowerCase(...)");
         String $this$cache$iv = var258;
         if (((CharSequence)$this$cache$iv).length() > 0) {
            StringBuilder var259 = new StringBuilder();
            char invalid$iv = $this$cache$iv.charAt(0);
            StringBuilder var74 = var259;
            $changed$iv = 0;
            String var260 = String.valueOf(invalid$iv);
            Intrinsics.checkNotNull(var260, "null cannot be cast to non-null type java.lang.String");
            var260 = var260.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(var260, "toUpperCase(...)");
            StringBuilder var262 = var74.append((CharSequence)var260);
            $changed$iv = 1;
            String var10001 = $this$cache$iv.substring($changed$iv);
            Intrinsics.checkNotNullExpressionValue(var10001, "substring(...)");
            var258 = var262.append(var10001).toString();
         } else {
            var258 = $this$cache$iv;
         }

         String $this$dp$iv = "Join MedQ as a " + var258;
         TextStyle $i$f$getDp = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
         long var75 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g($this$dp$iv, (Modifier)null, var75, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $i$f$getDp, $composer, 0, 0, 65530);
         Modifier var264 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 28;
         int $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var264, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var265 = SignUpScreen$lambda$1(name$delegate);
         $composer.startReplaceGroup(253857135);
         boolean invalid$iv = false;
         $changed$iv = 0;
         Object it$iv = $composer.rememberedValue();
         int var204 = 0;
         Object var278;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var239 = var265;
            $changed$iv$iv = 0;
            Function1 var277 = SignUpScreenKt::SignUpScreen$lambda$33$lambda$21$lambda$20;
            var265 = var239;
            Object value$iv = var277;
            $composer.updateRememberedValue(value$iv);
            var278 = value$iv;
         } else {
            var278 = it$iv;
         }

         Function1 $this$dp$iv = (Function1)var278;
         $composer.endReplaceGroup();
         MedQTextFieldsKt.MedQTextField(var265, $this$dp$iv, (Modifier)null, (String)null, "Full Name", PersonKt.getPerson(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 24624, 0, 4044);
         Modifier var266 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 14;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var266, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var267 = SignUpScreen$lambda$4(email$delegate);
         $composer.startReplaceGroup(253865360);
         invalid$iv = false;
         $changed$iv = 0;
         it$iv = $composer.rememberedValue();
         var204 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var240 = var267;
            $changed$iv$iv = 0;
            Function1 var279 = SignUpScreenKt::SignUpScreen$lambda$33$lambda$23$lambda$22;
            var267 = var240;
            Object value$iv = var279;
            $composer.updateRememberedValue(value$iv);
            var278 = value$iv;
         } else {
            var278 = it$iv;
         }

         Function1 $this$dp$iv = (Function1)var278;
         $composer.endReplaceGroup();
         MedQTextFieldsKt.MedQTextField(var267, $this$dp$iv, (Modifier)null, (String)null, "Email address", EmailKt.getEmail(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 24624, 0, 4044);
         Modifier var268 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 14;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var268, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var269 = SignUpScreen$lambda$7(phone$delegate);
         $composer.startReplaceGroup(253873712);
         invalid$iv = false;
         $changed$iv = 0;
         it$iv = $composer.rememberedValue();
         var204 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var241 = var269;
            $changed$iv$iv = 0;
            Function1 var281 = SignUpScreenKt::SignUpScreen$lambda$33$lambda$25$lambda$24;
            var269 = var241;
            Object value$iv = var281;
            $composer.updateRememberedValue(value$iv);
            var278 = value$iv;
         } else {
            var278 = it$iv;
         }

         Function1 var162 = (Function1)var278;
         $composer.endReplaceGroup();
         MedQTextFieldsKt.MedQTextField(var269, var162, (Modifier)null, (String)null, "Phone number", PhoneKt.getPhone(Filled.INSTANCE), (Function2)null, (KeyboardOptions)null, (KeyboardActions)null, false, false, (String)null, $composer, 24624, 0, 4044);
         Modifier var270 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 14;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var270, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var271 = SignUpScreen$lambda$10(password$delegate);
         $composer.startReplaceGroup(253882387);
         invalid$iv = false;
         $changed$iv = 0;
         it$iv = $composer.rememberedValue();
         var204 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            String var242 = var271;
            $changed$iv$iv = 0;
            Function1 var283 = SignUpScreenKt::SignUpScreen$lambda$33$lambda$27$lambda$26;
            var271 = var242;
            Object value$iv = var283;
            $composer.updateRememberedValue(value$iv);
            var278 = value$iv;
         } else {
            var278 = it$iv;
         }

         Function1 var164 = (Function1)var278;
         $composer.endReplaceGroup();
         MedQTextFieldsKt.MedQPasswordTextField(var271, var164, (Modifier)null, (String)null, "Create password", LockKt.getLock(Filled.INSTANCE), SignUpScreen$lambda$13(isError$delegate), SignUpScreen$lambda$16(errorMessage$delegate), $composer, 24624, 12);
         Modifier var272 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 28;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var272, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         String var273 = "Create Account";
         $composer.startReplaceGroup(253893913);
         invalid$iv = $composer.changedInstance(scope) | (($dirty & 112) == 32 || ($dirty & 64) != 0 && $composer.changedInstance(repository)) | ($dirty & 14) == 4 | ($dirty & 7168) == 2048;
         $changed$iv = 0;
         it$iv = $composer.rememberedValue();
         var204 = 0;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var278 = it$iv;
         } else {
            String var243 = "Create Account";
            $changed$iv$iv = 0;
            Function0 var285 = SignUpScreenKt::SignUpScreen$lambda$33$lambda$29$lambda$28;
            var273 = var243;
            Object value$iv = var285;
            $composer.updateRememberedValue(value$iv);
            var278 = value$iv;
         }

         Function0 var166 = (Function0)var278;
         $composer.endReplaceGroup();
         MedQButtonsKt.MedQPrimaryButton-SxpAMN0(var273, var166, (Modifier)null, false, false, (ImageVector)null, 0L, 0L, $composer, 6, 252);
         Modifier var274 = (Modifier)Modifier.Companion;
         int $this$dp$iv = 24;
         $i$f$getDp = 0;
         SpacerKt.Spacer(SizeKt.height-3ABfNKs(var274, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
         Modifier var168 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
         Arrangement.Horizontal $this$cache$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
         $changed$iv = 54;
         int $i$f$Row = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
         Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
         MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy($this$cache$iv, verticalAlignment$iv, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
         $changed$iv$iv = 112 & $changed$iv << 3;
         $i$f$Layout = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
         compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
         localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
         materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var168);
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
         var56 = 0;
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
         block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
         var58 = 0;
         var60 = 0;
         if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
            $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
            $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
         }

         Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
         $changed$iv = 14 & $changed$iv$iv$iv >> 6;
         var63 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
         $changed = 6 | 112 & $changed$iv >> 6;
         RowScope var275 = (RowScope)RowScopeInstance.INSTANCE;
         var67 = 0;
         TextStyle var237 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
         long var77 = ColorKt.getSlate500();
         TextKt.Text--4IGK_g("Already have an account? ", (Modifier)null, var77, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var237, $composer, 6, 0, 65530);
         var237 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall(), 0L, 0L, FontWeight.Companion.getBold(), (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777211, (Object)null);
         var77 = ColorKt.getBlueAccent();
         Modifier var276 = (Modifier)Modifier.Companion;
         boolean var287 = false;
         Object var288 = null;
         Object var10003 = null;
         $composer.startReplaceGroup(1191794556);
         boolean invalid$iv = ($dirty & 896) == 256;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var83 = 0;
         Object var10004;
         if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
            var10004 = it$iv;
         } else {
            Object var84 = null;
            Object var85 = null;
            boolean var86 = false;
            Modifier var87 = var276;
            int var88 = 0;
            Function0 value$iv = SignUpScreenKt::SignUpScreen$lambda$33$lambda$32$lambda$31$lambda$30;
            var276 = var87;
            var287 = var86;
            var288 = var85;
            var10003 = var84;
            $composer.updateRememberedValue(value$iv);
            var10004 = value$iv;
         }

         Function0 var91 = (Function0)var10004;
         $composer.endReplaceGroup();
         Modifier var92 = ClickableKt.clickable-XHw0xAI$default(var276, var287, (String)var288, (Role)var10003, var91, 7, (Object)null);
         TextKt.Text--4IGK_g("Sign In", var92, var77, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var237, $composer, 6, 0, 65528);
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

      ScopeUpdateScope var96 = $composer.endRestartGroup();
      if (var96 != null) {
         var96.updateScope(SignUpScreenKt::SignUpScreen$lambda$34);
      }

   }

   private static final String SignUpScreen$lambda$1(MutableState<String> $name$delegate) {
      State $this$getValue$iv = (State)$name$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void SignUpScreen$lambda$2(MutableState<String> $name$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $name$delegate.setValue(var1);
   }

   private static final String SignUpScreen$lambda$4(MutableState<String> $email$delegate) {
      State $this$getValue$iv = (State)$email$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void SignUpScreen$lambda$5(MutableState<String> $email$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $email$delegate.setValue(var1);
   }

   private static final String SignUpScreen$lambda$7(MutableState<String> $phone$delegate) {
      State $this$getValue$iv = (State)$phone$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void SignUpScreen$lambda$8(MutableState<String> $phone$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $phone$delegate.setValue(var1);
   }

   private static final String SignUpScreen$lambda$10(MutableState<String> $password$delegate) {
      State $this$getValue$iv = (State)$password$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void SignUpScreen$lambda$11(MutableState<String> $password$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $password$delegate.setValue(var1);
   }

   private static final boolean SignUpScreen$lambda$13(MutableState<Boolean> $isError$delegate) {
      State $this$getValue$iv = (State)$isError$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void SignUpScreen$lambda$14(MutableState<Boolean> $isError$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isError$delegate.setValue(value$iv);
   }

   private static final String SignUpScreen$lambda$16(MutableState<String> $errorMessage$delegate) {
      State $this$getValue$iv = (State)$errorMessage$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void SignUpScreen$lambda$17(MutableState<String> $errorMessage$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $errorMessage$delegate.setValue(var1);
   }

   private static final Unit SignUpScreen$lambda$33$lambda$21$lambda$20(MutableState $name$delegate, MutableState $isError$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      SignUpScreen$lambda$2($name$delegate, it);
      SignUpScreen$lambda$14($isError$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit SignUpScreen$lambda$33$lambda$23$lambda$22(MutableState $email$delegate, MutableState $isError$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      SignUpScreen$lambda$5($email$delegate, it);
      SignUpScreen$lambda$14($isError$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit SignUpScreen$lambda$33$lambda$25$lambda$24(MutableState $phone$delegate, MutableState $isError$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      SignUpScreen$lambda$8($phone$delegate, it);
      SignUpScreen$lambda$14($isError$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit SignUpScreen$lambda$33$lambda$27$lambda$26(MutableState $password$delegate, MutableState $isError$delegate, String it) {
      Intrinsics.checkNotNullParameter(it, "it");
      SignUpScreen$lambda$11($password$delegate, it);
      SignUpScreen$lambda$14($isError$delegate, false);
      return Unit.INSTANCE;
   }

   private static final Unit SignUpScreen$lambda$33$lambda$29$lambda$28(CoroutineScope $scope, final MutableState $name$delegate, final MutableState $email$delegate, final MutableState $phone$delegate, MutableState $isError$delegate, MutableState $errorMessage$delegate, final MedQRepository $repository, final UserRole $role, final Function1 $onSignUpSuccess) {
      if (!StringsKt.isBlank((CharSequence)SignUpScreen$lambda$1($name$delegate)) && !StringsKt.isBlank((CharSequence)SignUpScreen$lambda$4($email$delegate)) && !StringsKt.isBlank((CharSequence)SignUpScreen$lambda$7($phone$delegate))) {
         BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
            Object L$0;
            int label;

            public final Object invokeSuspend(Object $result) {
               User user;
               label17: {
                  Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  Object var10000;
                  switch (this.label) {
                     case 0:
                        ResultKt.throwOnFailure($result);
                        var10000 = $repository;
                        String var10001 = SignUpScreenKt.SignUpScreen$lambda$1($name$delegate);
                        String var10002 = SignUpScreenKt.SignUpScreen$lambda$4($email$delegate);
                        String var10003 = SignUpScreenKt.SignUpScreen$lambda$7($phone$delegate);
                        UserRole var10004 = $role;
                        Continuation var10005 = (Continuation)this;
                        this.label = 1;
                        var10000 = (MedQRepository)var10000.registerUser(var10001, var10002, var10003, var10004, var10005);
                        if (var10000 == var3) {
                           return var3;
                        }
                        break;
                     case 1:
                        ResultKt.throwOnFailure($result);
                        var10000 = (MedQRepository)$result;
                        break;
                     case 2:
                        user = (User)this.L$0;
                        ResultKt.throwOnFailure($result);
                        break label17;
                     default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  user = (User)var10000;
                  DataStoreManager var5 = $repository.getDataStore();
                  String var6 = user.getId();
                  String var7 = user.getRole().name();
                  Continuation var8 = (Continuation)this;
                  this.L$0 = user;
                  this.label = 2;
                  if (var5.saveUserSession(var6, var7, var8) == var3) {
                     return var3;
                  }
               }

               $onSignUpSuccess.invoke(user.getRole());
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
      } else {
         SignUpScreen$lambda$14($isError$delegate, true);
         SignUpScreen$lambda$17($errorMessage$delegate, "Please fill in all required fields");
         return Unit.INSTANCE;
      }
   }

   private static final Unit SignUpScreen$lambda$33$lambda$32$lambda$31$lambda$30(Function0 $onBack) {
      $onBack.invoke();
      return Unit.INSTANCE;
   }

   private static final Unit SignUpScreen$lambda$34(UserRole $role, MedQRepository $repository, Function0 $onBack, Function1 $onSignUpSuccess, int $$changed, Composer $composer, int $force) {
      SignUpScreen($role, $repository, $onBack, $onSignUpSuccess, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }
}

