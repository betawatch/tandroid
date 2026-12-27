// default package

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xj2 implements no5 {
    public final /* synthetic */ to5 a;
    public final /* synthetic */ gk2 b;

    public xj2(gk2 gk2Var, to5 to5Var) {
        this.b = gk2Var;
        this.a = to5Var;
    }

    @Override // no5
    public final void g(TLRPC.User user) {
        this.b.F0(user.id, null, null, null, "", true, 0, false);
    }

    @Override // no5
    public final void h(int i, ArrayList arrayList) {
        if (this.a.getParentActivity() == null) {
            return;
        }
        gk2 gk2Var = this.b;
        gk2Var.getMessagesController().l(gk2Var.n, gk2Var, arrayList, i, new ey(this, (byte) 6), new a82((byte) 1), null);
    }
}
