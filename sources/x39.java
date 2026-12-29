// default package

import android.content.Context;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x39 extends noa {
    public final /* synthetic */ e T2;
    public final /* synthetic */ eqa U2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x39(eqa eqaVar, Context context, String str, String str2, ule uleVar, e eVar) {
        super(context, null, str, false, str2, false, uleVar);
        this.U2 = eqaVar;
        this.T2 = eVar;
    }

    @Override // noa
    public final void H0(sp6 sp6Var, int i, TLRPC.TL_forumTopic tL_forumTopic, boolean z) {
        v41 b0;
        if (!z || (b0 = v41.b0(this.T2)) == null) {
            return;
        }
        if (sp6Var.m() == 1) {
            long j = sp6Var.j(0);
            if (j == t9f.h(this.a).n) {
                o41 G = b0.G(R.raw.saved_messages, 5000, nm.X2(fj6.a0(null, null, 2131749668, new Object[0])));
                G.s = false;
                G.j();
            } else {
                int i2 = this.a;
                if (j < 0) {
                    o41 G2 = b0.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131749672, tL_forumTopic != null ? tL_forumTopic.title : mk7.w1(i2).O0(Long.valueOf(-j)).title)));
                    G2.s = false;
                    G2.j();
                } else {
                    o41 G3 = b0.G(R.raw.forward, 5000, nm.X2(fj6.a0(null, null, 2131749672, mk7.w1(i2).b2(Long.valueOf(j)).first_name)));
                    G3.s = false;
                    G3.j();
                }
            }
        } else {
            o41 Q = b0.Q(R.raw.forward, 36, nm.X2(fj6.G(sp6Var.m(), "GiftCollectionSharedToManyChats", Integer.valueOf(sp6Var.m()))));
            Q.s = false;
            Q.j();
        }
        try {
            this.U2.performHapticFeedback(3);
        } catch (Exception unused) {
        }
    }
}
