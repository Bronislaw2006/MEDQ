package com.medq.app.ui.screens.auth;

import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.BorderStrokeKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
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
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsets;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActionScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.material.icons.Icons.Filled;
import androidx.compose.material.icons.filled.EmailKt;
import androidx.compose.material.icons.filled.LockKt;
import androidx.compose.material.icons.filled.PersonKt;
import androidx.compose.material.icons.filled.VisibilityKt;
import androidx.compose.material.icons.filled.VisibilityOffKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.CheckboxDefaults;
import androidx.compose.material3.CheckboxKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonColors;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ScaffoldKt;
import androidx.compose.material3.SnackbarDuration;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextFieldDefaults;
import androidx.compose.material3.TextFieldKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.Composable;
import androidx.compose.runtime.ComposableTarget;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocal;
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
import androidx.compose.ui.focus.FocusManager;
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
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.semantics.Role;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.ImeAction;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.PlatformImeOptions;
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
import com.medq.app.R.drawable;
import com.medq.app.data.local.DataStoreManager;
import com.medq.app.data.model.User;
import com.medq.app.data.model.UserRole;
import com.medq.app.data.repository.MedQRepository;
import com.medq.app.ui.theme.ColorKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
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

V", "RoleSegmentTab", "title", "", "vectorIcon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "drawableIconRes", "", "isSelected", "", "onClick", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/Integer;ZLkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app_release", "selectedRole", "emailOrPhone", "password", "isPasswordVisible", "rememberMe", "isError", "errorMessage", "isLoading"}
)
@SourceDebugExtension({"SMAP\nLoginScreen.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LoginScreen.kt\ncom/medq/app/ui/screens/auth/LoginScreenKt\n+ 2 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 3 Effects.kt\nandroidx/compose/runtime/EffectsKt\n+ 4 Effects.kt\nandroidx/compose/runtime/EffectsKt$rememberCoroutineScope$1\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 7 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,634:1\n1225#2,6:635\n1225#2,6:641\n1225#2,6:647\n1225#2,6:653\n1225#2,6:659\n1225#2,6:665\n1225#2,6:671\n1225#2,6:677\n1225#2,3:688\n1228#2,3:694\n1225#2,6:698\n481#3:683\n480#3,4:684\n484#3,2:691\n488#3:697\n480#4:693\n77#5:704\n149#6:705\n149#6:706\n81#7:707\n107#7,2:708\n81#7:710\n107#7,2:711\n81#7:713\n107#7,2:714\n81#7:716\n107#7,2:717\n81#7:719\n107#7,2:720\n81#7:722\n107#7,2:723\n81#7:725\n107#7,2:726\n81#7:728\n107#7,2:729\n*S KotlinDebug\n*F\n+ 1 LoginScreen.kt\ncom/medq/app/ui/screens/auth/LoginScreenKt\n*L\n59#1:635,6\n67#1:641,6\n68#1:647,6\n69#1:653,6\n70#1:659,6\n71#1:665,6\n72#1:671,6\n73#1:677,6\n75#1:688,3\n75#1:694,3\n76#1:698,6\n75#1:683\n75#1:684,4\n75#1:691,2\n75#1:697\n75#1:693\n77#1:704\n596#1:705\n597#1:706\n59#1:707\n59#1:708,2\n67#1:710\n67#1:711,2\n68#1:713\n68#1:714,2\n69#1:716\n69#1:717,2\n70#1:719\n70#1:720,2\n71#1:722\n71#1:723,2\n72#1:725\n72#1:726,2\n73#1:728\n73#1:729,2\n*E\n"})
public final class LoginScreenKt {
   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   public static final void LoginScreen(@NotNull UserRole role, @NotNull final MedQRepository repository, @NotNull final Function0<Unit> onBack, @NotNull final Function0<Unit> onForgotPassword, @NotNull final Function0<Unit> onSignUp, @NotNull final Function1<? super UserRole, Unit> onLoginSuccess, @Nullable Composer $composer, int $changed) {
      Intrinsics.checkNotNullParameter(role, "role");
      Intrinsics.checkNotNullParameter(repository, "repository");
      Intrinsics.checkNotNullParameter(onBack, "onBack");
      Intrinsics.checkNotNullParameter(onForgotPassword, "onForgotPassword");
      Intrinsics.checkNotNullParameter(onSignUp, "onSignUp");
      Intrinsics.checkNotNullParameter(onLoginSuccess, "onLoginSuccess");
      $composer = $composer.startRestartGroup(-1397019311);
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
         $dirty |= $composer.changedInstance(onForgotPassword) ? 2048 : 1024;
      }

      if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onSignUp) ? 16384 : 8192;
      }

      if (($changed & 196608) == 0) {
         $dirty |= $composer.changedInstance(onLoginSuccess) ? 131072 : 65536;
      }

      if (($dirty & 74899) == 74898 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1397019311, $dirty, -1, "com.medq.app.ui.screens.auth.LoginScreen (LoginScreen.kt:57)");
         }

         $composer.startReplaceGroup(-106289816);
         boolean password$delegate = false;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int isError$delegate = 0;
         Object var10000;
         if (it$iv == Composer.Companion.getEmpty()) {
            int errorMessage$delegate = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(role, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState selectedRole$delegate = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106280927);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var43 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var48 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(LoginScreen$getDefaultEmail(LoginScreen$lambda$1(selectedRole$delegate)), (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106278419);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var49 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var54 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("medq123", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106276247);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var56 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var19 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106274424);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var62 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var20 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(true, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106272727);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var70 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var21 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106270842);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var76 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var22 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default("", (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $composer.startReplaceGroup(-106269143);
         $i$f$cache = 0;
         int $i$f$cache = 0;
         Object it$iv = $composer.rememberedValue();
         int var81 = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var23 = 0;
            Object value$iv = SnapshotStateKt.mutableStateOf$default(false, (SnapshotMutationPolicy)null, 2, (Object)null);
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         final MutableState $this$cache$iv = (MutableState)var10000;
         $composer.endReplaceGroup();
         $i$f$cache = 0;
         $i$f$cache = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 773894976, "CC(rememberCoroutineScope)482@20332L144:Effects.kt#9igjgp");
         ComposerKt.sourceInformationMarkerStart($composer, -954367824, "CC(remember):Effects.kt#9igjgp");
         boolean invalid$iv$iv = false;
         int $i$f$cache = 0;
         Object it$iv$iv = $composer.rememberedValue();
         int var26 = 0;
         if (it$iv$iv == Composer.Companion.getEmpty()) {
            int var27 = 0;
            int var28 = 0;
            CoroutineScope var31 = EffectsKt.createCompositionCoroutineScope((CoroutineContext)EmptyCoroutineContext.INSTANCE, $composer);
            Object value$iv$iv = new CompositionScopedCoroutineScopeCanceller(var31);
            $composer.updateRememberedValue(value$iv$iv);
            var10000 = value$iv$iv;
         } else {
            var10000 = it$iv$iv;
         }

         CompositionScopedCoroutineScopeCanceller wrapper$iv = (CompositionScopedCoroutineScopeCanceller)var10000;
         ComposerKt.sourceInformationMarkerEnd($composer);
         final CoroutineScope wrapper$iv = wrapper$iv.getCoroutineScope();
         ComposerKt.sourceInformationMarkerEnd($composer);
         $composer.startReplaceGroup(-106265785);
         int $changed$iv = 0;
         var81 = 0;
         Object it$iv = $composer.rememberedValue();
         $i$f$cache = 0;
         if (it$iv == Composer.Companion.getEmpty()) {
            int var89 = 0;
            Object value$iv = new SnackbarHostState();
            $composer.updateRememberedValue(value$iv);
            var10000 = value$iv;
         } else {
            var10000 = it$iv;
         }

         SnackbarHostState focusManager = (SnackbarHostState)var10000;
         $composer.endReplaceGroup();
         final SnackbarHostState snackbarHostState = focusManager;
         CompositionLocal $this$cache$iv = (CompositionLocal)CompositionLocalsKt.getLocalFocusManager();
         $changed$iv = 0;
         var81 = 0;
         ComposerKt.sourceInformationMarkerStart($composer, 2023513938, "CC:CompositionLocal.kt#9igjgp");
         it$iv = $composer.consume($this$cache$iv);
         ComposerKt.sourceInformationMarkerEnd($composer);
         final FocusManager focusManager = (FocusManager)it$iv;
         ScaffoldKt.Scaffold-TvnljyQ((Modifier)null, (Function2)null, (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-2030766057, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-2030766057, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous> (LoginScreen.kt:79)");
                  }

                  SnackbarHostKt.SnackbarHost(snackbarHostState, (Modifier)null, (Function3)null, $composer, 6, 6);
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventEnd();
                  }
               }

            }
         }, $composer, 54), (Function2)null, 0, Color.Companion.getTransparent-0d7_KjU(), 0L, (WindowInsets)null, (Function3)ComposableLambdaKt.rememberComposableLambda(-1614323232, true, new Function3<PaddingValues, Composer, Integer, Unit>() {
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
                     ComposerKt.traceEventStart(-1614323232, $dirty, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous> (LoginScreen.kt:82)");
                  }

                  Modifier modifier$iv = BackgroundKt.background-bw27NRU$default(PaddingKt.padding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), paddingValues), ColorKt.getBlueBackground(), (Shape)null, 2, (Object)null);
                  CoroutineScope var8 = wrapper$iv;
                  MedQRepository var9 = repository;
                  Function1 var10 = onLoginSuccess;
                  Function0 var11 = onBack;
                  final MutableState var12 = selectedRole$delegate;
                  final MutableState var13 = $this$cache$iv;
                  final MutableState var14 = $this$cache$iv;
                  MutableState var15 = $this$cache$iv;
                  final FocusManager var16 = focusManager;
                  final MutableState var17 = $this$cache$iv;
                  final MutableState var18 = $this$cache$iv;
                  Function0 var19 = onForgotPassword;
                  MutableState var20 = $this$cache$iv;
                  final MutableState var21 = $this$cache$iv;
                  SnackbarHostState var22 = snackbarHostState;
                  Function0 var23 = onSignUp;
                  int $changed$iv = 0;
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
                  int var36 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var38 = 0;
                  int var40 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var41 = 14 & $changed$iv$iv$iv >> 6;
                  int var43 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -2146769399, "C73@3429L9:Box.kt#2w3rfo");
                  int var44 = 6 | 112 & $changed$iv >> 6;
                  BoxScope var10000 = (BoxScope)BoxScopeInstance.INSTANCE;
                  int var47 = 0;
                  ImageKt.Image(PainterResources_androidKt.painterResource(drawable.bg_login, $composer, 0), (String)null, SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), (Alignment)null, ContentScale.Companion.getCrop(), 0.0F, (ColorFilter)null, $composer, 25008, 104);
                  BoxKt.Box(BackgroundKt.background-bw27NRU$default(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null), Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.5F, 0.0F, 0.0F, 0.0F, 14, (Object)null), (Shape)null, 2, (Object)null), $composer, 6);
                  Modifier var445 = ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null))), ScrollKt.rememberScrollState(0, $composer, 0, 1), false, (FlingBehavior)null, false, 14, (Object)null);
                  int $this$dp$iv = 24;
                  int $i$f$getDp = 0;
                  float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  Modifier modifier$ivx = PaddingKt.padding-VpY3zN4(var445, var10001, Dp.constructor-impl((float)$this$dp$iv));
                  byte $changed$ivxx = 0;
                  int $i$f$Column = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -483455358, "CC(Column)P(2,3,1)86@4330L61,87@4396L133:Column.kt#2w3rfo");
                  Arrangement.Vertical verticalArrangement$iv = Arrangement.INSTANCE.getTop();
                  Alignment.Horizontal horizontalAlignment$iv = Alignment.Companion.getStart();
                  MeasurePolicy measurePolicy$iv = ColumnKt.columnMeasurePolicy(verticalArrangement$iv, horizontalAlignment$iv, $composer, 14 & $changed$ivxx >> 3 | 112 & $changed$ivxx >> 3);
                  int $changed$iv$ivxx = 112 & $changed$ivxx << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivx);
                  Function0 factory$iv$iv$ivx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivx = 6 | 896 & $changed$iv$ivxx << 6;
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
                  int var63 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var65 = 0;
                  int var67 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var68x = 14 & $changed$iv$iv$ivx >> 6;
                  int var70 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -384784025, "C88@4444L9:Column.kt#2w3rfo");
                  int var71 = 6 | 112 & $changed$ivxx >> 6;
                  ColumnScope var446 = (ColumnScope)ColumnScopeInstance.INSTANCE;
                  int var74 = 0;
                  Modifier var447 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 4;
                  int $i$f$getDp = 0;
                  Modifier modifier$ivxx = PaddingKt.padding-qDBjuR0$default(var447, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 13, (Object)null);
                  Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  int $i$f$getDp = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, verticalAlignment$iv, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  int $i$f$getDp = 112 & $i$f$getDp << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, modifier$ivxx);
                  Function0 factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDp << 6;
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
                  int var90 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var92 = 0;
                  int var94 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  int var97 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int $changedxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  RowScope var448 = (RowScope)RowScopeInstance.INSTANCE;
                  int var101 = 0;
                  Modifier var479 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 36;
                  int $i$f$getDp = 0;
                  IconButtonKt.IconButton(var11, SizeKt.size-3ABfNKs(var479, Dp.constructor-impl((float)$this$dp$iv)), false, (IconButtonColors)null, (MutableInteractionSource)null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda-1$app_release(), $composer, 196656, 28);
                  Painter var449 = PainterResources_androidKt.painterResource(drawable.ic_medq_logo, $composer, 0);
                  Modifier var10002 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 32;
                  $i$f$getDp = 0;
                  ImageKt.Image(var449, "MedQ Logo", SizeKt.size-3ABfNKs(var10002, Dp.constructor-impl((float)$this$dp$iv)), (Alignment)null, (ContentScale)null, 0.0F, (ColorFilter)null, $composer, 432, 120);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var450 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var450, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle $i$f$getDpxxxxxxxxxxxxx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getHeadlineMedium();
                  FontWeight $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = FontWeight.Companion.getBold();
                  long var104 = TextUnitKt.getSp(24);
                  TextStyle $this$dp$ivxxxxxxxxxxxx = TextStyle.copy-p1EtxEg$default($i$f$getDpxxxxxxxxxxxxx, 0L, var104, $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var106 = ColorKt.getSlate900();
                  TextKt.Text--4IGK_g("Welcome Back", (Modifier)null, var106, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxxxxxxxxxxxx, $composer, 6, 0, 65530);
                  var450 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 4;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var450, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle $this$dp$ivxxxxxxxxxxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(14), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  var106 = ColorKt.getSlate500();
                  TextKt.Text--4IGK_g("Login to continue", (Modifier)null, var106, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxxxxxxxxxxxxxx, $composer, 6, 0, 65530);
                  var450 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var450, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxxxxxxxxxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  RoundedCornerShape $i$f$getDpxxxxxxxxxxxxxxxx = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var108 = Color.copy-wmQWz5c$default(Color.Companion.getWhite-0d7_KjU(), 0.9F, 0.0F, 0.0F, 0.0F, 14, (Object)null);
                  int $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  BorderStroke $i$f$Rowxx = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
                  $i$f$getDp = 1;
                  $i$f$Layout = 0;
                  float $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Dp.constructor-impl((float)$i$f$getDp);
                  SurfaceKt.Surface-T9BRK9s($this$dp$ivxxxxxxxxxxxxxxxx, (Shape)$i$f$getDpxxxxxxxxxxxxxxxx, var108, 0L, 0.0F, $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, $i$f$Rowxx, (Function2)ComposableLambdaKt.rememberComposableLambda(-684334167, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-684334167, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:169)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 4;
                           int $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                           $i$f$getDp = 4;
                           int $i$f$getDp = 0;
                           Arrangement.Horizontal horizontalArrangement$iv = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                           MutableState var6 = var12;
                           MutableState var7 = var13;
                           int $changed$iv = 54;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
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
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var28 = 6 | 112 & $changed$iv >> 6;
                           RowScope $this$invoke_u24lambda_u246 = (RowScope)RowScopeInstance.INSTANCE;
                           int var31 = 0;
                           String var71 = "Patient";
                           ImageVector var10001 = PersonKt.getPerson(Filled.INSTANCE);
                           Object var10002 = null;
                           boolean var10003 = LoginScreenKt.LoginScreen$lambda$1(var6) == UserRole.PATIENT;
                           $composer.startReplaceGroup(-116168558);
                           boolean invalid$ivxx = false;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var36 = 0;
                           Object var10004;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              boolean var37 = var10003;
                              Object var38 = null;
                              ImageVector var39 = var10001;
                              String var40 = "Patient";
                              int var41 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$6$lambda$1$lambda$0;
                              var71 = var40;
                              var10001 = var39;
                              var10002 = var38;
                              var10003 = var37;
                              $composer.updateRememberedValue(value$iv);
                              var10004 = value$iv;
                           } else {
                              var10004 = it$iv;
                           }

                           Function0 var44 = (Function0)var10004;
                           $composer.endReplaceGroup();
                           LoginScreenKt.RoleSegmentTab(var71, var10001, (Integer)var10002, var10003, var44, RowScope.weight$default($this$invoke_u24lambda_u246, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 24582, 4);
                           var71 = "Hospital";
                           Object var74 = null;
                           Integer var76 = drawable.ic_hospital_role;
                           var10003 = LoginScreenKt.LoginScreen$lambda$1(var6) == UserRole.HOSPITAL;
                           $composer.startReplaceGroup(-116149964);
                           invalid$ivxx = false;
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var36 = 0;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              boolean var57 = var10003;
                              Integer var59 = var76;
                              Object var61 = null;
                              String var63 = "Hospital";
                              int var65 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$6$lambda$3$lambda$2;
                              var71 = var63;
                              var74 = var61;
                              var76 = var59;
                              var10003 = var57;
                              $composer.updateRememberedValue(value$iv);
                              var10004 = value$iv;
                           } else {
                              var10004 = it$iv;
                           }

                           var44 = (Function0)var10004;
                           $composer.endReplaceGroup();
                           LoginScreenKt.RoleSegmentTab(var71, (ImageVector)var74, var76, var10003, var44, RowScope.weight$default($this$invoke_u24lambda_u246, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 24582, 2);
                           var71 = "Admin";
                           var74 = null;
                           var76 = drawable.ic_admin_role;
                           var10003 = LoginScreenKt.LoginScreen$lambda$1(var6) == UserRole.ADMIN;
                           $composer.startReplaceGroup(-116131698);
                           invalid$ivxx = false;
                           $i$f$cache = 0;
                           it$iv = $composer.rememberedValue();
                           var36 = 0;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              boolean var58 = var10003;
                              Integer var60 = var76;
                              Object var62 = null;
                              String var64 = "Admin";
                              int var66 = 0;
                              Function0 value$iv = <undefinedtype>::invoke$lambda$6$lambda$5$lambda$4;
                              var71 = var64;
                              var74 = var62;
                              var76 = var60;
                              var10003 = var58;
                              $composer.updateRememberedValue(value$iv);
                              var10004 = value$iv;
                           } else {
                              var10004 = it$iv;
                           }

                           var44 = (Function0)var10004;
                           $composer.endReplaceGroup();
                           LoginScreenKt.RoleSegmentTab(var71, (ImageVector)var74, var76, var10003, var44, RowScope.weight$default($this$invoke_u24lambda_u246, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), $composer, 24582, 2);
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

                     private static final Unit invoke$lambda$6$lambda$1$lambda$0(MutableState $selectedRole$delegate, MutableState $emailOrPhone$delegate) {
                        LoginScreenKt.LoginScreen$lambda$2($selectedRole$delegate, UserRole.PATIENT);
                        LoginScreenKt.LoginScreen$lambda$5($emailOrPhone$delegate, LoginScreenKt.LoginScreen$getDefaultEmail(UserRole.PATIENT));
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$6$lambda$3$lambda$2(MutableState $selectedRole$delegate, MutableState $emailOrPhone$delegate) {
                        LoginScreenKt.LoginScreen$lambda$2($selectedRole$delegate, UserRole.HOSPITAL);
                        LoginScreenKt.LoginScreen$lambda$5($emailOrPhone$delegate, LoginScreenKt.LoginScreen$getDefaultEmail(UserRole.HOSPITAL));
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$6$lambda$5$lambda$4(MutableState $selectedRole$delegate, MutableState $emailOrPhone$delegate) {
                        LoginScreenKt.LoginScreen$lambda$2($selectedRole$delegate, UserRole.ADMIN);
                        LoginScreenKt.LoginScreen$lambda$5($emailOrPhone$delegate, LoginScreenKt.LoginScreen$getDefaultEmail(UserRole.ADMIN));
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12779910, 24);
                  var450 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 20;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var450, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxxxxxxxxxxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  RoundedCornerShape horizontalArrangement$ivx = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  var108 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  $i$f$Rowxx = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), LoginScreenKt.LoginScreen$lambda$16(var14) ? ColorKt.getDangerRed() : ColorKt.getSlate200());
                  $i$f$getDp = 1;
                  $i$f$Layout = 0;
                  float $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Dp.constructor-impl((float)$i$f$getDp);
                  SurfaceKt.Surface-T9BRK9s($this$dp$ivxxxxxxxxxxxxxxxxx, (Shape)horizontalArrangement$ivx, var108, 0L, 0.0F, $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, $i$f$Rowxx, (Function2)ComposableLambdaKt.rememberComposableLambda(-784622702, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(-784622702, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:223)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 14;
                           int $i$f$getDp = 0;
                           float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                           $this$dp$iv = 4;
                           $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           MutableState var6 = var13;
                           MutableState var7 = var14;
                           int $changed$iv = 390;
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
                           ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                           int var28 = 6 | 112 & $changed$iv >> 6;
                           RowScope var56 = (RowScope)RowScopeInstance.INSTANCE;
                           int var31 = 0;
                           ImageVector var32 = EmailKt.getEmail(Filled.INSTANCE);
                           long var33 = ColorKt.getSlate400();
                           Modifier var57 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 20;
                           int $i$f$getDp = 0;
                           Modifier var37 = SizeKt.size-3ABfNKs(var57, Dp.constructor-impl((float)$this$dp$iv));
                           IconKt.Icon-ww6aTOc(var32, "Email", var37, var33, $composer, 432, 0);
                           var57 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 10;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var57, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           String var52 = LoginScreenKt.LoginScreen$lambda$4(var6);
                           TextFieldColors var55 = TextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, (TextSelectionColors)null, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 1794048, 432, 0, 0, 3072, 2147477391, 4095);
                           KeyboardOptions var39 = new KeyboardOptions(0, (Boolean)null, KeyboardType.Companion.getEmail-PjHm6EE(), ImeAction.Companion.getNext-eUduSuo(), (PlatformImeOptions)null, (Boolean)null, (LocaleList)null, 115, (DefaultConstructorMarker)null);
                           var37 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           String var59 = var52;
                           $composer.startReplaceGroup(-116084349);
                           boolean var40 = false;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var43 = 0;
                           Object var61;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var45 = 0;
                              Function1 var60 = <undefinedtype>::invoke$lambda$2$lambda$1$lambda$0;
                              var59 = var52;
                              Object value$iv = var60;
                              $composer.updateRememberedValue(value$iv);
                              var61 = value$iv;
                           } else {
                              var61 = it$iv;
                           }

                           Function1 var53 = (Function1)var61;
                           $composer.endReplaceGroup();
                           TextFieldKt.TextField(var59, var53, var37, false, false, (TextStyle)null, (Function2)null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda-2$app_release(), (Function2)null, (Function2)null, (Function2)null, (Function2)null, (Function2)null, false, (VisualTransformation)null, var39, (KeyboardActions)null, true, 0, 0, (MutableInteractionSource)null, (Shape)null, var55, $composer, 12583344, 12779520, 0, 4030328);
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

                     private static final Unit invoke$lambda$2$lambda$1$lambda$0(MutableState $emailOrPhone$delegate, MutableState $isError$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        LoginScreenKt.LoginScreen$lambda$5($emailOrPhone$delegate, it);
                        LoginScreenKt.LoginScreen$lambda$17($isError$delegate, false);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12779910, 24);
                  $composer.startReplaceGroup(715271954);
                  if (LoginScreenKt.LoginScreen$lambda$16(var14) && ((CharSequence)LoginScreenKt.LoginScreen$lambda$19(var15)).length() > 0) {
                     String $this$dp$ivxxxxxxxxxxxxxxxxxx = LoginScreenKt.LoginScreen$lambda$19(var15);
                     var106 = ColorKt.getDangerRed();
                     TextStyle $i$f$getDpxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(12), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                     var450 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 6;
                     $i$f$getDp = 0;
                     float var480 = Dp.constructor-impl((float)$this$dp$iv);
                     $this$dp$iv = 4;
                     $i$f$getDp = 0;
                     Modifier it$ivxxxxxxx = PaddingKt.padding-qDBjuR0$default(var450, var480, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 12, (Object)null);
                     TextKt.Text--4IGK_g($this$dp$ivxxxxxxxxxxxxxxxxxx, it$ivxxxxxxx, var106, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $i$f$getDpxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, $composer, 48, 0, 65528);
                  }

                  $composer.endReplaceGroup();
                  var450 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 14;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var450, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxxxxxxxxxxxxxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $this$dp$iv = 14;
                  $i$f$getDp = 0;
                  RoundedCornerShape $this$cache$ivxxxxx = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  var108 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  $i$f$Rowxx = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
                  $i$f$getDp = 1;
                  $i$f$Layout = 0;
                  float var263 = Dp.constructor-impl((float)$i$f$getDp);
                  SurfaceKt.Surface-T9BRK9s($this$dp$ivxxxxxxxxxxxxxxxxxxxx, (Shape)$this$cache$ivxxxxx, var108, 0L, 0.0F, var263, $i$f$Rowxx, (Function2)ComposableLambdaKt.rememberComposableLambda(892400625, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(892400625, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:279)");
                           }

                           Modifier var10000 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           int $this$dp$iv = 14;
                           int $i$f$getDp = 0;
                           float var10001 = Dp.constructor-impl((float)$this$dp$iv);
                           $this$dp$iv = 4;
                           $i$f$getDp = 0;
                           Modifier modifier$iv = PaddingKt.padding-VpY3zN4(var10000, var10001, Dp.constructor-impl((float)$this$dp$iv));
                           Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                           FocusManager var6 = var16;
                           MutableState var7 = var17;
                           final MutableState var8 = var18;
                           MutableState var9 = var14;
                           int $changed$iv = 390;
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
                           RowScope var75 = (RowScope)RowScopeInstance.INSTANCE;
                           int var33 = 0;
                           ImageVector var34 = LockKt.getLock(Filled.INSTANCE);
                           long var35 = ColorKt.getSlate400();
                           Modifier var76 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 20;
                           int $i$f$getDp = 0;
                           Modifier var39 = SizeKt.size-3ABfNKs(var76, Dp.constructor-impl((float)$this$dp$iv));
                           IconKt.Icon-ww6aTOc(var34, "Password", var39, var35, $composer, 432, 0);
                           var76 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 10;
                           int $i$f$getDp = 0;
                           SpacerKt.Spacer(SizeKt.width-3ABfNKs(var76, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                           String var64 = LoginScreenKt.LoginScreen$lambda$7(var7);
                           VisualTransformation var69 = LoginScreenKt.LoginScreen$lambda$10(var8) ? VisualTransformation.Companion.getNone() : (VisualTransformation)(new PasswordVisualTransformation('\u0000', 1, (DefaultConstructorMarker)null));
                           TextFieldColors var41 = TextFieldDefaults.INSTANCE.colors-0hiis_0(0L, 0L, 0L, 0L, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, (TextSelectionColors)null, Color.Companion.getTransparent-0d7_KjU(), Color.Companion.getTransparent-0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, $composer, 1794048, 432, 0, 0, 3072, 2147477391, 4095);
                           KeyboardOptions var68x = new KeyboardOptions(0, (Boolean)null, KeyboardType.Companion.getPassword-PjHm6EE(), ImeAction.Companion.getDone-eUduSuo(), (PlatformImeOptions)null, (Boolean)null, (LocaleList)null, 115, (DefaultConstructorMarker)null);
                           $composer.startReplaceGroup(-115960449);
                           boolean invalid$iv = $composer.changedInstance(var6);
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var46 = 0;
                           Object var78;
                           if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                              var78 = it$iv;
                           } else {
                              int var48 = 0;
                              Object value$iv = <undefinedtype>::invoke$lambda$4$lambda$1$lambda$0;
                              $composer.updateRememberedValue(value$iv);
                              var78 = value$iv;
                           }

                           Function1 var66 = (Function1)var78;
                           $composer.endReplaceGroup();
                           Object var51 = null;
                           byte var52 = 62;
                           Object var53 = null;
                           Object var54 = null;
                           Object var55 = null;
                           Object var56 = null;
                           Object var57 = null;
                           KeyboardActions var65 = new KeyboardActions(var66, (Function1)var57, (Function1)var56, (Function1)var55, (Function1)var54, (Function1)var53, var52, (DefaultConstructorMarker)var51);
                           Modifier var67 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           String var79 = var64;
                           $composer.startReplaceGroup(-115998273);
                           $i$f$cache = 0;
                           int $i$f$cache = 0;
                           Object it$iv = $composer.rememberedValue();
                           int var73 = 0;
                           Object var81;
                           if (it$iv == Composer.Companion.getEmpty()) {
                              int var74 = 0;
                              Function1 var80 = <undefinedtype>::invoke$lambda$4$lambda$3$lambda$2;
                              var79 = var64;
                              Object value$iv = var80;
                              $composer.updateRememberedValue(value$iv);
                              var81 = value$iv;
                           } else {
                              var81 = it$iv;
                           }

                           Function1 $this$cache$ivx = (Function1)var81;
                           $composer.endReplaceGroup();
                           TextFieldKt.TextField(var79, $this$cache$ivx, var67, false, false, (TextStyle)null, (Function2)null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda-3$app_release(), (Function2)null, (Function2)ComposableLambdaKt.rememberComposableLambda(2023819086, true, new Function2<Composer, Integer, Unit>() {
                              @Composable
                              @ComposableTarget(
                                 applier = "androidx.compose.ui.UiComposable"
                              )
                              public final void invoke(Composer $composer, int $changed) {
                                 if (($changed & 3) == 2 && $composer.getSkipping()) {
                                    $composer.skipToGroupEnd();
                                 } else {
                                    if (ComposerKt.isTraceInProgress()) {
                                       ComposerKt.traceEventStart(2023819086, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:314)");
                                    }

                                    $composer.startReplaceGroup(-136944437);
                                    boolean var5 = false;
                                    MutableState var6 = var8;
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
                                    IconButtonKt.IconButton(var3, (Modifier)null, false, (IconButtonColors)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-1283578607, true, new Function2<Composer, Integer, Unit>() {
                                       @Composable
                                       @ComposableTarget(
                                          applier = "androidx.compose.ui.UiComposable"
                                       )
                                       public final void invoke(Composer $composer, int $changed) {
                                          if (($changed & 3) == 2 && $composer.getSkipping()) {
                                             $composer.skipToGroupEnd();
                                          } else {
                                             if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1283578607, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:315)");
                                             }

                                             ImageVector var3 = LoginScreenKt.LoginScreen$lambda$10(var8) ? VisibilityKt.getVisibility(Filled.INSTANCE) : VisibilityOffKt.getVisibilityOff(Filled.INSTANCE);
                                             long var4 = ColorKt.getSlate400();
                                             Modifier var10000 = (Modifier)Modifier.Companion;
                                             int $this$dp$iv = 20;
                                             int $i$f$getDp = 0;
                                             Modifier var6 = SizeKt.size-3ABfNKs(var10000, Dp.constructor-impl((float)$this$dp$iv));
                                             IconKt.Icon-ww6aTOc(var3, "Toggle password visibility", var6, var4, $composer, 432, 0);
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

                              private static final Unit invoke$lambda$1$lambda$0(MutableState $isPasswordVisible$delegate) {
                                 LoginScreenKt.LoginScreen$lambda$11($isPasswordVisible$delegate, !LoginScreenKt.LoginScreen$lambda$10($isPasswordVisible$delegate));
                                 return Unit.INSTANCE;
                              }
                           }, $composer, 54), (Function2)null, (Function2)null, (Function2)null, false, var69, var68x, var65, true, 0, 0, (MutableInteractionSource)null, (Shape)null, var41, $composer, 817889712, 12779520, 0, 3947896);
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

                     private static final Unit invoke$lambda$4$lambda$1$lambda$0(FocusManager $focusManager, KeyboardActionScope $this$KeyboardActions) {
                        Intrinsics.checkNotNullParameter($this$KeyboardActions, "$this$KeyboardActions");
                        FocusManager.clearFocus$default($focusManager, false, 1, (Object)null);
                        return Unit.INSTANCE;
                     }

                     private static final Unit invoke$lambda$4$lambda$3$lambda$2(MutableState $password$delegate, MutableState $isError$delegate, String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        LoginScreenKt.LoginScreen$lambda$8($password$delegate, it);
                        LoginScreenKt.LoginScreen$lambda$17($isError$delegate, false);
                        return Unit.INSTANCE;
                     }
                  }, $composer, 54), $composer, 12779910, 24);
                  var450 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 10;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var450, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier $this$dp$ivxxxxxxxxxxxxxxxxxxxxxx = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal $i$f$getDpxxxxxxxxxxxxxxxxxxxx = (Arrangement.Horizontal)Arrangement.INSTANCE.getSpaceBetween();
                  Alignment.Vertical invalid$ivxxxx = Alignment.Companion.getCenterVertically();
                  $i$f$getDp = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy($i$f$getDpxxxxxxxxxxxxxxxxxxxx, invalid$ivxxxx, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  $i$f$getDp = 112 & $i$f$getDp << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, $this$dp$ivxxxxxxxxxxxxxxxxxxxxxx);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDp << 6;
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
                  var90 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var92 = 0;
                  var94 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var97 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  RowScope var457 = (RowScope)RowScopeInstance.INSTANCE;
                  var101 = 0;
                  Alignment.Vertical $this$dp$ivx = Alignment.Companion.getCenterVertically();
                  Modifier var458 = (Modifier)Modifier.Companion;
                  boolean var481 = false;
                  Object var489 = null;
                  Object var10003 = null;
                  $composer.startReplaceGroup(637023423);
                  boolean invalid$iv = (boolean)0;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var113 = 0;
                  Object var10004;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     Object var114 = null;
                     Object var115 = null;
                     boolean var116 = false;
                     Modifier var117 = var458;
                     int var118 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$8$lambda$2$lambda$1;
                     var458 = var117;
                     var481 = var116;
                     var489 = var115;
                     var10003 = var114;
                     $composer.updateRememberedValue(value$iv);
                     var10004 = value$iv;
                  } else {
                     var10004 = it$iv;
                  }

                  Function0 var121 = (Function0)var10004;
                  $composer.endReplaceGroup();
                  Modifier var122 = ClickableKt.clickable-XHw0xAI$default(var458, var481, (String)var489, (Role)var10003, var121, 7, (Object)null);
                  $i$f$getDp = 384;
                  invalid$iv = (boolean)0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, $this$dp$ivx, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  boolean invalid$iv = (boolean)(112 & $i$f$getDp << 3);
                  var113 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var122);
                  Function0 factory$iv$iv$ivxxx = ComposeUiNode.Companion.getConstructor();
                  int $changed$iv$iv$iv = 6 | 896 & invalid$iv << 6;
                  int $i$f$ReusableComposeNode = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -692256719, "CC(ReusableComposeNode)P(1,2)376@14062L9:Composables.kt#9igjgp");
                  if (!($composer.getApplier() instanceof Applier)) {
                     ComposablesKt.invalidApplier();
                  }

                  $composer.startReusableNode();
                  if ($composer.getInserting()) {
                     $composer.createNode(factory$iv$iv$ivxxx);
                  } else {
                     $composer.useNode();
                  }

                  Composer $this$Layout_u24lambda_u240$iv$iv = Updater.constructor-impl($composer);
                  int var128 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  Function2 block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  int var130 = 0;
                  int var132 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  int var133 = 14 & $changed$iv$iv$iv >> 6;
                  int var135 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  int var136 = 6 | 112 & $i$f$getDp >> 6;
                  RowScope var459 = (RowScope)RowScopeInstance.INSTANCE;
                  int var139 = 0;
                  boolean var460 = LoginScreenKt.LoginScreen$lambda$13(var20);
                  $composer.startReplaceGroup(-115912427);
                  boolean var141 = false;
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var144 = 0;
                  Object var482;
                  if (it$iv == Composer.Companion.getEmpty()) {
                     boolean var145 = var460;
                     int var146 = 0;
                     Function1 value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$8$lambda$5$lambda$4$lambda$3;
                     var460 = var145;
                     $composer.updateRememberedValue(value$iv);
                     var482 = value$iv;
                  } else {
                     var482 = it$iv;
                  }

                  Function1 var149 = (Function1)var482;
                  $composer.endReplaceGroup();
                  CheckboxKt.Checkbox(var460, var149, (Modifier)null, false, CheckboxDefaults.INSTANCE.colors-5tl4gsc(ColorKt.getBlueAccent(), ColorKt.getSlate300(), 0L, 0L, 0L, 0L, $composer, CheckboxDefaults.$stable << 18, 60), (MutableInteractionSource)null, $composer, 48, 44);
                  TextStyle var441 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(13), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var150 = ColorKt.getSlate700();
                  TextKt.Text--4IGK_g("Remember me", (Modifier)null, var150, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var441, $composer, 6, 0, 65530);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  TextStyle var429 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                  FontWeight var425 = FontWeight.Companion.getMedium();
                  long var152 = TextUnitKt.getSp(13);
                  TextStyle $this$dp$ivxx = TextStyle.copy-p1EtxEg$default(var429, 0L, var152, var425, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var154 = ColorKt.getBlueAccent();
                  Modifier var461 = (Modifier)Modifier.Companion;
                  boolean var483 = false;
                  var489 = null;
                  var10003 = null;
                  $composer.startReplaceGroup(637058297);
                  invalid$iv = $composer.changed(var19);
                  var113 = 0;
                  Object it$iv = $composer.rememberedValue();
                  int localMap$iv$ivxx = 0;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var10004 = it$iv;
                  } else {
                     Object var391 = null;
                     Object var396 = null;
                     boolean var403 = false;
                     Modifier var407 = var461;
                     int var433 = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$8$lambda$7$lambda$6;
                     var461 = var407;
                     var483 = var403;
                     var489 = var396;
                     var10003 = var391;
                     $composer.updateRememberedValue(value$iv);
                     var10004 = value$iv;
                  }

                  Function0 var376 = (Function0)var10004;
                  $composer.endReplaceGroup();
                  Modifier $changed$ivx = ClickableKt.clickable-XHw0xAI$default(var461, var483, (String)var489, (Role)var10003, var376, 7, (Object)null);
                  TextKt.Text--4IGK_g("Forgot password?", $changed$ivx, var154, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxx, $composer, 6, 0, 65528);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var461 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 18;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var461, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $composer.startReplaceGroup(715444622);
                  boolean invalid$ivxxxxx = $composer.changedInstance(var8) | $composer.changedInstance(var9) | $composer.changed(var10);
                  $i$f$getDp = 0;
                  Object it$iv = $composer.rememberedValue();
                  int measurePolicy$ivxxxxxx = 0;
                  Object var463;
                  if (!invalid$ivxxxxx && it$iv != Composer.Companion.getEmpty()) {
                     var463 = it$iv;
                  } else {
                     $i$f$getDp = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$10$lambda$9;
                     $composer.updateRememberedValue(value$iv);
                     var463 = value$iv;
                  }

                  Function0 $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxx = (Function0)var463;
                  $composer.endReplaceGroup();
                  Function0 var464 = $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxx;
                  Modifier var484 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 50;
                  $i$f$getDp = 0;
                  var484 = SizeKt.height-3ABfNKs(var484, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  Shape var493 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  ButtonColors var497 = ButtonDefaults.INSTANCE.buttonColors-ro_MJ88(ColorKt.getNavyDark(), Color.Companion.getWhite-0d7_KjU(), 0L, 0L, $composer, 48 | ButtonDefaults.$stable << 12, 12);
                  $this$dp$iv = 2;
                  $i$f$getDp = 0;
                  ButtonKt.Button(var464, var484, false, var493, var497, ButtonDefaults.INSTANCE.buttonElevation-R_JCAzs(Dp.constructor-impl((float)$this$dp$iv), 0.0F, 0.0F, 0.0F, 0.0F, $composer, 6 | ButtonDefaults.$stable << 15, 30), (BorderStroke)null, (PaddingValues)null, (MutableInteractionSource)null, (Function3)ComposableLambdaKt.rememberComposableLambda(5143668, true, new Function3<RowScope, Composer, Integer, Unit>() {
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
                              ComposerKt.traceEventStart(5143668, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:399)");
                           }

                           String var10000 = LoginScreenKt.LoginScreen$lambda$22(var21) ? "Signing In..." : "Sign In â†’";
                           TextStyle var4 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleMedium();
                           FontWeight var5 = FontWeight.Companion.getSemiBold();
                           long var6 = TextUnitKt.getSp(15);
                           TextKt.Text--4IGK_g(var10000, (Modifier)null, 0L, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, TextStyle.copy-p1EtxEg$default(var4, 0L, var6, var5, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null), $composer, 0, 0, 65534);
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventEnd();
                           }
                        }

                     }
                  }, $composer, 54), $composer, 805306416, 452);
                  Modifier var465 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var465, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  $composer.startReplaceGroup(715504839);
                  invalid$ivxxxxx = $composer.changedInstance(var8) | $composer.changedInstance(var9) | $composer.changed(var10);
                  $i$f$getDp = 0;
                  it$iv = $composer.rememberedValue();
                  measurePolicy$ivxxxxxx = 0;
                  Object var466;
                  if (!invalid$ivxxxxx && it$iv != Composer.Companion.getEmpty()) {
                     var466 = it$iv;
                  } else {
                     $i$f$getDp = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$12$lambda$11;
                     $composer.updateRememberedValue(value$iv);
                     var466 = value$iv;
                  }

                  Function0 $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxx = (Function0)var466;
                  $composer.endReplaceGroup();
                  Function0 var467 = $this$dp$ivxxxxxxxxxxxxxxxxxxxxxxxxxxx;
                  var484 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  int $this$dp$iv = 48;
                  $i$f$getDp = 0;
                  var484 = SizeKt.height-3ABfNKs(var484, Dp.constructor-impl((float)$this$dp$iv));
                  $this$dp$iv = 12;
                  $i$f$getDp = 0;
                  var493 = (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv));
                  long var498 = Color.Companion.getWhite-0d7_KjU();
                  $this$dp$iv = 1;
                  $i$f$getDp = 0;
                  SurfaceKt.Surface-o_FOJdg(var467, var484, false, var493, var498, 0L, 0.0F, 0.0F, BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate800()), (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(945723552, true, new Function2<Composer, Integer, Unit>() {
                     @Composable
                     @ComposableTarget(
                        applier = "androidx.compose.ui.UiComposable"
                     )
                     public final void invoke(Composer $composer, int $changed) {
                        if (($changed & 3) == 2 && $composer.getSkipping()) {
                           $composer.skipToGroupEnd();
                        } else {
                           if (ComposerKt.isTraceInProgress()) {
                              ComposerKt.traceEventStart(945723552, $changed, -1, "com.medq.app.ui.screens.auth.LoginScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LoginScreen.kt:428)");
                           }

                           Modifier var3 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                           Alignment.Vertical var4 = Alignment.Companion.getCenterVertically();
                           Arrangement.HorizontalOrVertical var5 = Arrangement.INSTANCE.getCenter();
                           MutableState var6 = var12;
                           int $changed$iv = 438;
                           int $i$f$Row = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                           MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var5, var4, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                           int $changed$iv$iv = 112 & $changed$iv << 3;
                           int $i$f$Layout = 0;
                           ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                           int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                           CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                           Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var3);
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
                           long var31 = TextUnitKt.getSp(15);
                           Modifier var44 = (Modifier)Modifier.Companion;
                           int $this$dp$iv = 6;
                           int $i$f$getDp = 0;
                           Modifier var35 = PaddingKt.padding-qDBjuR0$default(var44, 0.0F, 0.0F, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 11, (Object)null);
                           TextKt.Text--4IGK_g("âš¡", var35, 0L, var31, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, (TextStyle)null, $composer, 3126, 0, 131060);
                           String var36 = "Quick Demo Sign In (" + LoginScreenKt.LoginScreen$lambda$1(var6).name() + ")";
                           TextStyle var43 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getTitleSmall();
                           FontWeight var42 = FontWeight.Companion.getBold();
                           long var37 = TextUnitKt.getSp(13);
                           TextStyle var39 = TextStyle.copy-p1EtxEg$default(var43, 0L, var37, var42, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                           long var40 = ColorKt.getSlate900();
                           TextKt.Text--4IGK_g(var36, (Modifier)null, var40, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var39, $composer, 0, 0, 65530);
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
                  }, $composer, 54), $composer, 24624, 6, 740);
                  Modifier var468 = (Modifier)Modifier.Companion;
                  $this$dp$iv = 20;
                  $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var468, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier var191 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Alignment.Vertical $i$f$getDpxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx = Alignment.Companion.getCenterVertically();
                  $i$f$getDp = 390;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Arrangement.Horizontal horizontalArrangement$iv = Arrangement.INSTANCE.getStart();
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$iv, $i$f$getDpxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  $i$f$getDp = 112 & $i$f$getDp << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var191);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDp << 6;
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
                  var90 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var92 = 0;
                  var94 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var97 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  RowScope $this$invoke_u24lambda_u2423_u24lambda_u2422_u24lambda_u2413 = (RowScope)RowScopeInstance.INSTANCE;
                  var101 = 0;
                  DividerKt.HorizontalDivider-9IZ8Weo(RowScope.weight$default($this$invoke_u24lambda_u2423_u24lambda_u2422_u24lambda_u2413, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, ColorKt.getSlate200(), $composer, 0, 2);
                  $this$dp$ivxx = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodySmall(), 0L, TextUnitKt.getSp(12), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  long var156 = ColorKt.getSlate400();
                  var468 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 12;
                  invalid$iv = (boolean)0;
                  Modifier var390 = PaddingKt.padding-VpY3zN4$default(var468, Dp.constructor-impl((float)$this$dp$iv), 0.0F, 2, (Object)null);
                  TextKt.Text--4IGK_g("or continue with", var390, var156, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, $this$dp$ivxx, $composer, 54, 0, 65528);
                  DividerKt.HorizontalDivider-9IZ8Weo(RowScope.weight$default($this$invoke_u24lambda_u2423_u24lambda_u2422_u24lambda_u2413, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null), 0.0F, ColorKt.getSlate200(), $composer, 0, 2);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var468 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var468, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier var193 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  $i$f$getDp = 12;
                  int $i$f$getDp = 0;
                  Arrangement.Horizontal horizontalArrangement$ivxxxx = (Arrangement.Horizontal)Arrangement.INSTANCE.spacedBy-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  $i$f$getDp = 54;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  Alignment.Vertical verticalAlignment$iv = Alignment.Companion.getTop();
                  measurePolicy$iv = RowKt.rowMeasurePolicy(horizontalArrangement$ivxxxx, verticalAlignment$iv, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  $i$f$getDp = 112 & $i$f$getDp << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var193);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDp << 6;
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
                  var90 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var92 = 0;
                  var94 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var97 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  $this$invoke_u24lambda_u2423_u24lambda_u2422_u24lambda_u2413 = (RowScope)RowScopeInstance.INSTANCE;
                  var101 = 0;
                  var468 = RowScope.weight$default($this$invoke_u24lambda_u2423_u24lambda_u2422_u24lambda_u2413, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  int $this$dp$iv = 46;
                  int $i$f$getDp = 0;
                  Modifier var377 = SizeKt.height-3ABfNKs(var468, Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$getDp = 12;
                  $this$dp$iv = 0;
                  RoundedCornerShape var359 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  long var158 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 1;
                  int $i$f$getDp = 0;
                  BorderStroke var404 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
                  $i$f$getDp = 1;
                  int $i$f$getDp = 0;
                  float var393 = Dp.constructor-impl((float)$i$f$getDp);
                  $composer.startReplaceGroup(637215474);
                  boolean invalid$ivx = $composer.changedInstance(var8);
                  int $i$f$cache = 0;
                  Object it$iv = $composer.rememberedValue();
                  int var426 = 0;
                  Object var472;
                  if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
                     var472 = it$iv;
                  } else {
                     int var430 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$18$lambda$15$lambda$14;
                     $composer.updateRememberedValue(value$iv);
                     var472 = value$iv;
                  }

                  Function0 $this$cache$ivxxx = (Function0)var472;
                  $composer.endReplaceGroup();
                  SurfaceKt.Surface-o_FOJdg($this$cache$ivxxx, var377, false, (Shape)var359, var158, 0L, 0.0F, var393, var404, (MutableInteractionSource)null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda-4$app_release(), $composer, 12607488, 6, 612);
                  Modifier var473 = RowScope.weight$default($this$invoke_u24lambda_u2423_u24lambda_u2422_u24lambda_u2413, (Modifier)Modifier.Companion, 1.0F, false, 2, (Object)null);
                  int $this$dp$iv = 46;
                  $i$f$getDp = 0;
                  var377 = SizeKt.height-3ABfNKs(var473, Dp.constructor-impl((float)$this$dp$iv));
                  $i$f$getDp = 12;
                  $this$dp$iv = 0;
                  RoundedCornerShape var361 = RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$i$f$getDp));
                  var158 = Color.Companion.getWhite-0d7_KjU();
                  int $this$dp$iv = 1;
                  int $i$f$getDp = 0;
                  var404 = BorderStrokeKt.BorderStroke-cXLIe8U(Dp.constructor-impl((float)$this$dp$iv), ColorKt.getSlate200());
                  $i$f$getDp = 1;
                  $i$f$getDp = 0;
                  float var395 = Dp.constructor-impl((float)$i$f$getDp);
                  $composer.startReplaceGroup(637277071);
                  invalid$ivx = $composer.changedInstance(var8);
                  $i$f$cache = 0;
                  it$iv = $composer.rememberedValue();
                  var426 = 0;
                  Object var474;
                  if (!invalid$ivx && it$iv != Composer.Companion.getEmpty()) {
                     var474 = it$iv;
                  } else {
                     int var431 = 0;
                     Object value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$18$lambda$17$lambda$16;
                     $composer.updateRememberedValue(value$iv);
                     var474 = value$iv;
                  }

                  Function0 var402 = (Function0)var474;
                  $composer.endReplaceGroup();
                  SurfaceKt.Surface-o_FOJdg(var402, var377, false, (Shape)var361, var158, 0L, 0.0F, var395, var404, (MutableInteractionSource)null, ComposableSingletons$LoginScreenKt.INSTANCE.getLambda-5$app_release(), $composer, 12607488, 6, 612);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  Modifier var475 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 22;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var475, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  Modifier var195 = SizeKt.fillMaxWidth$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Arrangement.Horizontal var223 = (Arrangement.Horizontal)Arrangement.INSTANCE.getCenter();
                  verticalAlignment$iv = Alignment.Companion.getCenterVertically();
                  $i$f$getDp = 438;
                  $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  measurePolicy$iv = RowKt.rowMeasurePolicy(var223, verticalAlignment$iv, $composer, 14 & $i$f$getDp >> 3 | 112 & $i$f$getDp >> 3);
                  $i$f$getDp = 112 & $i$f$getDp << 3;
                  $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var195);
                  factory$iv$iv$ivxx = ComposeUiNode.Companion.getConstructor();
                  $changed$iv$iv$ivxx = 6 | 896 & $i$f$getDp << 6;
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
                  var90 = 0;
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, measurePolicy$iv, ComposeUiNode.Companion.getSetMeasurePolicy());
                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, localMap$iv$iv, ComposeUiNode.Companion.getSetResolvedCompositionLocals());
                  block$iv$iv$iv = ComposeUiNode.Companion.getSetCompositeKeyHash();
                  var92 = 0;
                  var94 = 0;
                  if ($this$Layout_u24lambda_u240$iv$iv.getInserting() || !Intrinsics.areEqual($this$Layout_u24lambda_u240$iv$iv.rememberedValue(), compositeKeyHash$iv$iv)) {
                     $this$Layout_u24lambda_u240$iv$iv.updateRememberedValue(compositeKeyHash$iv$iv);
                     $this$Layout_u24lambda_u240$iv$iv.apply(compositeKeyHash$iv$iv, block$iv$iv$iv);
                  }

                  Updater.set-impl($this$Layout_u24lambda_u240$iv$iv, materialized$iv$iv, ComposeUiNode.Companion.getSetModifier());
                  $changed$ivxxxx = 14 & $changed$iv$iv$ivxx >> 6;
                  var97 = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -407840262, "C101@5126L9:Row.kt#2w3rfo");
                  $changedxxxxx = 6 | 112 & $i$f$getDp >> 6;
                  RowScope var476 = (RowScope)RowScopeInstance.INSTANCE;
                  var101 = 0;
                  TextStyle var362 = TextStyle.copy-p1EtxEg$default(MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium(), 0L, TextUnitKt.getSp(13), (FontWeight)null, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777213, (Object)null);
                  var156 = ColorKt.getSlate600();
                  TextKt.Text--4IGK_g("Don't have an account? ", (Modifier)null, var156, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var362, $composer, 6, 0, 65530);
                  TextStyle $i$f$getDpxxxx = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getBodyMedium();
                  FontWeight var387 = FontWeight.Companion.getBold();
                  long var160 = TextUnitKt.getSp(13);
                  var362 = TextStyle.copy-p1EtxEg$default($i$f$getDpxxxx, 0L, var160, var387, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  var156 = ColorKt.getBlueAccent();
                  Modifier var477 = (Modifier)Modifier.Companion;
                  boolean var488 = false;
                  var489 = null;
                  Object var495 = null;
                  $composer.startReplaceGroup(637365969);
                  boolean invalid$iv = $composer.changed(var23);
                  $i$f$getDp = 0;
                  Object it$iv = $composer.rememberedValue();
                  $i$f$cache = 0;
                  Object var499;
                  if (!invalid$iv && it$iv != Composer.Companion.getEmpty()) {
                     var499 = it$iv;
                  } else {
                     it$iv = null;
                     Object var428 = null;
                     boolean var432 = false;
                     materialized$iv$iv = var477;
                     int value$ivxx = 0;
                     Function0 value$iv = <undefinedtype>::invoke$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19;
                     var477 = materialized$iv$iv;
                     var488 = var432;
                     var489 = var428;
                     var495 = it$iv;
                     $composer.updateRememberedValue(value$iv);
                     var499 = value$iv;
                  }

                  Function0 var439 = (Function0)var499;
                  $composer.endReplaceGroup();
                  Modifier var440 = ClickableKt.clickable-XHw0xAI$default(var477, var488, (String)var489, (Role)var495, var439, 7, (Object)null);
                  TextKt.Text--4IGK_g("Sign Up", var440, var156, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var362, $composer, 6, 0, 65528);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  $composer.endNode();
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  ComposerKt.sourceInformationMarkerEnd($composer);
                  var477 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 16;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.height-3ABfNKs(var477, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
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

            private static final Unit invoke$lambda$23$lambda$22$lambda$8$lambda$2$lambda$1(MutableState $rememberMe$delegate) {
               LoginScreenKt.LoginScreen$lambda$14($rememberMe$delegate, !LoginScreenKt.LoginScreen$lambda$13($rememberMe$delegate));
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$23$lambda$22$lambda$8$lambda$5$lambda$4$lambda$3(MutableState $rememberMe$delegate, boolean it) {
               LoginScreenKt.LoginScreen$lambda$14($rememberMe$delegate, it);
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$23$lambda$22$lambda$8$lambda$7$lambda$6(Function0 $onForgotPassword) {
               $onForgotPassword.invoke();
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$23$lambda$22$lambda$10$lambda$9(CoroutineScope $scope, final MutableState $emailOrPhone$delegate, final MutableState $isError$delegate, final MutableState $errorMessage$delegate, final MutableState $isLoading$delegate, final MedQRepository $repository, final Function1 $onLoginSuccess, final MutableState $selectedRole$delegate) {
               if (StringsKt.isBlank((CharSequence)LoginScreenKt.LoginScreen$lambda$4($emailOrPhone$delegate))) {
                  LoginScreenKt.LoginScreen$lambda$17($isError$delegate, true);
                  LoginScreenKt.LoginScreen$lambda$20($errorMessage$delegate, "Please enter your email or phone number");
                  return Unit.INSTANCE;
               } else {
                  LoginScreenKt.LoginScreen$lambda$23($isLoading$delegate, true);
                  BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                     Object L$0;
                     int label;

                     public final Object invokeSuspend(Object $result) {
                        User user;
                        label30: {
                           Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           Object var10000;
                           switch (this.label) {
                              case 0:
                                 ResultKt.throwOnFailure($result);
                                 var10000 = $repository;
                                 String var10001 = LoginScreenKt.LoginScreen$lambda$4($emailOrPhone$delegate);
                                 UserRole var10002 = LoginScreenKt.LoginScreen$lambda$1($selectedRole$delegate);
                                 Continuation var10003 = (Continuation)this;
                                 this.label = 1;
                                 var10000 = (MedQRepository)var10000.login(var10001, var10002, var10003);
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
                                 break label30;
                              default:
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           user = (User)var10000;
                           LoginScreenKt.LoginScreen$lambda$23($isLoading$delegate, false);
                           if (user == null) {
                              LoginScreenKt.LoginScreen$lambda$17($isError$delegate, true);
                              LoginScreenKt.LoginScreen$lambda$20($errorMessage$delegate, "User not found. Use Demo account.");
                              return Unit.INSTANCE;
                           }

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

                        $onLoginSuccess.invoke(user.getRole());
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
            }

            private static final Unit invoke$lambda$23$lambda$22$lambda$12$lambda$11(CoroutineScope $scope, final MedQRepository $repository, final Function1 $onLoginSuccess, final MutableState $selectedRole$delegate) {
               BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  Object L$0;
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     User user;
                     label29: {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        Object var10000;
                        switch (this.label) {
                           case 0:
                              ResultKt.throwOnFailure($result);
                              var10000 = $repository;
                              String var10001 = LoginScreenKt.LoginScreen$getDefaultEmail(LoginScreenKt.LoginScreen$lambda$1($selectedRole$delegate));
                              UserRole var10002 = LoginScreenKt.LoginScreen$lambda$1($selectedRole$delegate);
                              Continuation var10003 = (Continuation)this;
                              this.label = 1;
                              var10000 = (MedQRepository)var10000.login(var10001, var10002, var10003);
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
                              break label29;
                           default:
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        user = (User)var10000;
                        if (user == null) {
                           return Unit.INSTANCE;
                        }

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

                     $onLoginSuccess.invoke(user.getRole());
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

            private static final Unit invoke$lambda$23$lambda$22$lambda$18$lambda$15$lambda$14(CoroutineScope $scope, final SnackbarHostState $snackbarHostState) {
               BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           SnackbarHostState var10000 = $snackbarHostState;
                           Continuation var10005 = (Continuation)this;
                           this.label = 1;
                           if (SnackbarHostState.showSnackbar$default(var10000, "Google Sign-In requires external OAuth setup. Use Quick Demo Sign In for instant access.", (String)null, false, (SnackbarDuration)null, var10005, 14, (Object)null) == var2) {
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
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$23$lambda$22$lambda$18$lambda$17$lambda$16(CoroutineScope $scope, final SnackbarHostState $snackbarHostState) {
               BuildersKt.launch$default($scope, (CoroutineContext)null, (CoroutineStart)null, new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
                  int label;

                  public final Object invokeSuspend(Object $result) {
                     Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     switch (this.label) {
                        case 0:
                           ResultKt.throwOnFailure($result);
                           SnackbarHostState var10000 = $snackbarHostState;
                           Continuation var10005 = (Continuation)this;
                           this.label = 1;
                           if (SnackbarHostState.showSnackbar$default(var10000, "Microsoft Sign-In requires Azure AD setup. Use Quick Demo Sign In for instant access.", (String)null, false, (SnackbarDuration)null, var10005, 14, (Object)null) == var2) {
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
               return Unit.INSTANCE;
            }

            private static final Unit invoke$lambda$23$lambda$22$lambda$21$lambda$20$lambda$19(Function0 $onSignUp) {
               $onSignUp.invoke();
               return Unit.INSTANCE;
            }
         }, $composer, 54), $composer, 806882304, 439);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var102 = $composer.endRestartGroup();
      if (var102 != null) {
         var102.updateScope(LoginScreenKt::LoginScreen$lambda$25);
      }

   }

   @Composable
   @ComposableTarget(
      applier = "androidx.compose.ui.UiComposable"
   )
   private static final void RoleSegmentTab(final String title, final ImageVector vectorIcon, final Integer drawableIconRes, final boolean isSelected, Function0<Unit> onClick, Modifier modifier, Composer $composer, int $changed, int var8) {
      $composer = $composer.startRestartGroup(-303774630);
      int $dirty = $changed;
      if ((var8 & 1) != 0) {
         $dirty = $changed | 6;
      } else if (($changed & 6) == 0) {
         $dirty = $changed | ($composer.changed(title) ? 4 : 2);
      }

      if ((var8 & 2) != 0) {
         $dirty |= 48;
      } else if (($changed & 48) == 0) {
         $dirty |= $composer.changed(vectorIcon) ? 32 : 16;
      }

      if ((var8 & 4) != 0) {
         $dirty |= 384;
      } else if (($changed & 384) == 0) {
         $dirty |= $composer.changed(drawableIconRes) ? 256 : 128;
      }

      if ((var8 & 8) != 0) {
         $dirty |= 3072;
      } else if (($changed & 3072) == 0) {
         $dirty |= $composer.changed(isSelected) ? 2048 : 1024;
      }

      if ((var8 & 16) != 0) {
         $dirty |= 24576;
      } else if (($changed & 24576) == 0) {
         $dirty |= $composer.changedInstance(onClick) ? 16384 : 8192;
      }

      if ((var8 & 32) != 0) {
         $dirty |= 196608;
      } else if (($changed & 196608) == 0) {
         $dirty |= $composer.changed(modifier) ? 131072 : 65536;
      }

      if (($dirty & 74899) == 74898 && $composer.getSkipping()) {
         $composer.skipToGroupEnd();
      } else {
         if ((var8 & 2) != 0) {
            vectorIcon = null;
         }

         if ((var8 & 4) != 0) {
            drawableIconRes = null;
         }

         if ((var8 & 32) != 0) {
            modifier = (Modifier)Modifier.Companion;
         }

         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-303774630, $dirty, -1, "com.medq.app.ui.screens.auth.RoleSegmentTab (LoginScreen.kt:592)");
         }

         int $this$dp$iv = 38;
         int $i$f$getDp = 0;
         Modifier var10001 = SizeKt.height-3ABfNKs(modifier, Dp.constructor-impl((float)$this$dp$iv));
         $this$dp$iv = 10;
         $i$f$getDp = 0;
         SurfaceKt.Surface-o_FOJdg(onClick, var10001, false, (Shape)RoundedCornerShapeKt.RoundedCornerShape-0680j_4(Dp.constructor-impl((float)$this$dp$iv)), isSelected ? ColorKt.getNavyDark() : Color.Companion.getTransparent-0d7_KjU(), 0L, 0.0F, 0.0F, (BorderStroke)null, (MutableInteractionSource)null, (Function2)ComposableLambdaKt.rememberComposableLambda(-962385809, true, new Function2<Composer, Integer, Unit>() {
            @Composable
            @ComposableTarget(
               applier = "androidx.compose.ui.UiComposable"
            )
            public final void invoke(Composer $composer, int $changed) {
               if (($changed & 3) == 2 && $composer.getSkipping()) {
                  $composer.skipToGroupEnd();
               } else {
                  if (ComposerKt.isTraceInProgress()) {
                     ComposerKt.traceEventStart(-962385809, $changed, -1, "com.medq.app.ui.screens.auth.RoleSegmentTab.<anonymous> (LoginScreen.kt:599)");
                  }

                  Modifier var3 = SizeKt.fillMaxSize$default((Modifier)Modifier.Companion, 0.0F, 1, (Object)null);
                  Alignment.Vertical var4 = Alignment.Companion.getCenterVertically();
                  Arrangement.HorizontalOrVertical var5 = Arrangement.INSTANCE.getCenter();
                  ImageVector var6 = vectorIcon;
                  boolean var7 = isSelected;
                  String var8 = title;
                  Integer var9 = drawableIconRes;
                  int $changed$iv = 438;
                  int $i$f$Row = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, 693286680, "CC(Row)P(2,1,3)99@5018L58,100@5081L130:Row.kt#2w3rfo");
                  MeasurePolicy measurePolicy$iv = RowKt.rowMeasurePolicy((Arrangement.Horizontal)var5, var4, $composer, 14 & $changed$iv >> 3 | 112 & $changed$iv >> 3);
                  int $changed$iv$iv = 112 & $changed$iv << 3;
                  int $i$f$Layout = 0;
                  ComposerKt.sourceInformationMarkerStart($composer, -1323940314, "CC(Layout)P(!1,2)79@3208L23,82@3359L411:Layout.kt#80mrfh");
                  int compositeKeyHash$iv$iv = ComposablesKt.getCurrentCompositeKeyHash($composer, 0);
                  CompositionLocalMap localMap$iv$iv = $composer.getCurrentCompositionLocalMap();
                  Modifier materialized$iv$iv = ComposedModifierKt.materializeModifier($composer, var3);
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
                  if (var6 != null) {
                     $composer.startReplaceGroup(-1160538641);
                     long var34 = var7 ? Color.Companion.getWhite-0d7_KjU() : ColorKt.getSlate600();
                     Modifier var53 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 16;
                     int $i$f$getDp = 0;
                     Modifier var38 = SizeKt.size-3ABfNKs(var53, Dp.constructor-impl((float)$this$dp$iv));
                     IconKt.Icon-ww6aTOc(var6, var8, var38, var34, $composer, 384, 0);
                     $composer.endReplaceGroup();
                  } else if (var9 != null) {
                     $composer.startReplaceGroup(-1160234097);
                     Painter var39 = PainterResources_androidKt.painterResource(var9, $composer, 0);
                     long var40 = var7 ? Color.Companion.getWhite-0d7_KjU() : Color.Companion.getUnspecified-0d7_KjU();
                     Modifier var54 = (Modifier)Modifier.Companion;
                     int $this$dp$iv = 16;
                     int $i$f$getDp = 0;
                     Modifier var46 = SizeKt.size-3ABfNKs(var54, Dp.constructor-impl((float)$this$dp$iv));
                     IconKt.Icon-ww6aTOc(var39, var8, var46, var40, $composer, 384, 0);
                     $composer.endReplaceGroup();
                  } else {
                     $composer.startReplaceGroup(-1159942914);
                     $composer.endReplaceGroup();
                  }

                  Modifier var55 = (Modifier)Modifier.Companion;
                  int $this$dp$iv = 6;
                  int $i$f$getDp = 0;
                  SpacerKt.Spacer(SizeKt.width-3ABfNKs(var55, Dp.constructor-impl((float)$this$dp$iv)), $composer, 6);
                  TextStyle var52 = MaterialTheme.INSTANCE.getTypography($composer, MaterialTheme.$stable).getLabelMedium();
                  FontWeight var48 = var7 ? FontWeight.Companion.getBold() : FontWeight.Companion.getMedium();
                  long var44 = TextUnitKt.getSp(13);
                  TextStyle var50 = TextStyle.copy-p1EtxEg$default(var52, 0L, var44, var48, (FontStyle)null, (FontSynthesis)null, (FontFamily)null, (String)null, 0L, (BaselineShift)null, (TextGeometricTransform)null, (LocaleList)null, 0L, (TextDecoration)null, (Shadow)null, (DrawStyle)null, 0, 0, 0L, (TextIndent)null, (PlatformTextStyle)null, (LineHeightStyle)null, 0, 0, (TextMotion)null, 16777209, (Object)null);
                  long var51 = var7 ? Color.Companion.getWhite-0d7_KjU() : ColorKt.getSlate700();
                  TextKt.Text--4IGK_g(var8, (Modifier)null, var51, 0L, (FontStyle)null, (FontWeight)null, (FontFamily)null, 0L, (TextDecoration)null, (TextAlign)null, 0L, 0, false, 0, 0, (Function1)null, var50, $composer, 0, 0, 65530);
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
         }, $composer, 54), $composer, 14 & $dirty >> 12, 6, 996);
         if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
         }
      }

      ScopeUpdateScope var10000 = $composer.endRestartGroup();
      if (var10000 != null) {
         var10000.updateScope(LoginScreenKt::RoleSegmentTab$lambda$26);
      }

   }

   private static final UserRole LoginScreen$lambda$1(MutableState<UserRole> $selectedRole$delegate) {
      State $this$getValue$iv = (State)$selectedRole$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (UserRole)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$2(MutableState<UserRole> $selectedRole$delegate, UserRole var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $selectedRole$delegate.setValue(var1);
   }

   private static final String LoginScreen$getDefaultEmail(UserRole userRole) {
      String var10000;
      switch (LoginScreenKt.WhenMappings.$EnumSwitchMapping$0[userRole.ordinal()]) {
         case 1 -> var10000 = "patient@medq.com";
         case 2 -> var10000 = "hospital@medq.com";
         case 3 -> var10000 = "admin@medq.com";
         default -> throw new NoWhenBranchMatchedException();
      }

      return var10000;
   }

   private static final String LoginScreen$lambda$4(MutableState<String> $emailOrPhone$delegate) {
      State $this$getValue$iv = (State)$emailOrPhone$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$5(MutableState<String> $emailOrPhone$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $emailOrPhone$delegate.setValue(var1);
   }

   private static final String LoginScreen$lambda$7(MutableState<String> $password$delegate) {
      State $this$getValue$iv = (State)$password$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$8(MutableState<String> $password$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $password$delegate.setValue(var1);
   }

   private static final boolean LoginScreen$lambda$10(MutableState<Boolean> $isPasswordVisible$delegate) {
      State $this$getValue$iv = (State)$isPasswordVisible$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$11(MutableState<Boolean> $isPasswordVisible$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isPasswordVisible$delegate.setValue(value$iv);
   }

   private static final boolean LoginScreen$lambda$13(MutableState<Boolean> $rememberMe$delegate) {
      State $this$getValue$iv = (State)$rememberMe$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$14(MutableState<Boolean> $rememberMe$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $rememberMe$delegate.setValue(value$iv);
   }

   private static final boolean LoginScreen$lambda$16(MutableState<Boolean> $isError$delegate) {
      State $this$getValue$iv = (State)$isError$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$17(MutableState<Boolean> $isError$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isError$delegate.setValue(value$iv);
   }

   private static final String LoginScreen$lambda$19(MutableState<String> $errorMessage$delegate) {
      State $this$getValue$iv = (State)$errorMessage$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (String)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$20(MutableState<String> $errorMessage$delegate, String var1) {
      Object var3 = null;
      KProperty property$iv = null;
      int $i$f$setValue = 0;
      $errorMessage$delegate.setValue(var1);
   }

   private static final boolean LoginScreen$lambda$22(MutableState<Boolean> $isLoading$delegate) {
      State $this$getValue$iv = (State)$isLoading$delegate;
      Object var2 = null;
      KProperty property$iv = null;
      int $i$f$getValue = 0;
      return (Boolean)$this$getValue$iv.getValue();
   }

   private static final void LoginScreen$lambda$23(MutableState<Boolean> $isLoading$delegate, boolean var1) {
      Object var3 = null;
      Object var4 = null;
      Object value$iv = var1;
      int $i$f$setValue = 0;
      $isLoading$delegate.setValue(value$iv);
   }

   private static final Unit LoginScreen$lambda$25(UserRole $role, MedQRepository $repository, Function0 $onBack, Function0 $onForgotPassword, Function0 $onSignUp, Function1 $onLoginSuccess, int $$changed, Composer $composer, int $force) {
      LoginScreen($role, $repository, $onBack, $onForgotPassword, $onSignUp, $onLoginSuccess, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1));
      return Unit.INSTANCE;
   }

   private static final Unit RoleSegmentTab$lambda$26(String $title, ImageVector $vectorIcon, Integer $drawableIconRes, boolean $isSelected, Function0 $onClick, Modifier $modifier, int $$changed, int $$default, Composer $composer, int $force) {
      RoleSegmentTab($title, $vectorIcon, $drawableIconRes, $isSelected, $onClick, $modifier, $composer, RecomposeScopeImplKt.updateChangedFlags($$changed | 1), $$default);
      return Unit.INSTANCE;
   }

   // $FF: synthetic class
   
   public class WhenMappings {
      // $FF: synthetic field
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[UserRole.values().length];

         try {
            var0[UserRole.PATIENT.ordinal()] = 1;
         } catch (NoSuchFieldError var4) {
         }

         try {
            var0[UserRole.HOSPITAL.ordinal()] = 2;
         } catch (NoSuchFieldError var3) {
         }

         try {
            var0[UserRole.ADMIN.ordinal()] = 3;
         } catch (NoSuchFieldError var2) {
         }

         $EnumSwitchMapping$0 = var0;
      }
   }
}

