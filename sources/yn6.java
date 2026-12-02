// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class yn6 extends zja {
    public final /* synthetic */ zn6 Q2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn6(zn6 zn6Var, Context context, String str, String str2, stb stbVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.Q2 = zn6Var;
    }

    @Override // zja
    public final void G0(am6 am6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        String a0;
        co6 co6Var = this.Q2.L;
        if (z) {
            if (am6Var == null || am6Var.m() != 1) {
                a0 = pf6.a0(null, null, 2131748933, pf6.G(i, "Chats", new Object[0]));
            } else {
                long j = ((TLRPC.Dialog) am6Var.n(0)).id;
                a0 = (j == 0 || j == co6Var.getUserConfig().e()) ? pf6.M0(2131748931, null) : pf6.a0(null, null, 2131748930, co6Var.getMessagesController().A1(j, true));
            }
            t31 Q = b41.b0(co6Var).Q(R.raw.forward, 36, ol.T2(a0));
            Q.s = false;
            Q.k(true);
        }
    }
}
