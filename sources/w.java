// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class w extends tpa {
    public final /* synthetic */ b1 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b1 b1Var, Context context, String str, String str2, k0c k0cVar) {
        super(context, null, str, false, str2, false, k0cVar);
        this.Q2 = b1Var;
    }

    @Override // tpa
    public final void H0(kp6 kp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            j41 j41Var = new j41(frameLayout, this.H0);
            if (kp6Var.m() == 1) {
                long j = kp6Var.j(0);
                if (j == znc.h(this.a).n) {
                    b41 G = j41Var.G(R.raw.saved_messages, 5000, bm.W2(wi6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        b41 G2 = j41Var.G(R.raw.forward, 5000, bm.W2(wi6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : pk7.u1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        b41 G3 = j41Var.G(R.raw.forward, 5000, bm.W2(wi6.a0(null, null, 2131754968, pk7.u1(i2).Z1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                b41 Q = j41Var.Q(R.raw.forward, 36, bm.W2(wi6.G(kp6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(kp6Var.m()))));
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
