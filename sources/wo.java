// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wo extends xo {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ ap d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(ap apVar, Context context) {
        super(apVar);
        this.d = apVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // xo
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

    @Override // xo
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
                is9 is9Var = (is9) obj;
                ujb ujbVar = (ujb) is9Var.d;
                LocationManager locationManager = (LocationManager) is9Var.c;
                if (ujbVar.a > System.currentTimeMillis()) {
                    z = ujbVar.b;
                } else {
                    Context context = (Context) is9Var.b;
                    Location location3 = null;
                    if (h1f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (h1f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        xbc xbcVar = xbc.d;
                        if (xbcVar == null) {
                            xbcVar = new xbc();
                            xbc.d = xbcVar;
                        }
                        xbc xbcVar2 = xbcVar;
                        xbcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        xbcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = xbcVar2.c;
                        long j2 = xbcVar2.b;
                        long j3 = xbcVar2.a;
                        xbcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = xbcVar2.b;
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
                        ujbVar.b = z;
                        ujbVar.a = j;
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

    @Override // xo
    public final void k() {
        byte b = this.c;
        ap apVar = this.d;
        switch (b) {
            case 0:
                apVar.d(true);
                break;
            default:
                apVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(ap apVar, is9 is9Var) {
        super(apVar);
        this.d = apVar;
        this.e = is9Var;
    }
}
