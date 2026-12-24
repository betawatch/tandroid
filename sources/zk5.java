// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zk5 extends jxa {
    public final /* synthetic */ yl5 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk5(yl5 yl5Var, Context context, String str, String str2, String str3, String str4) {
        super(context, null, str, str2, false, str3, str4, true);
        this.T2 = yl5Var;
    }

    @Override // jxa
    public final void H0(mv6 mv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = mv6Var.m();
            yl5 yl5Var = this.T2;
            if (m == 1) {
                yl5Var.Y0().m(((TLRPC.Dialog) mv6Var.n(0)).id, Integer.valueOf(i), 41);
            } else {
                yl5Var.Y0().k(0L, 41, Integer.valueOf(i), Integer.valueOf(mv6Var.m()), null, null);
            }
        }
    }
}
