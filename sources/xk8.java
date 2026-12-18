// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class xk8 extends tva {
    public final /* synthetic */ xl8 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk8(xl8 xl8Var, Context context, String str, String str2, boolean z, mw0 mw0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, mw0Var);
        this.T2 = xl8Var;
    }

    @Override // tva, jz0
    public final void C() {
        super.C();
        this.T2.D2 = null;
    }

    @Override // tva
    public final void G0(cu6 cu6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            xl8 xl8Var = this.T2;
            d51 d51Var = new d51(xl8Var.G0, this.K0);
            if (cu6Var.m() == 1) {
                long j = cu6Var.j(0);
                if (j == ztc.h(this.a).n) {
                    w41 G = d51Var.G(R.raw.saved_messages, 5000, cm.V2(on6.a0(null, null, 2131743984, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        w41 G2 = d51Var.G(R.raw.forward, 5000, cm.V2(on6.a0(null, null, 2131743997, tL_forumTopic != null ? tL_forumTopic.title : ep7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w41 G3 = d51Var.G(R.raw.forward, 5000, cm.V2(on6.a0(null, null, 2131743997, ep7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w41 Q = d51Var.Q(R.raw.forward, 36, cm.V2(on6.G(cu6Var.m(), "StorySharedToManyChats", Integer.valueOf(cu6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                xl8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // tva
    public final void H0(View view) {
        this.T2.V0();
    }
}
