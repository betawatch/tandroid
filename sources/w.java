// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class w extends jja {
    public final /* synthetic */ b1 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b1 b1Var, Context context, String str, String str2, atb atbVar) {
        super(context, null, str, false, str2, false, atbVar);
        this.Q2 = b1Var;
    }

    @Override // jja
    public final void G0(fl6 fl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.Q2.z2;
        if (z) {
            p31 p31Var = new p31(frameLayout, this.H0);
            if (fl6Var.m() == 1) {
                long j = fl6Var.j(0);
                if (j == dgc.h(this.a).n) {
                    h31 G = p31Var.G(R.raw.saved_messages, 5000, gl.T2(ue6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        h31 G2 = p31Var.G(R.raw.forward, 5000, gl.T2(ue6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : fg7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        h31 G3 = p31Var.G(R.raw.forward, 5000, gl.T2(ue6.a0(null, null, 2131754968, fg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                h31 Q = p31Var.Q(R.raw.forward, 36, gl.T2(ue6.G(fl6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(fl6Var.m()))));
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
