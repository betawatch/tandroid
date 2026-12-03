// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class xy8 extends yja {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ qla R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy8(qla qlaVar, Context context, String str, String str2, rtb rtbVar, e eVar) {
        super(context, null, str, false, str2, false, rtbVar);
        this.R2 = qlaVar;
        this.Q2 = eVar;
    }

    @Override // yja
    public final void G0(zl6 zl6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        b41 b0;
        if (!z || (b0 = b41.b0(this.Q2)) == null) {
            return;
        }
        if (zl6Var.m() == 1) {
            long j = zl6Var.j(0);
            if (j == xgc.h(this.a).n) {
                t31 G = b0.G(R.raw.saved_messages, 5000, ol.T2(of6.a0(null, null, 2131749740, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    t31 G2 = b0.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131749744, tL_forumTopic != null ? tL_forumTopic.title : yg7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    t31 G3 = b0.G(R.raw.forward, 5000, ol.T2(of6.a0(null, null, 2131749744, yg7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            t31 Q = b0.Q(R.raw.forward, 36, ol.T2(of6.G(zl6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(zl6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
