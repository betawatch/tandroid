// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zb1 extends bxa {
    public final /* synthetic */ d01 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zb1(Context context, String str, String str2, krd krdVar, d01 d01Var) {
        super(context, null, str, false, str2, false, krdVar);
        this.T2 = d01Var;
    }

    @Override // bxa
    public final void H0(fv6 fv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (fv6Var == null || fv6Var.m() != 1) {
                a0 = qo6.a0(null, null, 2131748829, qo6.G(fv6Var == null ? 1 : fv6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) fv6Var.n(0)).id;
                a0 = (j == 0 || j == mfe.h(this.a).e()) ? qo6.M0(2131748827, null) : qo6.a0(null, null, 2131748826, kq7.w1(this.a).E1(j, true));
            }
            q51 Q = new x51(this.T2.H, this.K0).Q(R.raw.forward, 36, an.X2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
