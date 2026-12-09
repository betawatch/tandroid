// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class yd5 extends nma {
    public final /* synthetic */ xe5 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd5(xe5 xe5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.Q2 = xe5Var;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = wn6Var.m();
            xe5 xe5Var = this.Q2;
            if (m == 1) {
                xe5Var.X0().m(((TLRPC.Dialog) wn6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                xe5Var.X0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(wn6Var.m()), null, null);
            }
        }
    }
}
