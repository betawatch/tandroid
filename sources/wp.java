// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wp extends xp {
    public final /* synthetic */ byte c = 0;
    public final /* synthetic */ aq d;
    public final Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(aq aqVar, Context context) {
        super(aqVar);
        this.d = aqVar;
        this.e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }

    @Override // xp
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

    @Override // xp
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
                op9 op9Var = (op9) obj;
                anb anbVar = (anb) op9Var.d;
                LocationManager locationManager = (LocationManager) op9Var.c;
                if (anbVar.a > System.currentTimeMillis()) {
                    z = anbVar.b;
                } else {
                    Context context = (Context) op9Var.b;
                    Location location3 = null;
                    if (s4f.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (s4f.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        afc afcVar = afc.d;
                        if (afcVar == null) {
                            afcVar = new afc();
                            afc.d = afcVar;
                        }
                        afc afcVar2 = afcVar;
                        afcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        afcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = afcVar2.c;
                        long j2 = afcVar2.b;
                        long j3 = afcVar2.a;
                        afcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = afcVar2.b;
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
                        anbVar.b = z;
                        anbVar.a = j;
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

    @Override // xp
    public final void k() {
        byte b = this.c;
        aq aqVar = this.d;
        switch (b) {
            case 0:
                aqVar.d(true);
                break;
            default:
                aqVar.d(true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wp(aq aqVar, op9 op9Var) {
        super(aqVar);
        this.d = aqVar;
        this.e = op9Var;
    }
}
