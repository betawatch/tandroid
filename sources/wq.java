// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wq extends xq {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ ar d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq(ar arVar, Context context) {
        super(arVar);
        this.d = arVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // xq
    public final IntentFilter d() {
        switch (this.c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // xq
    public final int e() {
        Location location;
        boolean z;
        long j;
        Location location2;
        byte b = this.c;
        Object obj = this.e;
        switch (b) {
            case 0:
                if (!((PowerManager) obj).isPowerSaveMode()) {
                    break;
                }
                break;
            default:
                sh8 sh8Var = (sh8) obj;
                tyb tybVar = (tyb) sh8Var.d;
                LocationManager locationManager = (LocationManager) sh8Var.c;
                if (tybVar.a > System.currentTimeMillis()) {
                    z = tybVar.b;
                } else {
                    Context context = (Context) sh8Var.b;
                    Location location3 = null;
                    if (n3h.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                        } catch (Exception e) {
                            Log.d("TwilightManager", "Failed to get last known location", e);
                        }
                        if (locationManager.isProviderEnabled("network")) {
                            location2 = locationManager.getLastKnownLocation("network");
                            location = location2;
                        }
                        location2 = null;
                        location = location2;
                    } else {
                        location = null;
                    }
                    if (n3h.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                location3 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e2) {
                            Log.d("TwilightManager", "Failed to get last known location", e2);
                        }
                    }
                    if (location3 != null && (location == null || location3.getTime() > location.getTime())) {
                        location = location3;
                    }
                    if (location != null) {
                        long currentTimeMillis = System.currentTimeMillis();
                        cbe cbeVar = cbe.d;
                        if (cbeVar == null) {
                            cbeVar = new cbe();
                            cbe.d = cbeVar;
                        }
                        cbe cbeVar2 = cbeVar;
                        cbeVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        cbeVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = cbeVar2.c;
                        long j2 = cbeVar2.b;
                        long j3 = cbeVar2.a;
                        cbeVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = cbeVar2.b;
                        if (j2 == -1 || j3 == -1) {
                            j = currentTimeMillis + 43200000;
                        } else {
                            if (currentTimeMillis > j3) {
                                j2 = j4;
                            } else if (currentTimeMillis > j2) {
                                j2 = j3;
                            }
                            j = j2 + 60000;
                        }
                        tybVar.b = z;
                        tybVar.a = j;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i = Calendar.getInstance().get(11);
                        if (i < 6 || i >= 22) {
                            z = true;
                        }
                    }
                }
                if (!z) {
                    break;
                }
                break;
        }
        return 1;
    }

    @Override // xq
    public final void k() {
        byte b = this.c;
        ar arVar = this.d;
        switch (b) {
            case 0:
                arVar.d(true);
                break;
            default:
                arVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wq(ar arVar, sh8 sh8Var) {
        super(arVar);
        this.d = arVar;
        this.e = sh8Var;
    }
}
