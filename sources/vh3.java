// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vh3 implements ll3, iw2 {
    public final /* synthetic */ zh3 a;

    public /* synthetic */ vh3(zh3 zh3Var) {
        this.a = zh3Var;
    }

    @Override // ll3
    public final boolean F() {
        return false;
    }

    @Override // iw2
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override // ll3
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, q5c q5cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((nj7) arrayList.get(0)).a;
        if (!uh3.D(j)) {
            return true;
        }
        zh3 zh3Var = this.a;
        zh3Var.q0(zh3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // ll3
    public final boolean t(rl3 rl3Var) {
        return false;
    }
}
