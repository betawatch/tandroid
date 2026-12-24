// default package

import android.os.Bundle;
import org.telegram.messenger.a;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class y65 implements q65 {
    public final /* synthetic */ kq5 a;

    public y65(kq5 kq5Var) {
        this.a = kq5Var;
    }

    @Override // q65
    public final void onConnected(Bundle bundle) {
        qk6 qk6Var = (qk6) this.a;
        qk6Var.M = true;
        try {
            ((ue3) a.i()).checkLocationSettings(qk6Var.O, new jk6(qk6Var, (byte) 1));
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    @Override // q65
    public final void onConnectionSuspended(int i) {
        this.a.getClass();
    }
}
