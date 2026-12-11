// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class v55 implements n55 {
    public final /* synthetic */ zo5 a;

    public v55(zo5 zo5Var) {
        this.a = zo5Var;
    }

    @Override // n55
    public final void onConnected(Bundle bundle) {
        dj6 dj6Var = (dj6) this.a;
        dj6Var.M = true;
        try {
            ((wo3) a.i()).checkLocationSettings(dj6Var.O, new wi6(dj6Var, (byte) 1));
        } catch (Throwable th) {
            lf4.g(th, true);
        }
    }

    @Override // n55
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
