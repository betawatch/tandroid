// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class zl9 implements t42 {
    public final /* synthetic */ x22 a;
    public final /* synthetic */ hm9 b;

    public zl9(hm9 hm9Var, x22 x22Var) {
        this.b = hm9Var;
        this.a = x22Var;
    }

    @Override // t42
    public final void l(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        hm9 hm9Var = this.b;
        if (!isEmpty) {
            hm9Var.Q.e2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            xn9 xn9Var = hm9Var.Q;
            u87 u87Var = (u87) arrayList3.get(0);
            xn9Var.getClass();
            if (u87Var != null && u87Var.F0() != null) {
                TLRPC.Document F0 = u87Var.F0();
                TLRPC.Message message = u87Var.k;
                xn9Var.f2(F0, message != null ? message.attachPath : null);
            }
        }
        this.a.W(true);
    }

    @Override // t42
    public final void z() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override // t42
    public final void T() {
    }

    @Override // t42
    public final void n(ArrayList arrayList, boolean z, int i, long j) {
    }
}
