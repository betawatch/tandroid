// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vp6 extends gma {
    public final /* synthetic */ wp6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp6(wp6 wp6Var, Context context, String str, String str2, ewb ewbVar) {
        super(context, null, str, false, str2, false, ewbVar);
        this.Q2 = wp6Var;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        zp6 zp6Var = this.Q2.L;
        if (z) {
            if (vn6Var == null || vn6Var.m() != 1) {
                a0 = jh6.a0(null, null, 2131748917, jh6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) vn6Var.n(0)).id;
                a0 = (j == 0 || j == zp6Var.getUserConfig().e()) ? jh6.M0(2131748915, null) : jh6.a0(null, null, 2131748914, zp6Var.getMessagesController().A1(j, true));
            }
            e41 Q = m41.b0(zp6Var).Q(R.raw.forward, 36, am.V2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
