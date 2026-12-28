// default package

import android.view.ViewGroup;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class z42 implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xa7 b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ViewGroup d;
    public final /* synthetic */ jf9 e;

    public /* synthetic */ z42(jf9 jf9Var, ViewGroup viewGroup, xa7 xa7Var, boolean z, byte b) {
        this.a = b;
        this.e = jf9Var;
        this.d = viewGroup;
        this.b = xa7Var;
        this.c = z;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        byte b = this.a;
        jf9 jf9Var = this.e;
        ViewGroup viewGroup = this.d;
        xa7 xa7Var = this.b;
        boolean z = this.c;
        switch (b) {
            case 0:
                hna hnaVar = (hna) viewGroup;
                hnaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                a52 a52Var = (a52) jf9Var;
                nl4 nl4Var = a52Var.L;
                b52 b52Var = a52Var.b0;
                if (!b52Var.d.k2.N()) {
                    hnaVar.b(false, z);
                    break;
                } else {
                    int j1 = xa7Var.j1();
                    nl4Var.a = xa7.E0(xa7Var.k);
                    nl4Var.b = j1;
                    hnaVar.b(b52Var.l0.containsKey(nl4Var), z);
                    break;
                }
            case 1:
                xi3 xi3Var = (xi3) viewGroup;
                xi3Var.getViewTreeObserver().removeOnPreDrawListener(this);
                ul4 ul4Var = ((ol4) jf9Var).c;
                if (!ul4Var.s0.q()) {
                    xi3Var.c0(false, z);
                    break;
                } else {
                    nl4 nl4Var2 = ul4Var.W;
                    int j12 = xa7Var.j1();
                    nl4Var2.a = xa7.E0(xa7Var.k);
                    nl4Var2.b = j12;
                    xi3Var.c0(ul4Var.s0.b(ul4Var.W), z);
                    break;
                }
            case 2:
                hna hnaVar2 = (hna) viewGroup;
                hnaVar2.getViewTreeObserver().removeOnPreDrawListener(this);
                ul4 ul4Var2 = ((ql4) jf9Var).w;
                if (!ul4Var2.s0.q()) {
                    hnaVar2.b(false, z);
                    break;
                } else {
                    nl4 nl4Var3 = ul4Var2.W;
                    int j13 = xa7Var.j1();
                    nl4Var3.a = xa7.E0(xa7Var.k);
                    nl4Var3.b = j13;
                    hnaVar2.b(ul4Var2.s0.b(ul4Var2.W), z);
                    break;
                }
            case 3:
                dna dnaVar = (dna) viewGroup;
                dnaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ul4 ul4Var3 = ((ql4) jf9Var).w;
                if (!ul4Var3.s0.q()) {
                    dnaVar.e(false, z);
                    break;
                } else {
                    nl4 nl4Var4 = ul4Var3.W;
                    int j14 = xa7Var.j1();
                    nl4Var4.a = xa7.E0(xa7Var.k);
                    nl4Var4.b = j14;
                    dnaVar.e(ul4Var3.s0.b(ul4Var3.W), z);
                    break;
                }
            default:
                kna knaVar = (kna) viewGroup;
                knaVar.getViewTreeObserver().removeOnPreDrawListener(this);
                ul4 ul4Var4 = ((rl4) jf9Var).w;
                if (!ul4Var4.s0.q()) {
                    knaVar.f(false, z);
                    break;
                } else {
                    nl4 nl4Var5 = ul4Var4.W;
                    int j15 = xa7Var.j1();
                    nl4Var5.a = xa7.E0(xa7Var.k);
                    nl4Var5.b = j15;
                    knaVar.f(ul4Var4.s0.b(ul4Var4.W), z);
                    break;
                }
        }
        return true;
    }
}
