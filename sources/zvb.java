// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zvb extends yja {
    public final /* synthetic */ bwb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zvb(bwb bwbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = bwbVar;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = zl6Var.m();
            mwb mwbVar = this.Q2.a;
            if (m == 1) {
                mwbVar.n0.m(((TLRPC.Dialog) zl6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                mwbVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(zl6Var.m()), null, null);
            }
        }
    }
}
