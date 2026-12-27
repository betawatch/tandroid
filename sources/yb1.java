// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yb1 extends bwa {
    public final /* synthetic */ d01 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yb1(Context context, String str, String str2, bqd bqdVar, d01 d01Var) {
        super(context, null, str, false, str2, false, bqdVar);
        this.T2 = d01Var;
    }

    @Override // bwa
    public final void H0(dv6 dv6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        if (z) {
            if (dv6Var == null || dv6Var.m() != 1) {
                a0 = oo6.a0(null, null, 2131748829, oo6.G(dv6Var == null ? 1 : dv6Var.m(), "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) dv6Var.n(0)).id;
                a0 = (j == 0 || j == aee.h(this.a).e()) ? oo6.M0(2131748827, null) : oo6.a0(null, null, 2131748826, wp7.w1(this.a).E1(j, true));
            }
            p51 Q = new w51(this.T2.H, this.K0).Q(R.raw.forward, 36, an.X2(a0));
            Q.s = false;
            Q.j();
        }
    }
}
