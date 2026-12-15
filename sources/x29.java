// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class x29 extends wna {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ opa R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x29(opa opaVar, Context context, String str, String str2, cyb cybVar, e eVar) {
        super(context, null, str, false, str2, false, cybVar);
        this.R2 = opaVar;
        this.Q2 = eVar;
    }

    @Override // wna
    public final void G0(wo6 wo6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        m41 b0;
        if (!z || (b0 = m41.b0(this.Q2)) == null) {
            return;
        }
        if (wo6Var.m() == 1) {
            long j = wo6Var.j(0);
            if (j == ilc.h(this.a).n) {
                e41 G = b0.G(R.raw.saved_messages, 5000, bm.V2(ki6.a0(null, null, 2131749739, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    e41 G2 = b0.G(R.raw.forward, 5000, bm.V2(ki6.a0(null, null, 2131749743, tL_forumTopic != null ? tL_forumTopic.title : oj7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    e41 G3 = b0.G(R.raw.forward, 5000, bm.V2(ki6.a0(null, null, 2131749743, oj7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            e41 Q = b0.Q(R.raw.forward, 36, bm.V2(ki6.G(wo6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(wo6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
