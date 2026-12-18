// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yp extends zp {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ cq d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp(cq cqVar, Context context) {
        super(cqVar);
        this.d = cqVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // zp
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

    @Override // zp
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
                e29 e29Var = (e29) obj;
                xwb xwbVar = (xwb) e29Var.d;
                LocationManager locationManager = (LocationManager) e29Var.c;
                if (xwbVar.a > System.currentTimeMillis()) {
                    z = xwbVar.b;
                } else {
                    Context context = (Context) e29Var.b;
                    Location location3 = null;
                    if (thf.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (thf.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        tpc tpcVar = tpc.d;
                        if (tpcVar == null) {
                            tpcVar = new tpc();
                            tpc.d = tpcVar;
                        }
                        tpc tpcVar2 = tpcVar;
                        tpcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        tpcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = tpcVar2.c;
                        long j2 = tpcVar2.b;
                        long j3 = tpcVar2.a;
                        tpcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = tpcVar2.b;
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
                        xwbVar.b = z;
                        xwbVar.a = j;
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

    @Override // zp
    public final void k() {
        byte b = this.c;
        cq cqVar = this.d;
        switch (b) {
            case 0:
                cqVar.d(true);
                break;
            default:
                cqVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yp(cq cqVar, e29 e29Var) {
        super(cqVar);
        this.d = cqVar;
        this.e = e29Var;
    }
}
