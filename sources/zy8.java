// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class zy8 extends zja {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ sla R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zy8(sla slaVar, Context context, String str, String str2, stb stbVar, e eVar) {
        super(context, null, str, false, str2, false, stbVar);
        this.R2 = slaVar;
        this.Q2 = eVar;
    }

    @Override // zja
    public final void G0(bm6 bm6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        c41 b0;
        if (!z || (b0 = c41.b0(this.Q2)) == null) {
            return;
        }
        if (bm6Var.m() == 1) {
            long j = bm6Var.j(0);
            if (j == ygc.h(this.a).n) {
                u31 G = b0.G(R.raw.saved_messages, 5000, pl.U2(qf6.a0(null, null, 2131749740, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    u31 G2 = b0.G(R.raw.forward, 5000, pl.U2(qf6.a0(null, null, 2131749744, tL_forumTopic != null ? tL_forumTopic.title : ah7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    u31 G3 = b0.G(R.raw.forward, 5000, pl.U2(qf6.a0(null, null, 2131749744, ah7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            u31 Q = b0.Q(R.raw.forward, 36, pl.U2(qf6.G(bm6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(bm6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
