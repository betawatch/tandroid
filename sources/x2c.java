// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class x2c extends tpa {
    public final /* synthetic */ z2c Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2c(z2c z2cVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = z2cVar;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = kp6Var.m();
            k3c k3cVar = this.Q2.a;
            if (m == 1) {
                k3cVar.n0.m(((TLRPC.Dialog) kp6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                k3cVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(kp6Var.m()), null, null);
            }
        }
    }
}
