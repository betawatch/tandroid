// default package

import android.os.Bundle;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wgd implements n55, o55 {
    public final zo a;
    public final boolean b;
    public gfd c;

    public wgd(zo zoVar, boolean z) {
        this.a = zoVar;
        this.b = z;
    }

    @Override // n55
    public final void onConnected(Bundle bundle) {
        f5f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // o55
    public final void onConnectionFailed(av2 av2Var) {
        zo zoVar = this.a;
        boolean z = this.b;
        f5f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        gfd gfdVar = this.c;
        gfdVar.a.lock();
        try {
            gfdVar.m.r1(av2Var, zoVar, z);
        } finally {
            gfdVar.a.unlock();
        }
    }

    @Override // n55
    public final void onConnectionSuspended(int i) {
        f5f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
