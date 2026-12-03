// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xn6 extends yja {
    public final /* synthetic */ yn6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn6(yn6 yn6Var, Context context, String str, String str2, rtb rtbVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.Q2 = yn6Var;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        bo6 bo6Var = this.Q2.L;
        if (z) {
            if (zl6Var == null || zl6Var.m() != 1) {
                a0 = of6.a0(null, null, 2131748933, of6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) zl6Var.n(0)).id;
                a0 = (j == 0 || j == bo6Var.getUserConfig().e()) ? of6.M0(2131748931, null) : of6.a0(null, null, 2131748930, bo6Var.getMessagesController().A1(j, true));
            }
            t31 Q = b41.b0(bo6Var).Q(R.raw.forward, 36, ol.T2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
