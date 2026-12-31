// default package

import android.view.View;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class yl9 {
    public final /* synthetic */ om9 a;

    public yl9(om9 om9Var) {
        this.a = om9Var;
    }

    public final int a(hm0 hm0Var) {
        int i;
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        return pm.M((indexOf < 0 || (i = indexOf + 1) >= arrayList.size() || ((hm0) arrayList.get(i)).c <= 0) ? 11.0f : 5.0f);
    }

    public final int b(hm0 hm0Var) {
        ArrayList arrayList = this.a.w3;
        int indexOf = arrayList.indexOf(hm0Var);
        return pm.M((indexOf <= 0 || ((hm0) arrayList.get(indexOf + (-1))).c <= 0) ? 8.0f : 2.0f);
    }

    public final void c(hm0 hm0Var, int i) {
        om9 om9Var = this.a;
        mm9 mm9Var = om9Var.s3;
        if (i == 7) {
            om9Var.d5(hm0Var, new hkc(), 0, 0, false, false);
        }
        om9Var.m4 = null;
        om9Var.n4 = hm0Var;
        dl9 dl9Var = om9Var.U3;
        if (dl9Var != null) {
            dl9Var.d();
        }
        if (hm0Var != null) {
            cq9.c(hm0Var.b, "");
            View L1 = om9Var.L1(hm0Var);
            if (L1 instanceof cq9) {
                ((cq9) L1).getEditText().setTextSilently("");
            }
        }
        dl9 dl9Var2 = om9Var.U3;
        if (dl9Var2 != null) {
            dl9Var2.h();
        }
        byte b = 1;
        switch (i) {
            case 1:
                mm9Var.u(3);
                break;
            case 2:
                mm9Var.u(6);
                break;
            case 3:
                b82.o0(om9Var.getContext(), "", new pk9(om9Var, b), om9Var.r3);
                break;
            case 4:
            case 5:
                mm9Var.u(1);
                break;
            case 6:
                om9Var.y3();
                break;
        }
    }

    public final void d(hm0 hm0Var, wjc wjcVar, int i, int i2, boolean z, boolean z2) {
        boolean z3 = wjcVar instanceof dkc;
        om9 om9Var = this.a;
        if (!z3) {
            om9Var.d5(hm0Var, wjcVar, i, i2, z, z2);
            return;
        }
        if (hm0Var == null) {
            hm0Var = om9Var.j5();
        }
        if (hm0Var != null) {
            ArrayList arrayList = hm0Var.k;
            if (om9Var.w3.indexOf(hm0Var) < 0 || om9.C3(hm0Var) || hm0Var.i) {
                return;
            }
            dl9 dl9Var = om9Var.U3;
            if (dl9Var != null) {
                dl9Var.d();
            }
            boolean z4 = arrayList.isEmpty() && !cq9.n(hm0Var.b);
            if (z4) {
                dkc dkcVar = new dkc();
                dkcVar.caption_text = new isc();
                hm0Var.b = dkcVar;
            } else {
                if (cq9.n(hm0Var.b)) {
                    long a = tj9.a();
                    urc i3 = cq9.i(hm0Var.b);
                    if (i3 != null && !(i3 instanceof isc)) {
                        om9Var.x3.put(Long.valueOf(a), i3);
                    }
                    arrayList.add(Long.valueOf(a));
                }
                hm0Var.b = new ilc();
                arrayList.add(Long.valueOf(tj9.a()));
            }
            om9Var.C4();
            if (z4 && (om9Var.findFocus() instanceof gk9)) {
                om9Var.c2();
                dl9 dl9Var2 = om9Var.U3;
                if (dl9Var2 != null) {
                    dl9Var2.h();
                }
                om9Var.i3(hm0Var);
                return;
            }
            om9Var.j3.O(false);
            dl9 dl9Var3 = om9Var.U3;
            if (dl9Var3 != null) {
                dl9Var3.h();
            }
            om9Var.post(new tl9(om9Var, hm0Var, (byte) 5));
        }
    }
}
