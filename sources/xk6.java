// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import android.os.SystemClock;
import org.telegram.messenger.a;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xk6 implements LocationListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xk6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        switch (this.a) {
            case 0:
                zk6 zk6Var = (zk6) this.b;
                if (location != null) {
                    Location location2 = zk6Var.s;
                    if (location2 != null && (this == zk6Var.h || this == zk6Var.n)) {
                        if (!zk6Var.H && location.distanceTo(location2) > 20.0f) {
                            zk6Var.m(location);
                            zk6Var.w = SystemClock.elapsedRealtime() - 25000;
                            break;
                        }
                    } else {
                        zk6Var.m(location);
                        break;
                    }
                }
                break;
            case 1:
                qq qqVar = (qq) this.b;
                if (location != null && ((l8a) qqVar.e) != null) {
                    if (z21.a) {
                        ug4.b("found location " + location);
                    }
                    qqVar.f = location;
                    if (location.getAccuracy() < 100.0f) {
                        ((kha) qqVar.a).Q(location);
                        l8a l8aVar = (l8a) qqVar.e;
                        if (l8aVar != null) {
                            nm.r(l8aVar);
                        }
                        qqVar.c();
                        break;
                    }
                }
                break;
            default:
                ThemeActivity themeActivity = (ThemeActivity) this.b;
                if (location != null) {
                    themeActivity.S0 = false;
                    LocationManager locationManager = (LocationManager) a.b.getSystemService("location");
                    locationManager.removeUpdates(themeActivity.Y0);
                    locationManager.removeUpdates(themeActivity.Z0);
                    themeActivity.P0(location, false);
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
