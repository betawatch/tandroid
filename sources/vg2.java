// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class vg2 implements lf5 {
    public final /* synthetic */ rf5 a;
    public final /* synthetic */ eh2 b;

    public vg2(eh2 eh2Var, rf5 rf5Var) {
        this.b = eh2Var;
        this.a = rf5Var;
    }

    @Override // lf5
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // lf5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        eh2 eh2Var = this.b;
        eh2Var.getMessagesController().l(eh2Var.n, eh2Var, arrayList, i, new fw(this, (byte) 6), new q52((byte) 1), null);
    }
}
