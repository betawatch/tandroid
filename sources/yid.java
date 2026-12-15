// default package

import android.os.Bundle;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yid implements f65, g65 {
    public final ap a;
    public final boolean b;
    public hhd c;

    public yid(ap apVar, boolean z) {
        this.a = apVar;
        this.b = z;
    }

    @Override // f65
    public final void onConnected(Bundle bundle) {
        j7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // g65
    public final void onConnectionFailed(mv2 mv2Var) {
        ap apVar = this.a;
        boolean z = this.b;
        j7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        hhd hhdVar = this.c;
        hhdVar.a.lock();
        try {
            hhdVar.m.h1(mv2Var, apVar, z);
        } finally {
            hhdVar.a.unlock();
        }
    }

    @Override // f65
    public final void onConnectionSuspended(int i) {
        j7f.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
