// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class w62 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ on9 e;

    public /* synthetic */ w62(on9 on9Var, ViewGroup viewGroup, hh7 hh7Var, boolean z, byte b) {
        this.a = b;
        this.e = on9Var;
        this.d = viewGroup;
        this.b = hh7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        on9 on9Var = this.e;
        ViewGroup viewGroup = this.d;
        hh7 hh7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                rwa rwaVar = (rwa) viewGroup;
                rwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                x62 x62Var = (x62) on9Var;
                fp4 fp4Var = x62Var.L;
                y62 y62Var = x62Var.b0;
                if (!y62Var.d.k2.M()) {
                    rwaVar.b(false, z);
                    break;
                } else {
                    int i1 = hh7Var.i1();
                    fp4Var.a = hh7.E0(hh7Var.k);
                    fp4Var.b = i1;
                    rwaVar.b(y62Var.l0.containsKey(fp4Var), z);
                    break;
                }
            case 1:
                ul3 ul3Var = (ul3) viewGroup;
                ul3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                np4 np4Var = ((gp4) on9Var).c;
                if (!np4Var.s0.z()) {
                    ul3Var.a0(false, z);
                    break;
                } else {
                    fp4 fp4Var2 = np4Var.W;
                    int i12 = hh7Var.i1();
                    fp4Var2.a = hh7.E0(hh7Var.k);
                    fp4Var2.b = i12;
                    ul3Var.a0(np4Var.s0.b(np4Var.W), z);
                    break;
                }
            case 2:
                rwa rwaVar2 = (rwa) viewGroup;
                rwaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                np4 np4Var2 = ((ip4) on9Var).w;
                if (!np4Var2.s0.z()) {
                    rwaVar2.b(false, z);
                    break;
                } else {
                    fp4 fp4Var3 = np4Var2.W;
                    int i13 = hh7Var.i1();
                    fp4Var3.a = hh7.E0(hh7Var.k);
                    fp4Var3.b = i13;
                    rwaVar2.b(np4Var2.s0.b(np4Var2.W), z);
                    break;
                }
            case 3:
                nwa nwaVar = (nwa) viewGroup;
                nwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                np4 np4Var3 = ((ip4) on9Var).w;
                if (!np4Var3.s0.z()) {
                    nwaVar.e(false, z);
                    break;
                } else {
                    fp4 fp4Var4 = np4Var3.W;
                    int i14 = hh7Var.i1();
                    fp4Var4.a = hh7.E0(hh7Var.k);
                    fp4Var4.b = i14;
                    nwaVar.e(np4Var3.s0.b(np4Var3.W), z);
                    break;
                }
            default:
                uwa uwaVar = (uwa) viewGroup;
                uwaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                np4 np4Var4 = ((kp4) on9Var).w;
                if (!np4Var4.s0.z()) {
                    uwaVar.f(false, z);
                    break;
                } else {
                    fp4 fp4Var5 = np4Var4.W;
                    int i15 = hh7Var.i1();
                    fp4Var5.a = hh7.E0(hh7Var.k);
                    fp4Var5.b = i15;
                    uwaVar.f(np4Var4.s0.b(np4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}
