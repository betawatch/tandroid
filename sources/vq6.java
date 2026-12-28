// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vq6 extends rma {
    public final /* synthetic */ wq6 T2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vq6(wq6 wq6Var, Context context, String str, String str2, wie wieVar) {
        super(context, null, str, false, str2, false, wieVar);
        this.T2 = wq6Var;
    }

    @Override // rma
    public final void H0(xo6 xo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        xq6 xq6Var = this.T2.O;
        if (z) {
            if (xo6Var == null || xo6Var.m() != 1) {
                a0 = ki6.a0(null, null, 2131748829, ki6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((yxb) xo6Var.n(0)).id;
                a0 = (j == 0 || j == xq6Var.getUserConfig().e()) ? ki6.M0(2131748827, null) : ki6.a0(null, null, 2131748826, xq6Var.getMessagesController().E1(j, true));
            }
            n41 Q = u41.b0(xq6Var).Q(R.raw.forward, 36, nm.X2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
