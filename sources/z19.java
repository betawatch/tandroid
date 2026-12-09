// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class z19 extends nma {
    public final /* synthetic */ e Q2;
    public final /* synthetic */ goa R2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z19(goa goaVar, Context context, String str, String str2, iwb iwbVar, e eVar) {
        super(context, null, str, false, str2, false, iwbVar);
        this.R2 = goaVar;
        this.Q2 = eVar;
    }

    @Override // nma
    public final void G0(wn6 wn6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        m41 b0;
        if (!z || (b0 = m41.b0(this.Q2)) == null) {
            return;
        }
        if (wn6Var.m() == 1) {
            long j = wn6Var.j(0);
            if (j == njc.h(this.a).n) {
                e41 G = b0.G(R.raw.saved_messages, 5000, bm.V2(kh6.a0(null, null, 2131749742, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    e41 G2 = b0.G(R.raw.forward, 5000, bm.V2(kh6.a0(null, null, 2131749746, tL_forumTopic != null ? tL_forumTopic.title : xi7.s1(i2).M0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    e41 G3 = b0.G(R.raw.forward, 5000, bm.V2(kh6.a0(null, null, 2131749746, xi7.s1(i2).X1(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            e41 Q = b0.Q(R.raw.forward, 36, bm.V2(kh6.G(wn6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(wn6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.R2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
