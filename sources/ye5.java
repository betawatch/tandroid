// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ye5 extends wna {
    public final /* synthetic */ xf5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye5(xf5 xf5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = xf5Var;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = wo6Var.m();
            xf5 xf5Var = this.Q2;
            if (m == 1) {
                xf5Var.X0().m(((TLRPC.Dialog) wo6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                xf5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(wo6Var.m()), null, null);
            }
        }
    }
}
