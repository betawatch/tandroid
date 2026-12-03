// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class zn6 extends zja {
    public final /* synthetic */ ao6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zn6(ao6 ao6Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = ao6Var;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        do6 do6Var = this.Q2.L;
        if (z) {
            if (bm6Var == null || bm6Var.m() != 1) {
                a0 = qf6.a0(null, null, 2131748933, qf6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) bm6Var.n(0)).id;
                a0 = (j == 0 || j == do6Var.getUserConfig().e()) ? qf6.M0(2131748931, null) : qf6.a0(null, null, 2131748930, do6Var.getMessagesController().A1(j, true));
            }
            u31 Q = c41.b0(do6Var).Q(R.raw.forward, 36, pl.U2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
