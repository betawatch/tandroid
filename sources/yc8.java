// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yc8 extends gma {
    public final /* synthetic */ zd8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yc8(zd8 zd8Var, Context context, String str, String str2, boolean z, yv0 yv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, yv0Var);
        this.Q2 = zd8Var;
    }

    @Override // gma, vy0
    public final void E() {
        super.E();
        this.Q2.z2 = null;
    }

    @Override // gma
    public final void G0(vn6 vn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            zd8 zd8Var = this.Q2;
            m41 m41Var = new m41(zd8Var.C0, this.H0);
            if (vn6Var.m() == 1) {
                long j = vn6Var.j(0);
                if (j == djc.h(this.a).n) {
                    e41 G = m41Var.G(R.raw.saved_messages, 5000, am.V2(jh6.a0(null, null, 2131744036, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        e41 G2 = m41Var.G(R.raw.forward, 5000, am.V2(jh6.a0(null, null, 2131744049, tL_forumTopic != null ? tL_forumTopic.title : li7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = m41Var.G(R.raw.forward, 5000, am.V2(jh6.a0(null, null, 2131744049, li7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = m41Var.Q(R.raw.forward, 36, am.V2(jh6.G(vn6Var.m(), "StorySharedToManyChats", Integer.valueOf(vn6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                zd8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // gma
    public final void H0(View view) {
        this.Q2.V0();
    }
}
