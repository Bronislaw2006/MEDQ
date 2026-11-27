package com.medq.app.data.remote;

import android.location.Location;
import androidx.compose.runtime.internal.StabilityInferred;
import com.medq.app.data.model.DiagnosticCenter;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONObject;

V", "apiKey", "", "getApiKey", "()Ljava/lang/String;", "isConfigured", "", "searchNearbyDiagnosticCentres", "Lcom/medq/app/data/remote/PlacesResult;", "query", "userLocation", "Landroid/location/Location;", "categoryFilter", "(Ljava/lang/String;Landroid/location/Location;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_release"}
)
@StabilityInferred(
   parameters = 1
)
public final class GooglePlacesService {
   @NotNull
   private final String apiKey = "";
   public static final int $stable;

   public GooglePlacesService() {
   }

   @NotNull
   public final String getApiKey() {
      return this.apiKey;
   }

   public final boolean isConfigured() {
      return !StringsKt.isBlank((CharSequence)this.apiKey) && !StringsKt.contains$default((CharSequence)this.apiKey, (CharSequence)"YOUR_API_KEY", false, 2, (Object)null);
   }

   @Nullable
   public final Object searchNearbyDiagnosticCentres(@NotNull final String query, @Nullable final Location userLocation, @NotNull final String categoryFilter, @NotNull Continuation<? super PlacesResult> $completion) {
      return BuildersKt.withContext((CoroutineContext)Dispatchers.getIO(), new Function2<CoroutineScope, Continuation<? super PlacesResult>, Object>((Continuation)null) {
         int label;

         public final Object invokeSuspend(Object $result) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
               case 0:
                  ResultKt.throwOnFailure($result);
                  if (!GooglePlacesService.this.isConfigured()) {
                     return PlacesResult.ApiKeyNotConfigured.INSTANCE;
                  } else {
                     PlacesResult endpoint;
                     try {
                        URL endpoint = new URL("https://places.googleapis.com/v1/places:searchText");
                        URLConnection $this$invokeSuspend_u24lambda_u240 = endpoint.openConnection();
                        Intrinsics.checkNotNull($this$invokeSuspend_u24lambda_u240, "null cannot be cast to non-null type java.net.HttpURLConnection");
                        HttpURLConnection $this$invokeSuspend_u24lambda_u240 = (HttpURLConnection)$this$invokeSuspend_u24lambda_u240;
                        GooglePlacesService var5 = GooglePlacesService.this;
                        int var7 = 0;
                        $this$invokeSuspend_u24lambda_u240.setRequestMethod("POST");
                        $this$invokeSuspend_u24lambda_u240.setDoOutput(true);
                        $this$invokeSuspend_u24lambda_u240.setConnectTimeout(8000);
                        $this$invokeSuspend_u24lambda_u240.setReadTimeout(8000);
                        $this$invokeSuspend_u24lambda_u240.setRequestProperty("Content-Type", "application/json");
                        $this$invokeSuspend_u24lambda_u240.setRequestProperty("X-Goog-Api-Key", var5.getApiKey());
                        $this$invokeSuspend_u24lambda_u240.setRequestProperty("X-Goog-FieldMask", "places.id,places.displayName,places.formattedAddress,places.location,places.rating,places.userRatingCount,places.photos,places.types,places.nationalPhoneNumber");
                        String effectiveQuery = !StringsKt.isBlank((CharSequence)query) && !Intrinsics.areEqual(categoryFilter, "All") ? query + " " + categoryFilter + " diagnostic centre laboratory" : (!StringsKt.isBlank((CharSequence)query) ? query + " diagnostic centre laboratory hospital" : (!Intrinsics.areEqual(categoryFilter, "All") ? categoryFilter + " diagnostic centre laboratory" : "diagnostic centre laboratory hospital"));
                        JSONObject $this$invokeSuspend_u24lambda_u240 = new JSONObject();
                        Location responseString = userLocation;
                        int var9 = 0;
                        $this$invokeSuspend_u24lambda_u240.put("textQuery", effectiveQuery);
                        $this$invokeSuspend_u24lambda_u240.put("pageSize", 10);
                        double lat = responseString != null ? responseString.getLatitude() : 19.076;
                        double lng = responseString != null ? responseString.getLongitude() : 72.8777;
                        JSONObject placeObj = new JSONObject();
                        int var16 = 0;
                        JSONObject $this$invokeSuspend_u24lambda_u243_u24lambda_u242_u24lambda_u241 = new JSONObject();
                        int var19 = 0;
                        $this$invokeSuspend_u24lambda_u243_u24lambda_u242_u24lambda_u241.put("latitude", lat);
                        $this$invokeSuspend_u24lambda_u243_u24lambda_u242_u24lambda_u241.put("longitude", lng);
                        placeObj.put("center", $this$invokeSuspend_u24lambda_u243_u24lambda_u242_u24lambda_u241);
                        placeObj.put("radius", (double)15000.0F);
                        $this$invokeSuspend_u24lambda_u240.put("locationBias", (new JSONObject()).put("circle", placeObj));
                        JSONObject requestJson = $this$invokeSuspend_u24lambda_u240;
                        Closeable responseCode = (Closeable)$this$invokeSuspend_u24lambda_u240.getOutputStream();
                        Throwable var111 = null;

                        try {
                           OutputStream os = (OutputStream)responseCode;
                           var9 = 0;
                           Closeable it = (Closeable)(new OutputStreamWriter(os, "UTF-8"));
                           Throwable var11 = null;

                           try {
                              OutputStreamWriter writer = (OutputStreamWriter)it;
                              int var13 = 0;
                              writer.write(requestJson.toString());
                              writer.flush();
                              Unit i = Unit.INSTANCE;
                           } catch (Throwable var99) {
                              var11 = var99;
                              throw var99;
                           } finally {
                              CloseableKt.closeFinally(it, var11);
                           }

                           Unit os = Unit.INSTANCE;
                        } catch (Throwable var101) {
                           var111 = var101;
                           throw var101;
                        } finally {
                           CloseableKt.closeFinally(responseCode, var111);
                        }

                        int responseCode = $this$invokeSuspend_u24lambda_u240.getResponseCode();
                        PlacesResult var163;
                        if (responseCode == 200) {
                           InputStream isQuotaOrAuth = $this$invokeSuspend_u24lambda_u240.getInputStream();
                           Intrinsics.checkNotNullExpressionValue(isQuotaOrAuth, "getInputStream(...)");
                           Charset placesArray = Charsets.UTF_8;
                           Reader centers = (Reader)(new InputStreamReader(isQuotaOrAuth, placesArray));
                           int allowedTypesxx = 8192;
                           Closeable var115 = (Closeable)(centers instanceof BufferedReader ? (BufferedReader)centers : new BufferedReader(centers, allowedTypesxx));
                           Throwable placesArrayx = null;

                           try {
                              BufferedReader it = (BufferedReader)var115;
                              allowedTypesxx = 0;
                              centers = TextStreamsKt.readText((Reader)it);
                           } catch (Throwable var97) {
                              placesArrayx = var97;
                              throw var97;
                           } finally {
                              CloseableKt.closeFinally(var115, placesArrayx);
                           }

                           JSONObject rootJson = new JSONObject(centers);
                           JSONArray placesArray = rootJson.optJSONArray("places");
                           if (placesArray == null || placesArray.length() == 0) {
                              return new PlacesResult.Success(CollectionsKt.emptyList());
                           }

                           List centers = (List)(new ArrayList());
                           String[] ixxx = new String[]{"hospital", "medical_lab", "health", "doctor", "pharmacy"};
                           Set allowedTypes = SetsKt.setOf(ixxx);
                           int i = 0;

                           for(int var141 = placesArray.length(); i < var141; ++i) {
                              String id;
                              label1478: {
                                 placeObj = placesArray.getJSONObject(i);
                                 id = placeObj.optString("id", "");
                                 JSONObject displayNameObj = placeObj.optJSONObject("displayName");
                                 if (displayNameObj != null) {
                                    var164 = displayNameObj.optString("text");
                                    if (var164 != null) {
                                       break label1478;
                                    }
                                 }

                                 var164 = "Diagnostic Centre";
                              }

                              String name = var164;
                              String address = placeObj.optString("formattedAddress", "Mumbai, India");
                              JSONObject locationObj = placeObj.optJSONObject("location");
                              double lat = locationObj != null ? locationObj.optDouble("latitude", 19.076) : 19.076;
                              double lng = locationObj != null ? locationObj.optDouble("longitude", 72.8777) : 72.8777;
                              double rating = placeObj.optDouble("rating", (double)0.0F);
                              int reviewsCount = placeObj.optInt("userRatingCount", 0);
                              String phone = placeObj.optString("nationalPhoneNumber", "+91 22 4567 8900");
                              JSONArray typesArray = placeObj.optJSONArray("types");
                              boolean isRelevant = false;
                              String[] var31 = new String[]{"All"};
                              List detectedServices = CollectionsKt.mutableListOf(var31);
                              if (typesArray != null) {
                                 int j = 0;

                                 for(int var32 = typesArray.length(); j < var32; ++j) {
                                    String var165 = typesArray.getString(j);
                                    Intrinsics.checkNotNullExpressionValue(var165, "getString(...)");
                                    var165 = var165.toLowerCase(Locale.ROOT);
                                    Intrinsics.checkNotNullExpressionValue(var165, "toLowerCase(...)");
                                    String type = var165;
                                    Iterable $this$any$iv = (Iterable)allowedTypes;
                                    int $i$f$any = 0;
                                    boolean var167;
                                    if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                                       var167 = false;
                                    } else {
                                       Iterator var36 = $this$any$iv.iterator();

                                       while(true) {
                                          if (!var36.hasNext()) {
                                             var167 = false;
                                             break;
                                          }

                                          Object element$iv = var36.next();
                                          String it = (String)element$iv;
                                          int var39 = 0;
                                          if (StringsKt.contains$default((CharSequence)type, (CharSequence)it, false, 2, (Object)null)) {
                                             var167 = true;
                                             break;
                                          }
                                       }
                                    }

                                    if (var167) {
                                       isRelevant = true;
                                    }

                                    if (StringsKt.contains$default((CharSequence)type, (CharSequence)"lab", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)type, (CharSequence)"pathol", false, 2, (Object)null)) {
                                       detectedServices.add("Pathology");
                                    }

                                    if (StringsKt.contains$default((CharSequence)type, (CharSequence)"radiolog", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)type, (CharSequence)"xray", false, 2, (Object)null)) {
                                       detectedServices.add("Radiology");
                                    }

                                    if (StringsKt.contains$default((CharSequence)type, (CharSequence)"imag", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)type, (CharSequence)"scan", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)type, (CharSequence)"mri", false, 2, (Object)null)) {
                                       detectedServices.add("Imaging");
                                    }

                                    if (StringsKt.contains$default((CharSequence)type, (CharSequence)"cardio", false, 2, (Object)null) || StringsKt.contains$default((CharSequence)type, (CharSequence)"heart", false, 2, (Object)null)) {
                                       detectedServices.add("Cardiac");
                                    }
                                 }
                              } else {
                                 isRelevant = true;
                              }

                              if (isRelevant) {
                                 double var168;
                                 if (userLocation != null) {
                                    float[] result = new float[1];
                                    Location.distanceBetween(userLocation.getLatitude(), userLocation.getLongitude(), lat, lng, result);
                                    var168 = (double)Math.round((double)result[0] / (double)1000.0F * (double)10.0F) / (double)10.0F;
                                 } else {
                                    float[] result = new float[1];
                                    Location.distanceBetween(19.076, 72.8777, lat, lng, result);
                                    var168 = (double)Math.round((double)result[0] / (double)1000.0F * (double)10.0F) / (double)10.0F;
                                 }

                                 double distanceKm = var168;
                                 JSONArray photosArray = placeObj.optJSONArray("photos");
                                 String photoUrl = null;
                                 String photoAttribution = null;
                                 if (photosArray != null && photosArray.length() > 0) {
                                    JSONObject firstPhoto = photosArray.getJSONObject(0);
                                    String photoName = firstPhoto.optString("name");
                                    Intrinsics.checkNotNull(photoName);
                                    if (!StringsKt.isBlank((CharSequence)photoName)) {
                                       photoUrl = "https://places.googleapis.com/v1/" + photoName + "/media?key=" + GooglePlacesService.this.getApiKey() + "&maxWidthPx=600";
                                    }

                                    JSONArray authorAttributions = firstPhoto.optJSONArray("authorAttributions");
                                    if (authorAttributions != null && authorAttributions.length() > 0) {
                                       String author = authorAttributions.getJSONObject(0).optString("displayName");
                                       Intrinsics.checkNotNull(author);
                                       if (!StringsKt.isBlank((CharSequence)author)) {
                                          photoAttribution = "Photo: " + author + " (via Google Maps)";
                                       }
                                    }
                                 }

                                 String servicesStr = detectedServices.size() > 1 ? CollectionsKt.joinToString$default((Iterable)CollectionsKt.distinct((Iterable)detectedServices), (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null) : "All, Pathology, Imaging, Radiology, Cardiac";
                                 List var169 = centers;
                                 CharSequence var159 = (CharSequence)id;
                                 Object var10001;
                                 if (StringsKt.isBlank(var159)) {
                                    int authorx = 0;
                                    var10001 = "place_" + i;
                                    var169 = centers;
                                 } else {
                                    var10001 = var159;
                                 }

                                 Intrinsics.checkNotNullExpressionValue(var10001, "ifBlank(...)");
                                 String var170 = (String)var10001;
                                 Intrinsics.checkNotNull(address);
                                 double var10005 = rating > (double)0.0F ? rating : (double)4.0F;
                                 boolean var10007 = false;
                                 boolean var10008 = false;
                                 boolean var10009 = true;
                                 Intrinsics.checkNotNull(phone);
                                 Object var45 = null;
                                 double var52 = var10005;
                                 String var58 = var170;
                                 var169.add(new DiagnosticCenter(var58, name, address, distanceKm, var52, reviewsCount, false, false, true, phone, lat, lng, (String)var45, photoUrl, id, servicesStr, photoAttribution, true));
                              }
                           }

                           int $i$f$sortBy = 0;
                           if (centers.size() > 1) {
                              CollectionsKt.sortWith(centers, new GooglePlacesService$searchNearbyDiagnosticCentres$2$invokeSuspend$$inlined$sortBy$1());
                           }

                           var163 = new PlacesResult.Success(centers);
                        } else {
                           label1499: {
                              InputStream var10000 = $this$invokeSuspend_u24lambda_u240.getErrorStream();
                              if (var10000 != null) {
                                 InputStream centers = var10000;
                                 Charset allowedTypes = Charsets.UTF_8;
                                 Reader ix = (Reader)(new InputStreamReader(centers, allowedTypes));
                                 short $i$f$sortBy = 8192;
                                 Closeable allowedTypesx = (Closeable)(ix instanceof BufferedReader ? (BufferedReader)ix : new BufferedReader(ix, $i$f$sortBy));
                                 Throwable ixx = null;

                                 try {
                                    BufferedReader it = (BufferedReader)allowedTypesx;
                                    int placeObj = 0;
                                    var140 = TextStreamsKt.readText((Reader)it);
                                 } catch (Throwable var95) {
                                    ixx = var95;
                                    throw var95;
                                 } finally {
                                    CloseableKt.closeFinally(allowedTypesx, ixx);
                                 }

                                 if (var140 != null) {
                                    break label1499;
                                 }
                              }

                              String var162 = "";
                           }

                           boolean isQuotaOrAuth = (400 <= responseCode ? responseCode < 404 : false) || responseCode == 429;
                           var163 = new PlacesResult.Error("Places API error (" + responseCode + ")", isQuotaOrAuth);
                        }

                        endpoint = var163;
                     } catch (Exception e) {
                        endpoint = new PlacesResult.Error("Network error discovering live centres: " + e.getLocalizedMessage(), false, 2, (DefaultConstructorMarker)null);
                     }

                     return endpoint;
                  }
               default:
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }

         public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
            return (Continuation)(new <anonymous constructor>($completion));
         }

         public final Object invoke(CoroutineScope p1, Continuation<? super PlacesResult> p2) {
            return ((<undefinedtype>)this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
         }
      }, $completion);
   }

   // $FF: synthetic method
   public static Object searchNearbyDiagnosticCentres$default(GooglePlacesService var0, String var1, Location var2, String var3, Continuation var4, int var5, Object var6) {
      if ((var5 & 4) != 0) {
         var3 = "All";
      }

      return var0.searchNearbyDiagnosticCentres(var1, var2, var3, var4);
   }
}

