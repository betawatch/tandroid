// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class vg2 implements mf5 {
    public final /* synthetic */ sf5 a;
    public final /* synthetic */ eh2 b;

    public vg2(eh2 eh2Var, sf5 sf5Var) {
        this.b = eh2Var;
        this.a = sf5Var;
    }

    @Override // mf5
    public final void f(TLRPC.User user) {
        this.b.w0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // mf5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        eh2 eh2Var = this.b;
        eh2Var.getMessagesController().l(eh2Var.n, eh2Var, arrayList, i, new fw(this, (byte) 6), new q52((byte) 1), null);
    }
}
