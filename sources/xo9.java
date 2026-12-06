// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class xo9 {
    public final /* synthetic */ op9 a;

    public xo9(op9 op9Var) {
        this.a = op9Var;
    }

    public final void a(ql0 ql0Var) {
        op9 op9Var = this.a;
        ArrayList arrayList = op9Var.u3;
        int indexOf = arrayList.indexOf(ql0Var);
        if (indexOf < 0 || !op9.A3(ql0Var)) {
            return;
        }
        int T3 = op9Var.T3(indexOf);
        if (T3 >= arrayList.size()) {
            T3 = arrayList.size() - 1;
        }
        co9 co9Var = op9Var.S3;
        if (co9Var != null) {
            co9Var.d();
        }
        while (T3 >= indexOf) {
            arrayList.remove(T3);
            T3--;
        }
        ql0 ql0Var2 = null;
        ql0 ql0Var3 = indexOf > 0 ? (ql0) arrayList.get(indexOf - 1) : null;
        if (ql0Var3 != null && !ql0Var3.i && !op9.A3(ql0Var3) && !op9.H3(ql0Var3.b)) {
            ql0Var2 = ql0Var3;
        }
        if (arrayList.isEmpty()) {
            ql0Var2 = new ql0(new TL_iv.pageBlockParagraph(), 0, 0);
            arrayList.add(ql0Var2);
        }
        op9Var.h3.O(false);
        co9 co9Var2 = op9Var.S3;
        if (co9Var2 != null) {
            co9Var2.h();
        }
        if (ql0Var2 != null) {
            op9Var.post(new jo9(op9Var, ql0Var2, (byte) 23));
        }
    }
}
