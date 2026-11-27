package com.medq.app.data.repository;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import com.medq.app.data.local.AppointmentDao;
import com.medq.app.data.local.DataStoreManager;
import com.medq.app.data.local.DiagnosticDao;
import com.medq.app.data.local.HospitalAdminDao;
import com.medq.app.data.local.InventoryDao;
import com.medq.app.data.local.MedQDatabase;
import com.medq.app.data.local.MedicineDao;
import com.medq.app.data.local.NotificationDao;
import com.medq.app.data.local.ReportDao;
import com.medq.app.data.local.UserDao;
import com.medq.app.data.model.Appointment;
import com.medq.app.data.model.AppointmentStatus;
import com.medq.app.data.model.Department;
import com.medq.app.data.model.DiagnosticCenter;
import com.medq.app.data.model.DiagnosticTest;
import com.medq.app.data.model.DoseStatus;
import com.medq.app.data.model.InventoryItem;
import com.medq.app.data.model.Medicine;
import com.medq.app.data.model.MedicineDose;
import com.medq.app.data.model.NotificationItem;
import com.medq.app.data.model.NotificationType;
import com.medq.app.data.model.Report;
import com.medq.app.data.model.StaffMember;
import com.medq.app.data.model.User;
import com.medq.app.data.model.UserRole;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

\u001a\u00020#H\u0086@Â¢\u0006\u0002\u0010*J\u0018\u0010+\u001a\u0004\u0018\u00010#2\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010\u001bJ\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0!0 J\u001a\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020-0!0 2\u0006\u0010/\u001a\u00020\u0010J\u0018\u00100\u001a\u0004\u0018\u00010-2\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010\u001bJ\u0016\u00101\u001a\u00020\u000b2\u0006\u00102\u001a\u00020-H\u0086@Â¢\u0006\u0002\u00103J\u0016\u00104\u001a\u00020\u000b2\u0006\u00102\u001a\u00020-H\u0086@Â¢\u0006\u0002\u00103J\u0016\u00105\u001a\u00020\u000b2\u0006\u00102\u001a\u00020-H\u0086@Â¢\u0006\u0002\u00103J\u0012\u00106\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070!0 J\u001a\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070!0 2\u0006\u00109\u001a\u00020\u0010J\u0018\u0010:\u001a\u0004\u0018\u0001072\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010\u001bJ\u0018\u0010;\u001a\u0004\u0018\u0001072\u0006\u0010<\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010\u001bJ6\u0010=\u001a\u0002072\u0006\u0010>\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020#2\u0006\u00102\u001a\u00020-2\u0006\u0010?\u001a\u00020\u00102\u0006\u0010@\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010AJ\u001e\u0010B\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010C\u001a\u00020DH\u0086@Â¢\u0006\u0002\u0010EJ&\u0010F\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010G\u001a\u00020\u00102\u0006\u0010H\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010IJ\u001a\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K0!0 2\u0006\u00109\u001a\u00020\u0010J\u0016\u0010L\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020KH\u0086@Â¢\u0006\u0002\u0010NJ\u0016\u0010O\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020KH\u0086@Â¢\u0006\u0002\u0010NJ\u0016\u0010P\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020KH\u0086@Â¢\u0006\u0002\u0010NJ\u001a\u0010Q\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0!0 2\u0006\u0010?\u001a\u00020\u0010J\u0012\u0010S\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020R0!0 J\u001e\u0010T\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u00102\u0006\u0010C\u001a\u00020VH\u0086@Â¢\u0006\u0002\u0010WJ\u001e\u0010X\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u00102\u0006\u0010Z\u001a\u00020[H\u0086@Â¢\u0006\u0002\u0010\\J\u0012\u0010]\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0!0 J\u001a\u0010_\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020^0!0 2\u0006\u00109\u001a\u00020\u0010J\u0018\u0010`\u001a\u0004\u0018\u00010^2\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010\u001bJ\u0016\u0010a\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020^H\u0086@Â¢\u0006\u0002\u0010cJ\u0012\u0010d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020e0!0 J\u0016\u0010f\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020eH\u0086@Â¢\u0006\u0002\u0010hJ\u0016\u0010i\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020eH\u0086@Â¢\u0006\u0002\u0010hJ\u0016\u0010j\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020eH\u0086@Â¢\u0006\u0002\u0010hJ\u001e\u0010k\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u00102\u0006\u0010l\u001a\u00020mH\u0086@Â¢\u0006\u0002\u0010nJ\u0012\u0010o\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020p0!0 J\u0016\u0010q\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020pH\u0086@Â¢\u0006\u0002\u0010sJ\u0016\u0010t\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020pH\u0086@Â¢\u0006\u0002\u0010sJ\u0016\u0010u\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020pH\u0086@Â¢\u0006\u0002\u0010sJ\u0012\u0010v\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020w0!0 J\u0016\u0010x\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020wH\u0086@Â¢\u0006\u0002\u0010zJ\u0016\u0010{\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020wH\u0086@Â¢\u0006\u0002\u0010zJ\u0016\u0010|\u001a\u00020\u000b2\u0006\u0010y\u001a\u00020wH\u0086@Â¢\u0006\u0002\u0010zJ\u0012\u0010}\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020~0!0 J\u0016\u0010\u007f\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0010H\u0086@Â¢\u0006\u0002\u0010\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004Â¢\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005Â¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tÂ¨\u0006\u0081\u0001"},
   d2 = {"Lcom/medq/app/data/repository/MedQRepository;", "", "db", "Lcom/medq/app/data/local/MedQDatabase;", "dataStore", "Lcom/medq/app/data/local/DataStoreManager;", "<init>", "(Lcom/medq/app/data/local/MedQDatabase;Lcom/medq/app/data/local/DataStoreManager;)V", "getDataStore", "()Lcom/medq/app/data/local/DataStoreManager;", "ensureInitialized", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "login", "Lcom/medq/app/data/model/User;", "emailOrPhone", "", "role", "Lcom/medq/app/data/model/UserRole;", "(Ljava/lang/String;Lcom/medq/app/data/model/UserRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "registerUser", "name", "email", "phone", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/medq/app/data/model/UserRole;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getUserById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateUser", "user", "(Lcom/medq/app/data/model/User;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllPatients", "Lkotlinx/coroutines/flow/Flow;", "", "getAllCenters", "Lcom/medq/app/data/model/DiagnosticCenter;", "getAllCentersList", "insertCenters", "centers", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "addCenter", "center", "(Lcom/medq/app/data/model/DiagnosticCenter;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCenterById", "getAllTests", "Lcom/medq/app/data/model/DiagnosticTest;", "getTestsForCenter", "centerId", "getTestById", "addTest", "test", "(Lcom/medq/app/data/model/DiagnosticTest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTest", "deleteTest", "getAllAppointments", "Lcom/medq/app/data/model/Appointment;", "getAppointmentsForPatient", "patientId", "getAppointmentById", "getAppointmentByReference", "ref", "bookAppointment", "patient", "date", "timeSlot", "(Lcom/medq/app/data/model/User;Lcom/medq/app/data/model/DiagnosticCenter;Lcom/medq/app/data/model/DiagnosticTest;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateAppointmentStatus", "status", "Lcom/medq/app/data/model/AppointmentStatus;", "(Ljava/lang/String;Lcom/medq/app/data/model/AppointmentStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rescheduleAppointment", "newDate", "newTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMedicinesForPatient", "Lcom/medq/app/data/model/Medicine;", "addMedicine", "medicine", "(Lcom/medq/app/data/model/Medicine;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateMedicine", "deleteMedicine", "getDosesForDate", "Lcom/medq/app/data/model/MedicineDose;", "getAllDoses", "updateDoseStatus", "doseId", "Lcom/medq/app/data/model/DoseStatus;", "(Ljava/lang/String;Lcom/medq/app/data/model/DoseStatus;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setMedicineTakenToday", "medicineId", "taken", "", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllReports", "Lcom/medq/app/data/model/Report;", "getReportsForPatient", "getReportById", "updateReport", "report", "(Lcom/medq/app/data/model/Report;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllInventoryItems", "Lcom/medq/app/data/model/InventoryItem;", "addInventoryItem", "item", "(Lcom/medq/app/data/model/InventoryItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateInventoryItem", "deleteInventoryItem", "updateInventoryQuantity", "quantity", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllDepartments", "Lcom/medq/app/data/model/Department;", "addDepartment", "department", "(Lcom/medq/app/data/model/Department;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDepartment", "deleteDepartment", "getAllStaff", "Lcom/medq/app/data/model/StaffMember;", "addStaff", "staff", "(Lcom/medq/app/data/model/StaffMember;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateStaff", "deleteStaff", "getAllNotifications", "Lcom/medq/app/data/model/NotificationItem;", "markNotificationAsRead", "Companion", "app_release"}
)
@StabilityInferred(
   parameters = 0
)
public final class MedQRepository {
   @NotNull
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   @NotNull
   private final MedQDatabase db;
   @NotNull
   private final DataStoreManager dataStore;
   public static final int $stable;
   @Nullable
   private static volatile MedQRepository INSTANCE;

   public MedQRepository(@NotNull MedQDatabase db, @NotNull DataStoreManager dataStore) {
      Intrinsics.checkNotNullParameter(db, "db");
      Intrinsics.checkNotNullParameter(dataStore, "dataStore");
      super();
      this.db = db;
      this.dataStore = dataStore;
   }

   @NotNull
   public final DataStoreManager getDataStore() {
      return this.dataStore;
   }

   @Nullable
   public final Object ensureInitialized(@NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         Object L$0;
         int label;

         public final Object invokeSuspend(Object $result) {
            User user;
            Object var4;
            UserDao var10000;
            label35: {
               var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               switch (this.label) {
                  case 0:
                     ResultKt.throwOnFailure($result);
                     var10000 = MedQRepository.this.db.userDao();
                     Continuation var10002 = (Continuation)this;
                     this.label = 1;
                     var10000 = var10000.getUserById("P00124", var10002);
                     if (var10000 == var4) {
                        return var4;
                     }
                     break;
                  case 1:
                     ResultKt.throwOnFailure($result);
                     var10000 = $result;
                     break;
                  case 2:
                     user = (User)this.L$0;
                     ResultKt.throwOnFailure($result);
                     var10000 = (UserDao)$result;
                     break label35;
                  case 3:
                     ResultKt.throwOnFailure($result);
                     return Unit.INSTANCE;
                  default:
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               user = (User)var10000;
               DiagnosticDao var7 = MedQRepository.this.db.diagnosticDao();
               Continuation var10001 = (Continuation)this;
               this.L$0 = user;
               this.label = 2;
               var10000 = (UserDao)var7.getAllCentersList(var10001);
               if (var10000 == var4) {
                  return var4;
               }
            }

            List centers = (List)var10000;
            if (user == null || centers.isEmpty()) {
               SampleDataSeeder var8 = SampleDataSeeder.INSTANCE;
               MedQDatabase var9 = MedQRepository.this.db;
               Continuation var10 = (Continuation)this;
               this.L$0 = null;
               this.label = 3;
               if (var8.seedSampleData(var9, var10) == var4) {
                  return var4;
               }
            }

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object login(@NotNull final String emailOrPhone, @NotNull final UserRole role, @NotNull Continuation<? super User> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super User>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            UserDao var9;
            label175: {
               label176: {
                  label177: {
                     label178: {
                        label138: {
                           Object var3;
                           label139: {
                              label119: {
                                 var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 switch (this.label) {
                                    case 0:
                                       ResultKt.throwOnFailure($result);
                                       MedQRepository var10 = MedQRepository.this;
                                       Continuation var10001 = (Continuation)this;
                                       this.label = 1;
                                       if (var10.ensureInitialized(var10001) == var3) {
                                          return var3;
                                       }
                                       break;
                                    case 1:
                                       ResultKt.throwOnFailure($result);
                                       break;
                                    case 2:
                                       ResultKt.throwOnFailure($result);
                                       var9 = (UserDao)$result;
                                       break label175;
                                    case 3:
                                       ResultKt.throwOnFailure($result);
                                       var9 = $result;
                                       break label119;
                                    case 4:
                                       ResultKt.throwOnFailure($result);
                                       var9 = $result;
                                       break label176;
                                    case 5:
                                       ResultKt.throwOnFailure($result);
                                       var9 = $result;
                                       break label177;
                                    case 6:
                                       ResultKt.throwOnFailure($result);
                                       var9 = $result;
                                       break label139;
                                    case 7:
                                       ResultKt.throwOnFailure($result);
                                       var9 = $result;
                                       break label178;
                                    case 8:
                                       ResultKt.throwOnFailure($result);
                                       var9 = $result;
                                       break label138;
                                    default:
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 String var11 = StringsKt.trim((CharSequence)emailOrPhone).toString().toLowerCase(Locale.ROOT);
                                 Intrinsics.checkNotNullExpressionValue(var11, "toLowerCase(...)");
                                 String query = var11;
                                 switch (null.WhenMappings.$EnumSwitchMapping$0[role.ordinal()]) {
                                    case 1:
                                       if (((CharSequence)query).length() == 0 || StringsKt.contains$default((CharSequence)query, (CharSequence)"patient", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)query, (CharSequence)"aarav", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)query, (CharSequence)"bronislaw", false, 2, (Object)null)) {
                                          UserDao var19 = MedQRepository.this.db.userDao();
                                          Continuation var25 = (Continuation)this;
                                          this.label = 2;
                                          var9 = (UserDao)var19.getUserById("P00124", var25);
                                          if (var9 == var3) {
                                             return var3;
                                          }
                                          break label175;
                                       }

                                       UserDao var17 = MedQRepository.this.db.userDao();
                                       Continuation var23 = (Continuation)this;
                                       this.label = 3;
                                       var9 = var17.getUserByEmail(query, var23);
                                       if (var9 == var3) {
                                          return var3;
                                       }
                                       break;
                                    case 2:
                                       if (((CharSequence)query).length() == 0 || StringsKt.contains$default((CharSequence)query, (CharSequence)"hospital", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)query, (CharSequence)"mehta", false, 2, (Object)null)) {
                                          UserDao var16 = MedQRepository.this.db.userDao();
                                          Continuation var22 = (Continuation)this;
                                          this.label = 5;
                                          var9 = var16.getUserById("H001", var22);
                                          if (var9 == var3) {
                                             return var3;
                                          }
                                          break label177;
                                       }

                                       UserDao var14 = MedQRepository.this.db.userDao();
                                       Continuation var20 = (Continuation)this;
                                       this.label = 6;
                                       var9 = var14.getUserByEmail(query, var20);
                                       if (var9 == var3) {
                                          return var3;
                                       }
                                       break label139;
                                    case 3:
                                       UserDao var12 = MedQRepository.this.db.userDao();
                                       Continuation var10002 = (Continuation)this;
                                       this.label = 8;
                                       var9 = var12.getUserById("A001", var10002);
                                       if (var9 == var3) {
                                          return var3;
                                       }
                                       break label138;
                                    default:
                                       throw new NoWhenBranchMatchedException();
                                 }
                              }

                              var13 = (User)var9;
                              if (var13 != null) {
                                 return var13;
                              }

                              var9 = MedQRepository.this.db.userDao();
                              Continuation var24 = (Continuation)this;
                              this.label = 4;
                              var9 = var9.getUserById("P00124", var24);
                              if (var9 == var3) {
                                 return var3;
                              }
                              break label176;
                           }

                           var13 = (User)var9;
                           if (var13 != null) {
                              return var13;
                           }

                           var9 = MedQRepository.this.db.userDao();
                           Continuation var21 = (Continuation)this;
                           this.label = 7;
                           var9 = var9.getUserById("H001", var21);
                           if (var9 == var3) {
                              return var3;
                           }
                           break label178;
                        }

                        var13 = (User)var9;
                        return var13;
                     }

                     var13 = (User)var9;
                     return var13;
                  }

                  var13 = (User)var9;
                  return var13;
               }

               var13 = (User)var9;
               return var13;
            }

            var13 = (User)var9;
            return var13;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super User> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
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
      }, $completion);
   }

   @Nullable
   public final Object registerUser(@NotNull final String name, @NotNull final String email, @NotNull final String phone, @NotNull final UserRole role, @NotNull Continuation<? super User> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super User>, Object>((Continuation)null) {
         Object L$0;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            User user;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  String newId = role == UserRole.PATIENT ? "P" + StringsKt.takeLast(String.valueOf(System.currentTimeMillis()), 5) : "H" + StringsKt.takeLast(String.valueOf(System.currentTimeMillis()), 5);
                  user = new User(newId, name, email, phone, role, (String)null, (String)null, (String)null, (String)null, 0, (String)null, 2016, (DefaultConstructorMarker)null);
                  UserDao var10000 = MedQRepository.this.db.userDao();
                  Continuation var10002 = (Continuation)this;
                  this.L$0 = user;
                  this.label = 1;
                  if (var10000.insertUser(user, var10002) == var4) {
                     return var4;
                  }
                  break;
               case 1:
                  user = (User)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return user;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super User> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object getUserById(@NotNull final String id, @NotNull Continuation<? super User> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super User>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.userDao();
                  String var10001 = id;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = (UserDao)var10000.getUserById(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (UserDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super User> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object updateUser(@NotNull final User user, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  UserDao var10000 = MedQRepository.this.db.userDao();
                  User var10001 = user;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateUser(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<User>> getAllPatients() {
      return this.db.userDao().getAllPatients();
   }

   @NotNull
   public final Flow<List<DiagnosticCenter>> getAllCenters() {
      return this.db.diagnosticDao().getAllCenters();
   }

   @Nullable
   public final Object getAllCentersList(@NotNull Continuation<? super List<DiagnosticCenter>> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super List<? extends DiagnosticCenter>>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.diagnosticDao();
                  Continuation var10001 = (Continuation)this;
                  this.label = 1;
                  var10000 = (DiagnosticDao)var10000.getAllCentersList(var10001);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (DiagnosticDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super List<DiagnosticCenter>> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object insertCenters(@NotNull final List<DiagnosticCenter> centers, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DiagnosticDao var10000 = MedQRepository.this.db.diagnosticDao();
                  List var10001 = centers;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertCenters(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object addCenter(@NotNull final DiagnosticCenter center, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DiagnosticDao var10000 = MedQRepository.this.db.diagnosticDao();
                  DiagnosticCenter var10001 = center;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertCenter(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object getCenterById(@NotNull final String id, @NotNull Continuation<? super DiagnosticCenter> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DiagnosticCenter>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.diagnosticDao();
                  String var10001 = id;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = (DiagnosticDao)var10000.getCenterById(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (DiagnosticDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DiagnosticCenter> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @NotNull
   public final Flow<List<DiagnosticTest>> getAllTests() {
      return this.db.diagnosticDao().getAllTests();
   }

   @NotNull
   public final Flow<List<DiagnosticTest>> getTestsForCenter(@NotNull String centerId) {
      Intrinsics.checkNotNullParameter(centerId, "centerId");
      return this.db.diagnosticDao().getTestsForCenter(centerId);
   }

   @Nullable
   public final Object getTestById(@NotNull final String id, @NotNull Continuation<? super DiagnosticTest> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super DiagnosticTest>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.diagnosticDao();
                  String var10001 = id;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = (DiagnosticDao)var10000.getTestById(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (DiagnosticDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super DiagnosticTest> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object addTest(@NotNull final DiagnosticTest test, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DiagnosticDao var10000 = MedQRepository.this.db.diagnosticDao();
                  DiagnosticTest var10001 = test;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertTest(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object updateTest(@NotNull final DiagnosticTest test, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DiagnosticDao var10000 = MedQRepository.this.db.diagnosticDao();
                  DiagnosticTest var10001 = test;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateTest(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object deleteTest(@NotNull final DiagnosticTest test, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  DiagnosticDao var10000 = MedQRepository.this.db.diagnosticDao();
                  DiagnosticTest var10001 = test;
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

            return Unit.INSTANCE;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<Appointment>> getAllAppointments() {
      return this.db.appointmentDao().getAllAppointments();
   }

   @NotNull
   public final Flow<List<Appointment>> getAppointmentsForPatient(@NotNull String patientId) {
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      return this.db.appointmentDao().getAppointmentsForPatient(patientId);
   }

   @Nullable
   public final Object getAppointmentById(@NotNull final String id, @NotNull Continuation<? super Appointment> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Appointment>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.appointmentDao();
                  String var10001 = id;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = (AppointmentDao)var10000.getAppointmentById(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (AppointmentDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Appointment> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object getAppointmentByReference(@NotNull final String ref, @NotNull Continuation<? super Appointment> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Appointment>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.appointmentDao();
                  String var10001 = ref;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = (AppointmentDao)var10000.getAppointmentByReference(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (AppointmentDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Appointment> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object bookAppointment(@NotNull final User patient, @NotNull final DiagnosticCenter center, @NotNull final DiagnosticTest test, @NotNull final String date, @NotNull final String timeSlot, @NotNull Continuation<? super Appointment> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Appointment>, Object>((Continuation)null) {
         Object L$0;
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Appointment apt;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  IntRange var10000 = new IntRange(100000, 999999);
                  String bookingRef = "MQT" + RangesKt.random(var10000, (Random)Random.Default);
                  String var10002 = UUID.randomUUID().toString();
                  Intrinsics.checkNotNullExpressionValue(var10002, "toString(...)");
                  apt = new Appointment("apt_" + StringsKt.take(var10002, 8), bookingRef, patient.getId(), patient.getName(), patient.getPhone(), center.getId(), center.getName(), center.getAddress(), test.getId(), test.getName(), test.getCategory(), date, timeSlot, AppointmentStatus.CONFIRMED, "Paid (â‚¹" + (int)test.getPrice() + ")", test.getPrice(), "Scheduled via MedQ App", (String)null, 131072, (DefaultConstructorMarker)null);
                  AppointmentDao var6 = MedQRepository.this.db.appointmentDao();
                  Continuation var8 = (Continuation)this;
                  this.L$0 = apt;
                  this.label = 1;
                  if (var6.insertAppointment(apt, var8) == var5) {
                     return var5;
                  }
                  break;
               case 1:
                  apt = (Appointment)this.L$0;
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  apt = (Appointment)this.L$0;
                  ResultKt.throwOnFailure($result);
                  return apt;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            NotificationItem notification = new NotificationItem("notif_" + System.currentTimeMillis(), "Booking Confirmed: " + test.getName(), "Your appointment at " + center.getName() + " is confirmed for " + date + " at " + timeSlot + ".", NotificationType.APPOINTMENT, "Just now", false, apt.getId(), 32, (DefaultConstructorMarker)null);
            NotificationDao var7 = MedQRepository.this.db.notificationDao();
            Continuation var9 = (Continuation)this;
            this.L$0 = apt;
            this.label = 2;
            if (var7.insertNotification(notification, var9) == var5) {
               return var5;
            } else {
               return apt;
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Appointment> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object updateAppointmentStatus(@NotNull final String id, @NotNull final AppointmentStatus status, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  AppointmentDao var10000 = MedQRepository.this.db.appointmentDao();
                  String var10001 = id;
                  AppointmentStatus var10002 = status;
                  Continuation var10003 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateStatus(var10001, var10002, var10003) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object rescheduleAppointment(@NotNull final String id, @NotNull final String newDate, @NotNull final String newTime, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  AppointmentDao var10000 = MedQRepository.this.db.appointmentDao();
                  String var10001 = id;
                  String var10002 = newDate;
                  String var10003 = newTime;
                  Continuation var10004 = (Continuation)this;
                  this.label = 1;
                  if (var10000.rescheduleAppointment(var10001, var10002, var10003, var10004) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<Medicine>> getMedicinesForPatient(@NotNull String patientId) {
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      return this.db.medicineDao().getMedicinesForPatient(patientId);
   }

   @Nullable
   public final Object addMedicine(@NotNull final Medicine medicine, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MedicineDao var10000 = MedQRepository.this.db.medicineDao();
                  Medicine var10001 = medicine;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertMedicine(var10001, var10002) == var3) {
                     return var3;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  break;
               case 2:
                  ResultKt.throwOnFailure($result);
                  return Unit.INSTANCE;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            String var5 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(var5, "toString(...)");
            MedicineDose dose1 = new MedicineDose("dose_" + StringsKt.take(var5, 8), medicine.getId(), medicine.getName(), medicine.getDosage(), medicine.getInstructions(), medicine.getStartDate(), medicine.getTimeOfDay(), DoseStatus.SCHEDULED);
            MedicineDao var4 = MedQRepository.this.db.medicineDao();
            Continuation var6 = (Continuation)this;
            this.label = 2;
            if (var4.insertDose(dose1, var6) == var3) {
               return var3;
            } else {
               return Unit.INSTANCE;
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object updateMedicine(@NotNull final Medicine medicine, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MedicineDao var10000 = MedQRepository.this.db.medicineDao();
                  Medicine var10001 = medicine;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateMedicine(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object deleteMedicine(@NotNull final Medicine medicine, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MedicineDao var10000 = MedQRepository.this.db.medicineDao();
                  Medicine var10001 = medicine;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.deleteMedicine(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<MedicineDose>> getDosesForDate(@NotNull String date) {
      Intrinsics.checkNotNullParameter(date, "date");
      return this.db.medicineDao().getDosesForDate(date);
   }

   @NotNull
   public final Flow<List<MedicineDose>> getAllDoses() {
      return this.db.medicineDao().getAllDoses();
   }

   @Nullable
   public final Object updateDoseStatus(@NotNull final String doseId, @NotNull final DoseStatus status, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MedicineDao var10000 = MedQRepository.this.db.medicineDao();
                  String var10001 = doseId;
                  DoseStatus var10002 = status;
                  Continuation var10003 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateDoseStatus(var10001, var10002, var10003) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object setMedicineTakenToday(@NotNull final String medicineId, final boolean taken, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  MedicineDao var10000 = MedQRepository.this.db.medicineDao();
                  String var10001 = medicineId;
                  boolean var10002 = taken;
                  Continuation var10003 = (Continuation)this;
                  this.label = 1;
                  if (var10000.setMedicineTakenToday(var10001, var10002, var10003) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<Report>> getAllReports() {
      return this.db.reportDao().getAllReports();
   }

   @NotNull
   public final Flow<List<Report>> getReportsForPatient(@NotNull String patientId) {
      Intrinsics.checkNotNullParameter(patientId, "patientId");
      return this.db.reportDao().getReportsForPatient(patientId);
   }

   @Nullable
   public final Object getReportById(@NotNull final String id, @NotNull Continuation<? super Report> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Report>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            Object var10000;
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  var10000 = MedQRepository.this.db.reportDao();
                  String var10001 = id;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  var10000 = (ReportDao)var10000.getReportById(var10001, var10002);
                  if (var10000 == var2) {
                     return var2;
                  }
                  break;
               case 1:
                  ResultKt.throwOnFailure($result);
                  var10000 = (ReportDao)$result;
                  break;
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            return var10000;
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super Report> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   @Nullable
   public final Object updateReport(@NotNull final Report report, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  ReportDao var10000 = MedQRepository.this.db.reportDao();
                  Report var10001 = report;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateReport(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<InventoryItem>> getAllInventoryItems() {
      return this.db.inventoryDao().getAllItems();
   }

   @Nullable
   public final Object addInventoryItem(@NotNull final InventoryItem item, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  InventoryDao var10000 = MedQRepository.this.db.inventoryDao();
                  InventoryItem var10001 = item;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertItem(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object updateInventoryItem(@NotNull final InventoryItem item, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  InventoryDao var10000 = MedQRepository.this.db.inventoryDao();
                  InventoryItem var10001 = item;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateItem(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object deleteInventoryItem(@NotNull final InventoryItem item, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  InventoryDao var10000 = MedQRepository.this.db.inventoryDao();
                  InventoryItem var10001 = item;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.deleteItem(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object updateInventoryQuantity(@NotNull final String id, final int quantity, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  InventoryDao var10000 = MedQRepository.this.db.inventoryDao();
                  String var10001 = id;
                  int var10002 = quantity;
                  Continuation var10003 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateQuantity(var10001, var10002, var10003) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<Department>> getAllDepartments() {
      return this.db.hospitalAdminDao().getAllDepartments();
   }

   @Nullable
   public final Object addDepartment(@NotNull final Department department, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  HospitalAdminDao var10000 = MedQRepository.this.db.hospitalAdminDao();
                  Department var10001 = department;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertDepartment(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object updateDepartment(@NotNull final Department department, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  HospitalAdminDao var10000 = MedQRepository.this.db.hospitalAdminDao();
                  Department var10001 = department;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateDepartment(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object deleteDepartment(@NotNull final Department department, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  HospitalAdminDao var10000 = MedQRepository.this.db.hospitalAdminDao();
                  Department var10001 = department;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.deleteDepartment(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<StaffMember>> getAllStaff() {
      return this.db.hospitalAdminDao().getAllStaff();
   }

   @Nullable
   public final Object addStaff(@NotNull final StaffMember staff, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  HospitalAdminDao var10000 = MedQRepository.this.db.hospitalAdminDao();
                  StaffMember var10001 = staff;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.insertStaff(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object updateStaff(@NotNull final StaffMember staff, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  HospitalAdminDao var10000 = MedQRepository.this.db.hospitalAdminDao();
                  StaffMember var10001 = staff;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.updateStaff(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @Nullable
   public final Object deleteStaff(@NotNull final StaffMember staff, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  HospitalAdminDao var10000 = MedQRepository.this.db.hospitalAdminDao();
                  StaffMember var10001 = staff;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.deleteStaff(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   @NotNull
   public final Flow<List<NotificationItem>> getAllNotifications() {
      return this.db.notificationDao().getAllNotifications();
   }

   @Nullable
   public final Object markNotificationAsRead(@NotNull final String id, @NotNull Continuation<? super Unit> $completion) {
      Object var10000 = BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super Unit>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            Object var2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  NotificationDao var10000 = MedQRepository.this.db.notificationDao();
                  String var10001 = id;
                  Continuation var10002 = (Continuation)this;
                  this.label = 1;
                  if (var10000.markAsRead(var10001, var10002) == var2) {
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
      }, $completion);
      return var10000 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var10000 : Unit.INSTANCE;
   }

   // $FF: synthetic method
   public static final MedQRepository access$getINSTANCE$cp() {
      return INSTANCE;
   }

   // $FF: synthetic method
   public static final void access$setINSTANCE$cp(MedQRepository var0) {
      INSTANCE = var0;
   }

   static {
      $stable = DataStoreManager.$stable;
   }

   V", "INSTANCE", "Lcom/medq/app/data/repository/MedQRepository;", "getInstance", "context", "Landroid/content/Context;", "app_release"}
   )
   public static final class Companion {
      private Companion() {
      }

      @NotNull
      public final MedQRepository getInstance(@NotNull Context param1) {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker $constructor_marker) {
         this();
      }
   }
}

