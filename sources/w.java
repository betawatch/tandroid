// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w extends tna {
    public final /* synthetic */ b1 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b1 b1Var, Context context, String str, String str2, yxb yxbVar) {
        super(context, null, str, false, str2, false, yxbVar);
        this.Q2 = b1Var;
    }

    @Override // tna
    public final void G0(to6 to6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            m41 m41Var = new m41(frameLayout, this.H0);
            if (to6Var.m() == 1) {
                long j = to6Var.j(0);
                if (j == dlc.h(this.a).n) {
                    e41 G = m41Var.G(R.raw.saved_messages, 5000, bm.V2(hi6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        e41 G2 = m41Var.G(R.raw.forward, 5000, bm.V2(hi6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : lj7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        e41 G3 = m41Var.G(R.raw.forward, 5000, bm.V2(hi6.a0(null, null, 2131754968, lj7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                e41 Q = m41Var.Q(R.raw.forward, 36, bm.V2(hi6.G(to6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(to6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                frameLayout.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }
}
