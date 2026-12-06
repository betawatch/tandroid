// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class xh6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xh6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                zh6 zh6Var = (zh6) this.b;
                if (location != null) {
                    Location location2 = zh6Var.s;
                    if (location2 != null && (this == zh6Var.h || this == zh6Var.n)) {
                        if (!zh6Var.E && location.distanceTo(location2) > 20.0f) {
                            zh6Var.m(location);
                            zh6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        zh6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                wp wpVar = (wp) this.b;
                if (location != null && ((lx9) wpVar.e) != null) {
                    if (j21.a) {
                        if4.b("found location " + location);
                    }
                    wpVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((rea) wpVar.a).O(location);
                        lx9 lx9Var = (lx9) wpVar.e;
                        if (lx9Var != null) {
                            ul.r(lx9Var);
                        }
                        wpVar.c();
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.L0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.R0);
                    locationManager.removeUpdates(themeActivity.S0);
                    themeActivity.G0(location, false);
                    break;
                }
                break;
        }
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        byte b = this.a;
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        byte b = this.a;
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i, Bundle bundle) {
        byte b = this.a;
    }

    private final void a(String str) {
    }

    private final void b(String str) {
    }

    private final void c(String str) {
    }

    private final void d(String str) {
    }

    private final void e(String str) {
    }

    private final void f(String str) {
    }

    private final void g(String str, int i, Bundle bundle) {
    }

    private final void h(String str, int i, Bundle bundle) {
    }

    private final void i(String str, int i, Bundle bundle) {
    }
}
