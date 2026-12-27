// default package

import android.content.Intent;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ww9 implements o62 {
    public final /* synthetic */ s42 a;
    public final /* synthetic */ fx9 b;

    public ww9(fx9 fx9Var, s42 s42Var) {
        this.b = fx9Var;
        this.a = s42Var;
    }

    @Override // o62
    public final void D() {
        try {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("*/*");
            this.b.startActivityForResult(intent, 21);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // o62
    public final void m(ArrayList arrayList, String str, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i, long j, boolean z2, long j2) {
        boolean isEmpty = arrayList.isEmpty();
        fx9 fx9Var = this.b;
        if (!isEmpty) {
            fx9Var.T.g2((String) arrayList.get(0));
        } else if (!arrayList3.isEmpty()) {
            uy9 uy9Var = fx9Var.T;
            hh7 hh7Var = (hh7) arrayList3.get(0);
            uy9Var.getClass();
            if (hh7Var != null && hh7Var.I0() != null) {
                TLRPC.Document I0 = hh7Var.I0();
                TLRPC.Message message = hh7Var.k;
                uy9Var.h2(I0, message != null ? message.attachPath : null);
            }
        }
        this.a.V(true);
    }

    @Override // o62
    public final void Y() {
    }

    @Override // o62
    public final void o(ArrayList arrayList, boolean z, int i, long j) {
    }
}
