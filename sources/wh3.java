// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh3 implements ml3, jw2 {
    public final /* synthetic */ ai3 a;

    public /* synthetic */ wh3(ai3 ai3Var) {
        this.a = ai3Var;
    }

    @Override // ml3
    public final boolean F() {
        return false;
    }

    @Override // jw2
    public final void b(TLRPC.User user) {
        this.a.q0(user);
    }

    @Override // ml3
    public final boolean r(sl3 sl3Var, ArrayList arrayList, CharSequence charSequence, boolean z, boolean z2, int i, int i2, r5c r5cVar) {
        if (arrayList.isEmpty()) {
            return true;
        }
        long j = ((oj7) arrayList.get(0)).a;
        if (!vh3.D(j)) {
            return true;
        }
        ai3 ai3Var = this.a;
        ai3Var.q0(ai3Var.getMessagesController().X1(Long.valueOf(j)));
        return true;
    }

    @Override // ml3
    public final boolean t(sl3 sl3Var) {
        return false;
    }
}
