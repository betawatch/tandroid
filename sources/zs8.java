// default package

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zs8 implements vx4, bc9, gg5 {
    public final /* synthetic */ ct8 a;

    public /* synthetic */ zs8(ct8 ct8Var) {
        this.a = ct8Var;
    }

    @Override // gg5
    public final void a(ArrayList arrayList, boolean z, boolean z2) {
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw null;
        }
        this.a.a0();
    }

    @Override // bc9
    public final boolean c(int i, View view) {
        ct8 ct8Var = this.a;
        if (i < ct8Var.r || i >= ct8Var.s) {
            return false;
        }
        if (!ct8Var.E) {
            throw null;
        }
        ct8Var.Z(Long.valueOf(ct8Var.getMessagesController().x0.keyAt(i - ct8Var.r)), view);
        return true;
    }

    @Override // vx4
    public final Object j(Object obj) {
        if (((Integer) obj).intValue() == this.a.x) {
            return Integer.valueOf(wtb.p1(0.12f, wtb.w0(null, wtb.p7, false)));
        }
        return null;
    }
}
