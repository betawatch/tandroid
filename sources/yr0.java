// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class yr0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ cqc c;
    public final /* synthetic */ as0 d;

    public yr0(as0 as0Var, LocationManager locationManager, LocationListener[] locationListenerArr, cqc cqcVar) {
        this.d = as0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = cqcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(as0.g(location));
    }
}
