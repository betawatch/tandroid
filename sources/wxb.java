// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wxb extends qla {
    public final /* synthetic */ yxb Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxb(yxb yxbVar, Activity activity, String str, String str2) {
        super(activity, null, str, false, str2, false, null);
        this.Q2 = yxbVar;
    }

    @Override // qla
    public final void G0(qm6 qm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            int m = qm6Var.m();
            jyb jybVar = this.Q2.a;
            if (m == 1) {
                jybVar.n0.m(((TLRPC.Dialog) qm6Var.n(0)).id, Integer.valueOf(i), 61);
            } else {
                jybVar.n0.k(0L, 61, Integer.valueOf(i), Integer.valueOf(qm6Var.m()), null, null);
            }
        }
    }
}
