// default package

import android.content.Context;
import android.view.View;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class v98 extends ija {
    public final /* synthetic */ xa8 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v98(xa8 xa8Var, Context context, String str, String str2, boolean z, bv0 bv0Var) {
        super(context, null, null, str, null, false, str2, null, false, false, z, null, bv0Var);
        this.Q2 = xa8Var;
    }

    @Override // ija, yx0
    public final void F() {
        super.F();
        this.Q2.P2 = null;
    }

    @Override // ija
    public final void G0(gl6 gl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        if (z) {
            xa8 xa8Var = this.Q2;
            p31 p31Var = new p31(xa8Var.S0, this.H0);
            if (gl6Var.m() == 1) {
                long j = gl6Var.j(0);
                if (j == bgc.h(this.a).n) {
                    h31 G = p31Var.G(R.raw.saved_messages, 5000, gl.T2(ve6.a0(null, null, 2131744109, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        h31 G2 = p31Var.G(R.raw.forward, 5000, gl.T2(ve6.a0(null, null, 2131744122, tL_forumTopic != null ? tL_forumTopic.title : fg7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        h31 G3 = p31Var.G(R.raw.forward, 5000, gl.T2(ve6.a0(null, null, 2131744122, fg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                h31 Q = p31Var.Q(R.raw.forward, 36, gl.T2(ve6.G(gl6Var.m(), "StorySharedToManyChats", Integer.valueOf(gl6Var.m()))));
                Q.s = false;
                Q.j();
            }
            try {
                xa8Var.performHapticFeedback(3);
            } catch (Exception unused) {
            }
        }
    }

    @Override // ija
    public final void H0(View view) {
        this.Q2.b1();
    }
}
