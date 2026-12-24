// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class yq extends zq {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ cr d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(cr crVar, Context context) {
        super(crVar);
        this.d = crVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // zq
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

    @Override // zq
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
                xh8 xh8Var = (xh8) obj;
                zyb zybVar = (zyb) xh8Var.d;
                LocationManager locationManager = (LocationManager) xh8Var.c;
                if (zybVar.a > System.currentTimeMillis()) {
                    z = zybVar.b;
                } else {
                    Context context = (Context) xh8Var.b;
                    Location location3 = null;
                    if (gkf.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (gkf.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        yrc yrcVar = yrc.d;
                        if (yrcVar == null) {
                            yrcVar = new yrc();
                            yrc.d = yrcVar;
                        }
                        yrc yrcVar2 = yrcVar;
                        yrcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        yrcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = yrcVar2.c;
                        long j2 = yrcVar2.b;
                        long j3 = yrcVar2.a;
                        yrcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = yrcVar2.b;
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
                        zybVar.b = z;
                        zybVar.a = j;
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

    @Override // zq
    public final void k() {
        byte b = this.c;
        cr crVar = this.d;
        switch (b) {
            case 0:
                crVar.d(true);
                break;
            default:
                crVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yq(cr crVar, xh8 xh8Var) {
        super(crVar);
        this.d = crVar;
        this.e = xh8Var;
    }
}
