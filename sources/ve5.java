// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ve5 extends tna {
    public final /* synthetic */ uf5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ve5(uf5 uf5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = uf5Var;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = to6Var.m();
            uf5 uf5Var = this.Q2;
            if (m == 1) {
                uf5Var.X0().m(((TLRPC.Dialog) to6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                uf5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(to6Var.m()), null, null);
            }
        }
    }
}
