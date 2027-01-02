// default package

import android.os.Bundle;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class xgg implements g35, h35 {
    public final op a;
    public final boolean b;
    public hfg c;

    public xgg(op opVar, boolean z) {
        this.a = opVar;
        this.b = z;
    }

    @Override // g35
    public final void onConnected(Bundle bundle) {
        c7i.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnected(bundle);
    }

    @Override // h35
    public final void onConnectionFailed(ks2 ks2Var) {
        op opVar = this.a;
        boolean z = this.b;
        c7i.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        hfg hfgVar = this.c;
        hfgVar.a.lock();
        try {
            hfgVar.m.v(ks2Var, opVar, z);
        } finally {
            hfgVar.a.unlock();
        }
    }

    @Override // g35
    public final void onConnectionSuspended(int i) {
        c7i.i(this.c, "Callbacks must be attached to a ClientConnectionHelper instance before connecting the client.");
        this.c.onConnectionSuspended(i);
    }
}
