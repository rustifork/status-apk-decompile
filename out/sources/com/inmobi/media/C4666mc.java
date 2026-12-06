package com.inmobi.media;

import android.content.Context;
import android.location.Criteria;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Build;
import android.os.Bundle;
import android.os.HandlerThread;
import android.provider.Settings;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: renamed from: com.inmobi.media.mc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes13.dex */
public final class C4666mc implements LocationListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C4666mc f6575a = new C4666mc();
    public static final LocationManager b;
    public static final HandlerThread c;
    public static GoogleApiClient d;
    public static final String e;
    public static boolean f;
    public static final Mutex g;

    static {
        HandlerThread handlerThread = new HandlerThread("LThread");
        c = handlerThread;
        e = "mc";
        g = MutexKt.Mutex$default(false, 1, null);
        AbstractC4547i7.a(handlerThread, "LThread");
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            Object systemService = context.getSystemService(FirebaseAnalytics.Param.LOCATION);
            b = systemService instanceof LocationManager ? (LocationManager) systemService : null;
        }
    }

    public static Location c() {
        try {
            Context context = AbstractC4674mk.f6581a;
            Intrinsics.checkNotNull(context);
            FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient(context);
            Intrinsics.checkNotNullExpressionValue(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
            Task<Location> lastLocation = fusedLocationProviderClient.getLastLocation();
            Intrinsics.checkNotNullExpressionValue(lastLocation, "getLastLocation(...)");
            return lastLocation.getResult();
        } catch (Exception unused) {
            return null;
        } catch (IncompatibleClassChangeError e2) {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String str = "Handling getLocationFromGoogleApiClient encountered an unexpected error. " + e2;
            return null;
        }
    }

    public static boolean d() {
        try {
            if (Og.a(AbstractC4674mk.f6581a, "android.permission.ACCESS_FINE_LOCATION")) {
                return true;
            }
            return Og.a(AbstractC4674mk.f6581a, "android.permission.ACCESS_COARSE_LOCATION");
        } catch (Exception unused) {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            return false;
        }
    }

    public static boolean e() {
        int i;
        Context context = AbstractC4674mk.f6581a;
        if (context == null) {
            return false;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            LocationManager locationManager = b;
            return locationManager != null && locationManager.isLocationEnabled();
        }
        try {
            i = Settings.Secure.getInt(context.getContentResolver(), "location_mode");
        } catch (Settings.SettingNotFoundException unused) {
            i = 0;
        }
        return i != 0;
    }

    public static boolean f() {
        try {
            Reflection.getOrCreateKotlinClass(GoogleApiClient.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(FusedLocationProviderClient.class).getSimpleName();
            Reflection.getOrCreateKotlinClass(LocationServices.class).getSimpleName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ContinuationImpl continuationImpl) {
        C4636lc c4636lc;
        Mutex mutex;
        if (continuationImpl instanceof C4636lc) {
            c4636lc = (C4636lc) continuationImpl;
            int i = c4636lc.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                c4636lc.d = i - Integer.MIN_VALUE;
            } else {
                c4636lc = new C4636lc(this, continuationImpl);
            }
        }
        Object obj = c4636lc.b;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c4636lc.d;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Mutex mutex2 = g;
            c4636lc.f6552a = mutex2;
            c4636lc.d = 1;
            if (mutex2.lock(null, c4636lc) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex = mutex2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mutex = c4636lc.f6552a;
            ResultKt.throwOnFailure(obj);
        }
        try {
            try {
                C4666mc c4666mc = f6575a;
                if (d() && e()) {
                    c4666mc.b();
                    if (!f()) {
                        a(AbstractC4674mk.f6581a);
                    }
                }
            } catch (Exception e2) {
                String TAG = e;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                String str = "SDK encountered unexpected error in initializing location collection; " + e2.getMessage();
            }
            return Unit.INSTANCE;
        } finally {
            mutex.unlock(null);
        }
    }

    public final void b() {
        LocationManager locationManager = b;
        if (locationManager != null) {
            Criteria criteria = new Criteria();
            criteria.setBearingAccuracy(2);
            criteria.setPowerRequirement(2);
            criteria.setCostAllowed(false);
            String bestProvider = locationManager.getBestProvider(criteria, true);
            if (bestProvider != null) {
                Intrinsics.checkNotNullExpressionValue(e, "TAG");
                String str = "Trying to get location fix. Provider being used:" + bestProvider;
                locationManager.requestSingleUpdate(bestProvider, this, c.getLooper());
            } else {
                String TAG = e;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            }
        }
        Unit unit = Unit.INSTANCE;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        LocationManager locationManager;
        Intrinsics.checkNotNullParameter(location, "location");
        try {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String str = "location changed. ts:" + location.getTime() + " lat:" + location.getLatitude() + ":" + location.getLongitude() + " accu:" + location.getAccuracy();
            if (!d() || (locationManager = b) == null) {
                return;
            }
            locationManager.removeUpdates(this);
        } catch (Exception e2) {
            Lazy lazy = Ba.f5784a;
            U9.a(e2);
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
    }

    public static void a(Context context) {
        try {
            GoogleApiClient googleApiClient = d;
            if (googleApiClient == null) {
                String TAG = e;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                Intrinsics.checkNotNull(context);
                GoogleApiClient googleApiClientBuild = new GoogleApiClient.Builder(context).addConnectionCallbacks(new C4608kc()).addOnConnectionFailedListener(new GoogleApiClient.OnConnectionFailedListener() { // from class: com.inmobi.media.mc$$ExternalSyntheticLambda0
                    @Override // com.google.android.gms.common.api.internal.OnConnectionFailedListener
                    public final void onConnectionFailed(ConnectionResult connectionResult) {
                        C4666mc.a(connectionResult);
                    }
                }).addApi(LocationServices.API).build();
                d = googleApiClientBuild;
                if (googleApiClientBuild != null) {
                    googleApiClientBuild.connect();
                    return;
                }
                return;
            }
            googleApiClient.connect();
        } catch (Exception e2) {
            String TAG2 = e;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            String str = "Error in connecting to GooglePlayServices API : (" + e2.getMessage() + ")";
        }
    }

    public static final void a(ConnectionResult it) {
        Intrinsics.checkNotNullParameter(it, "it");
        f = false;
    }

    public static Location a() {
        Location location;
        Location locationC;
        Location locationA;
        try {
        } catch (Exception e2) {
            e = e2;
            location = null;
        }
        if (e() && d()) {
            locationC = f ? c() : null;
            try {
            } catch (Exception e3) {
                location = locationC;
                e = e3;
                String TAG = e;
                Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
                String str = "SDK encountered unexpected error in getting a location fix; " + e.getMessage();
                locationC = location;
            }
            locationA = (b == null || !Og.a(AbstractC4674mk.f6581a, "android.permission.ACCESS_COARSE_LOCATION")) ? null : a(2, 2);
        } else {
            locationC = null;
            locationA = null;
        }
        if (locationC == null && locationA == null) {
            String TAG2 = e;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            return null;
        }
        return a(locationC, locationA);
    }

    public static Location a(Location location, Location location2) {
        if (location == null) {
            String TAG = e;
            Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
            String str = "Location info provided by Android Api client:" + location2 + " ts : " + (location2 != null ? Long.valueOf(location2.getTime()) : null);
            return location2;
        }
        if (location2 == null) {
            String TAG2 = e;
            Intrinsics.checkNotNullExpressionValue(TAG2, "TAG");
            String str2 = "Location info provided by Google Api client:" + location + " ts : " + location.getTime();
            return location;
        }
        long time = location.getTime() - location2.getTime();
        boolean z = time > UnityAdsConstants.Timeout.INIT_TIMEOUT_MS;
        boolean z2 = time < -120000;
        boolean z3 = time > 0;
        if (z) {
            String TAG3 = e;
            Intrinsics.checkNotNullExpressionValue(TAG3, "TAG");
            String str3 = "Location info provided by Google Api client:" + location + " ts : " + location.getTime();
            return location;
        }
        if (z2) {
            String TAG4 = e;
            Intrinsics.checkNotNullExpressionValue(TAG4, "TAG");
            String str4 = "Location info provided by Android Api client:" + location2 + " ts : " + location2.getTime();
            return location2;
        }
        int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
        boolean z4 = accuracy > 0;
        boolean z5 = accuracy < 0;
        boolean z6 = accuracy > 200;
        if (!z5 && (!z3 || (z4 && z6))) {
            String TAG5 = e;
            Intrinsics.checkNotNullExpressionValue(TAG5, "TAG");
            String str5 = "Location info provided by Android Api client:" + location2 + " ts : " + location2.getTime();
            return location2;
        }
        String TAG6 = e;
        Intrinsics.checkNotNullExpressionValue(TAG6, "TAG");
        String str6 = "Location info provided by Google Api client:" + location + " ts : " + location.getTime();
        return location;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056 A[PHI: r3
      0x0056: PHI (r3v4 android.location.Location) = 
      (r3v3 android.location.Location)
      (r3v3 android.location.Location)
      (r3v3 android.location.Location)
      (r3v6 android.location.Location)
     binds: [B:33:0x0056, B:17:0x0047, B:19:0x004d, B:21:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Location a(int i, int i2) {
        String bestProvider;
        Location lastKnownLocation;
        LocationManager locationManager;
        Criteria criteria = new Criteria();
        criteria.setAccuracy(i);
        criteria.setPowerRequirement(i2);
        criteria.setCostAllowed(false);
        LocationManager locationManager2 = b;
        Location lastKnownLocation2 = null;
        if (locationManager2 != null && (bestProvider = locationManager2.getBestProvider(criteria, true)) != null) {
            try {
                lastKnownLocation = locationManager2.getLastKnownLocation(bestProvider);
            } catch (Exception unused) {
                lastKnownLocation = null;
            }
            if (lastKnownLocation != null || i == 1) {
                lastKnownLocation2 = lastKnownLocation;
            } else {
                LocationManager locationManager3 = b;
                if (locationManager3 != null) {
                    Intrinsics.checkNotNull(locationManager3);
                    List<String> providers = locationManager3.getProviders(true);
                    Intrinsics.checkNotNullExpressionValue(providers, "getProviders(...)");
                    int size = providers.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i3 = size - 1;
                            String str = providers.get(size);
                            try {
                                locationManager = b;
                            } catch (Exception unused2) {
                            }
                            if (locationManager != null && locationManager.isProviderEnabled(str)) {
                                try {
                                    lastKnownLocation2 = locationManager.getLastKnownLocation(str);
                                } catch (SecurityException unused3) {
                                }
                                if (lastKnownLocation2 != null) {
                                    break;
                                }
                            } else {
                                if (i3 < 0) {
                                    break;
                                }
                                size = i3;
                            }
                        }
                    }
                }
            }
        }
        String TAG = e;
        Intrinsics.checkNotNullExpressionValue(TAG, "TAG");
        String str2 = "Location info provided by Location manager:" + (lastKnownLocation2 != null);
        return lastKnownLocation2;
    }

    public static HashMap a(Location location, boolean z, Location location2) {
        HashMap map = new HashMap();
        Context context = AbstractC4674mk.f6581a;
        if (context != null) {
            if (location != null) {
                if (location.getTime() > 0) {
                    map.put("u-ll-ts", Long.valueOf(location.getTime()));
                }
                map.put("u-latlong-accu", a(location));
                map.put("sdk-collected", Integer.valueOf(z ? 1 : 0));
            }
            Oi oi = Kk.f5990a;
            Context context2 = AbstractC4674mk.f6581a;
            String string = null;
            if (context2 != null) {
                Intrinsics.checkNotNullParameter(context2, "context");
                ConcurrentHashMap concurrentHashMap = Db.b;
                Db dbA = Cb.a(context2, "coppa_store");
                Intrinsics.checkNotNullParameter("im_accid", "key");
                string = dbA.f5821a.getString("im_accid", null);
            }
            if (string == null || Kk.a().getLocationEnabled()) {
                map.put("loc-allowed", Integer.valueOf(e() ? 1 : 0));
            }
            if (location2 != null) {
                map.put("u-latlong-accu-fine", a(location2));
                map.put("u-ll-ts-fine", Long.valueOf(location2.getTime()));
            }
            if (e() && d()) {
                if (Og.a(context, "android.permission.ACCESS_COARSE_LOCATION")) {
                    map.put("loc-granularity", "coarse");
                }
            } else {
                map.put("loc-granularity", "none");
                return map;
            }
        }
        return map;
    }

    public static String a(Location location) {
        return location.getLatitude() + com.amazon.a.a.o.b.f.f4369a + location.getLongitude() + com.amazon.a.a.o.b.f.f4369a + ((int) location.getAccuracy());
    }
}
