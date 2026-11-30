// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class xo extends yo {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ bp d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo(bp bpVar, Context context) {
        super(bpVar);
        this.d = bpVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // yo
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

    @Override // yo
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
                er9 er9Var = (er9) obj;
                oib oibVar = (oib) er9Var.d;
                LocationManager locationManager = (LocationManager) er9Var.c;
                if (oibVar.a > System.currentTimeMillis()) {
                    z = oibVar.b;
                } else {
                    Context context = (Context) er9Var.b;
                    Location location3 = null;
                    if (d0f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (d0f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        pac pacVar = pac.d;
                        if (pacVar == null) {
                            pacVar = new pac();
                            pac.d = pacVar;
                        }
                        pac pacVar2 = pacVar;
                        pacVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        pacVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = pacVar2.c;
                        long j2 = pacVar2.b;
                        long j3 = pacVar2.a;
                        pacVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = pacVar2.b;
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
                        oibVar.b = z;
                        oibVar.a = j;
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

    @Override // yo
    public final void k() {
        byte b = this.c;
        bp bpVar = this.d;
        switch (b) {
            case 0:
                bpVar.d(true);
                break;
            default:
                bpVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo(bp bpVar, er9 er9Var) {
        super(bpVar);
        this.d = bpVar;
        this.e = er9Var;
    }
}
