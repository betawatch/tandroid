// default package

import android.content.Context;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class w extends xga {
    public final /* synthetic */ b1 U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(b1 b1Var, Context context, String str, String str2, kqb kqbVar) {
        super(context, null, str, false, str2, false, kqbVar);
        this.U2 = b1Var;
    }

    @Override // xga
    public final void M0(ej6 ej6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        FrameLayout frameLayout = this.U2.D2;
        if (z) {
            e31 e31Var = new e31(frameLayout, this.J0);
            if (ej6Var.m() == 1) {
                long j = ej6Var.j(0);
                if (j == pdc.h(this.a).n) {
                    w21 G = e31Var.G(R.raw.saved_messages, 5000, gl.T2(sc6.a0(null, null, 2131754964, new Object[0])));
                    G.s = false;
                    G.j();
                } else {
                    int i2 = this.a;
                    if (j < 0) {
                        w21 G2 = e31Var.G(R.raw.forward, 5000, gl.T2(sc6.a0(null, null, 2131754968, tL_forumTopic != null ? tL_forumTopic.title : ce7.s1(i2).M0(Long.valueOf(-j)).title)));
                        G2.s = false;
                        G2.j();
                    } else {
                        w21 G3 = e31Var.G(R.raw.forward, 5000, gl.T2(sc6.a0(null, null, 2131754968, ce7.s1(i2).X1(Long.valueOf(j)).first_name)));
                        G3.s = false;
                        G3.j();
                    }
                }
            } else {
                w21 Q = e31Var.Q(R.raw.forward, 36, gl.T2(sc6.G(ej6Var.m(), "AIEditorStyleSharedToManyChats", Integer.valueOf(ej6Var.m()))));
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
