// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class v55 implements n55 {
    public final /* synthetic */ ap5 a;

    public v55(ap5 ap5Var) {
        this.a = ap5Var;
    }

    @Override // n55
    public final void onConnected(Bundle bundle) {
        ej6 ej6Var = (ej6) this.a;
        ej6Var.M = true;
        try {
            ((xo3) a.i()).checkLocationSettings(ej6Var.O, new xi6(ej6Var, (byte) 1));
        } catch (Throwable th) {
            mf4.g(th, true);
        }
    }

    @Override // n55
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
