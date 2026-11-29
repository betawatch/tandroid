// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class yg2 implements fe5 {
    public final /* synthetic */ le5 a;
    public final /* synthetic */ hh2 b;

    public yg2(hh2 hh2Var, le5 le5Var) {
        this.b = hh2Var;
        this.a = le5Var;
    }

    @Override // fe5
    public final void f(TLRPC.User user) {
        this.b.x0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // fe5
    public final void g(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        hh2 hh2Var = this.b;
        hh2Var.getMessagesController().l(hh2Var.n, hh2Var, arrayList, i, new gx(this, (byte) 6), new u52((byte) 1), null);
    }
}
