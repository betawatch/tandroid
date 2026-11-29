// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class w extends dha {
    public final /* synthetic */ b1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b1 b1Var, Context context, String str, String str2, wqb wqbVar) {
        super(context, null, str, false, str2, false, wqbVar);
        this.U2 = b1Var;
    }

    @Override // dha
    public final void M0(zj6 zj6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.U2.D2;
        if (z) {
            d41 d41Var = new d41(frameLayout, this.J0);
            if (zj6Var.m() == 1) {
                long j = zj6Var.j(0);
                if (j == aec.h(this.a).n) {
                    v31 G = d41Var.G(R.raw.saved_messages, 5000, hm.S2(nd6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        v31 G2 = d41Var.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : ye7.t1(i2).N0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        v31 G3 = d41Var.G(R.raw.forward, 5000, hm.S2(nd6.a0(null, null, 2131754968, ye7.t1(i2).Y1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                v31 Q = d41Var.Q(R.raw.forward, 36, hm.S2(nd6.G(zj6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(zj6Var.m()))));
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
