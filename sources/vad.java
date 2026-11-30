// default package

import android.os.Bundle;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class vad implements h15, i15 {
    public final yn a;
    public final boolean b;
    public f9d c;

    public vad(yn ynVar, boolean z) {
        this.a = ynVar;
        this.b = z;
    }

    @Override // h15
    public final void onConnected(Bundle bundle) {
        vye.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // i15
    public final void onConnectionFailed(ft2 ft2Var) {
        yn ynVar = this.a;
        boolean z = this.b;
        vye.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        f9d f9dVar = this.c;
        f9dVar.a.lock();
        try {
            f9dVar.m.x1(ft2Var, ynVar, z);
        } finally {
            f9dVar.a.unlock();
        }
    }

    @Override // h15
    public final void onConnectionSuspended(int i) {
        vye.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
