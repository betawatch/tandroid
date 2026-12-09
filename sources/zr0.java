// default package

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class zr0 implements LocationListener {
    public final /* synthetic */ LocationManager a;
    public final /* synthetic */ LocationListener[] b;
    public final /* synthetic */ glc c;
    public final /* synthetic */ bs0 d;

    public zr0(bs0 bs0Var, LocationManager locationManager, LocationListener[] locationListenerArr, glc glcVar) {
        this.d = bs0Var;
        this.a = locationManager;
        this.b = locationListenerArr;
        this.c = glcVar;
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        this.a.removeUpdates(this.b[0]);
        this.d.getClass();
        this.c.a(bs0.g(location));
    }
}
