// default package

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import java.util.Calendar;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
                xg8 xg8Var = (xg8) obj;
                txb txbVar = (txb) xg8Var.d;
                LocationManager locationManager = (LocationManager) xg8Var.c;
                if (txbVar.a > System.currentTimeMillis()) {
                    z = txbVar.b;
                } else {
                    Context context = (Context) xg8Var.b;
                    Location location3 = null;
                    if (yif.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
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
                    if (yif.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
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
                        pqc pqcVar = pqc.d;
                        if (pqcVar == null) {
                            pqcVar = new pqc();
                            pqc.d = pqcVar;
                        }
                        pqc pqcVar2 = pqcVar;
                        pqcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis - 86400000);
                        pqcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis);
                        z = pqcVar2.c;
                        long j2 = pqcVar2.b;
                        long j3 = pqcVar2.a;
                        pqcVar2.a(location.getLatitude(), location.getLongitude(), currentTimeMillis + 86400000);
                        long j4 = pqcVar2.b;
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
                        txbVar.b = z;
                        txbVar.a = j;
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
    public yq(cr crVar, xg8 xg8Var) {
        super(crVar);
        this.d = crVar;
        this.e = xg8Var;
    }
}
