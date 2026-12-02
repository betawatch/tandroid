// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
    public final boolean r(rl3 rl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((oj7) arrayList.get(0)).a;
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
