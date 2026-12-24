// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class vf8 extends tpa {
    public final /* synthetic */ vg8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf8(vg8 vg8Var, Context context, String str, String str2, boolean z, uv0 uv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, uv0Var);
        this.Q2 = vg8Var;
    }

    @Override // tpa, ry0
    public final void E() {
        super.E();
        this.Q2.A2 = null;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            vg8 vg8Var = this.Q2;
            j41 j41Var = new j41(vg8Var.D0, this.H0);
            if (kp6Var.m() == 1) {
                long j = kp6Var.j(0);
                if (j == znc.h(this.a).n) {
                    b41 G = j41Var.G(R.raw.saved_messages, 5000, bm.W2(wi6.a0(null, null, 2131743941, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        b41 G2 = j41Var.G(R.raw.forward, 5000, bm.W2(wi6.a0(null, null, 2131743954, tL_forumTopic != null ? tL_forumTopic.title : pk7.u1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        b41 G3 = j41Var.G(R.raw.forward, 5000, bm.W2(wi6.a0(null, null, 2131743954, pk7.u1(i2).Z1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                b41 Q = j41Var.Q(R.raw.forward, 36, bm.W2(wi6.G(kp6Var.m(), "StorySharedToManyChats", Integer.valueOf(kp6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                vg8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // tpa
    public final void I0(View view) {
        this.Q2.V0();
    }
}
