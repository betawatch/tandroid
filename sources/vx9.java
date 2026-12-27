// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class vx9 implements p62 {
    public final /* synthetic */ t42 a;
    public final /* synthetic */ ey9 b;

    public vx9(ey9 ey9Var, t42 t42Var) {
        this.b = ey9Var;
        this.a = t42Var;
    }

    @Override // p62
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override // p62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        ey9 ey9Var = this.b;
        if (!isEmpty) {
            ey9Var.T.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            uz9 uz9Var = ey9Var.T;
            vh7 vh7Var = (vh7) arrayList3.get(0);
            uz9Var.getClass();
            if (vh7Var != null && vh7Var.I0() != null) {
                TLRPC.Document I0 = vh7Var.I0();
                TLRPC.Message message = vh7Var.k;
                uz9Var.h2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // p62
    public final void Y() {
    }

    @Override // p62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
