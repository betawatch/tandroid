// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class x62 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vh7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ no9 e;

    public /* synthetic */ x62(no9 no9Var, ViewGroup viewGroup, vh7 vh7Var, boolean z, byte b) {
        this.a = b;
        this.e = no9Var;
        this.d = viewGroup;
        this.b = vh7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        no9 no9Var = this.e;
        ViewGroup viewGroup = this.d;
        vh7 vh7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                rxa rxaVar = (rxa) viewGroup;
                rxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                y62 y62Var = (y62) no9Var;
                gp4 gp4Var = y62Var.L;
                z62 z62Var = y62Var.b0;
                if (!z62Var.d.k2.M()) {
                    rxaVar.b(false, z);
                    break;
                } else {
                    int i1 = vh7Var.i1();
                    gp4Var.a = vh7.E0(vh7Var.k);
                    gp4Var.b = i1;
                    rxaVar.b(z62Var.l0.containsKey(gp4Var), z);
                    break;
                }
            case 1:
                vl3 vl3Var = (vl3) viewGroup;
                vl3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var = ((hp4) no9Var).c;
                if (!op4Var.s0.z()) {
                    vl3Var.a0(false, z);
                    break;
                } else {
                    gp4 gp4Var2 = op4Var.W;
                    int i12 = vh7Var.i1();
                    gp4Var2.a = vh7.E0(vh7Var.k);
                    gp4Var2.b = i12;
                    vl3Var.a0(op4Var.s0.b(op4Var.W), z);
                    break;
                }
            case 2:
                rxa rxaVar2 = (rxa) viewGroup;
                rxaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var2 = ((jp4) no9Var).w;
                if (!op4Var2.s0.z()) {
                    rxaVar2.b(false, z);
                    break;
                } else {
                    gp4 gp4Var3 = op4Var2.W;
                    int i13 = vh7Var.i1();
                    gp4Var3.a = vh7.E0(vh7Var.k);
                    gp4Var3.b = i13;
                    rxaVar2.b(op4Var2.s0.b(op4Var2.W), z);
                    break;
                }
            case 3:
                nxa nxaVar = (nxa) viewGroup;
                nxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var3 = ((jp4) no9Var).w;
                if (!op4Var3.s0.z()) {
                    nxaVar.e(false, z);
                    break;
                } else {
                    gp4 gp4Var4 = op4Var3.W;
                    int i14 = vh7Var.i1();
                    gp4Var4.a = vh7.E0(vh7Var.k);
                    gp4Var4.b = i14;
                    nxaVar.e(op4Var3.s0.b(op4Var3.W), z);
                    break;
                }
            default:
                uxa uxaVar = (uxa) viewGroup;
                uxaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                op4 op4Var4 = ((lp4) no9Var).w;
                if (!op4Var4.s0.z()) {
                    uxaVar.f(false, z);
                    break;
                } else {
                    gp4 gp4Var5 = op4Var4.W;
                    int i15 = vh7Var.i1();
                    gp4Var5.a = vh7.E0(vh7Var.k);
                    gp4Var5.b = i15;
                    uxaVar.f(op4Var4.s0.b(op4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}
