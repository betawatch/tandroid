// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class v78 extends dha {
    public final /* synthetic */ x88 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v78(x88 x88Var, Context context, String str, String str2, boolean z, pv0 pv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, pv0Var);
        this.U2 = x88Var;
    }

    @Override // dha, my0
    public final void H() {
        super.H();
        this.U2.P2 = null;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            x88 x88Var = this.U2;
            d41 d41Var = new d41(x88Var.S0, this.J0);
            if (zj6Var.m() == 1) {
                long j = zj6Var.j(0);
                if (j == aec.h(this.a).n) {
                    v31 G = d41Var.G(R.raw.saved_messages, 5000, hm.S2(nd6.a0(null, null, 2131744085, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        v31 G2 = d41Var.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131744098, tL_forumTopic != null ? tL_forumTopic.title : ye7.t1(i2).N0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        v31 G3 = d41Var.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131744098, ye7.t1(i2).Y1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                v31 Q = d41Var.Q(R.raw.forward, 36, hm.S2(nd6.G(zj6Var.m(), "StorySharedToManyChats", Integer.valueOf(zj6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                x88Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // dha
    public final void N0(View view) {
        this.U2.b1();
    }
}
