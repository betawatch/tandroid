// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class xl9 {
    public final /* synthetic */ om9 a;

    public xl9(om9 om9Var) {
        this.a = om9Var;
    }

    public final void a(hm0 hm0Var) {
        om9 om9Var = this.a;
        ArrayList arrayList = om9Var.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        if (indexOf < 0 || !om9.C3(hm0Var)) {
            return;
        }
        int V3 = om9Var.V3(indexOf);
        if (V3 >= arrayList.size()) {
            V3 = arrayList.size() - 1;
        }
        dl9 dl9Var = om9Var.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        while (V3 >= indexOf) {
            arrayList.remove(V3);
            V3--;
        }
        hm0 hm0Var2 = null;
        hm0 hm0Var3 = indexOf > 0 ? (hm0) arrayList.get(indexOf - 1) : null;
        if (hm0Var3 != null && !hm0Var3.i && !om9.C3(hm0Var3) && !om9.J3(hm0Var3.b)) {
            hm0Var2 = hm0Var3;
        }
        if (arrayList.isEmpty()) {
            hm0Var2 = new hm0(new ilc(), 0, 0);
            arrayList.add(hm0Var2);
        }
        om9Var.j3.O(false);
        dl9 dl9Var2 = om9Var.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        if (hm0Var2 != null) {
            om9Var.post(new kl9(om9Var, hm0Var2, (byte) 23));
        }
    }
}
