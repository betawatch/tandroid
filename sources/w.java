// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class w extends yja {
    public final /* synthetic */ b1 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b1 b1Var, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = b1Var;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            b41 b41Var = new b41(frameLayout, this.H0);
            if (zl6Var.m() == 1) {
                long j = zl6Var.j(0);
                if (j == xgc.h(this.a).n) {
                    t31 G = b41Var.G(R.raw.saved_messages, 5000, ol.T2(of6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        t31 G2 = b41Var.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : yg7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        t31 G3 = b41Var.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131754968, yg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                t31 Q = b41Var.Q(R.raw.forward, 36, ol.T2(of6.G(zl6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(zl6Var.m()))));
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
