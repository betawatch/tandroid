// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class vb8 extends fla {
    public final /* synthetic */ wc8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vb8(wc8 wc8Var, Context context, String str, String str2, boolean z, ov0 ov0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, ov0Var);
        this.Q2 = wc8Var;
    }

    @Override // fla, ly0
    public final void E() {
        super.E();
        this.Q2.T2 = null;
    }

    @Override // fla
    public final void G0(lm6 lm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            wc8 wc8Var = this.Q2;
            c41 c41Var = new c41(wc8Var.W0, this.H0);
            if (lm6Var.m() == 1) {
                long j = lm6Var.j(0);
                if (j == nic.h(this.a).n) {
                    u31 G = c41Var.G(R.raw.saved_messages, 5000, pl.U2(ag6.a0(null, null, 2131744058, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        u31 G2 = c41Var.G(R.raw.forward, 5000, pl.U2(ag6.a0(null, null, 2131744071, tL_forumTopic != null ? tL_forumTopic.title : kh7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        u31 G3 = c41Var.G(R.raw.forward, 5000, pl.U2(ag6.a0(null, null, 2131744071, kh7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                u31 Q = c41Var.Q(R.raw.forward, 36, pl.U2(ag6.G(lm6Var.m(), "StorySharedToManyChats", Integer.valueOf(lm6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                wc8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // fla
    public final void H0(View view) {
        this.Q2.d1();
    }
}
