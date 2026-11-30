// default package

import android.view.View;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vt extends m01 {
    public final /* synthetic */ byte d = 0;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public vt(mu1 mu1Var, a77 a77Var, fc2 fc2Var) {
        this.g = mu1Var;
        this.e = a77Var;
        this.f = fc2Var;
    }

    @Override // m01
    public final void b() {
        switch (this.d) {
            case 0:
                al5 al5Var = (al5) this.e;
                al5Var.c.m(al5Var.w, true);
                View view = al5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                c(false);
                break;
            default:
                super.b();
                break;
        }
    }

    @Override // m01
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    hl.e3(new bp1(((mu1) this.g).a, (byte) 7), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // m01
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                w86 w86Var = (w86) obj3;
                al5 al5Var = (al5) obj2;
                al5Var.getClass();
                s86 s86Var = al5Var.c;
                bw bwVar = (bw) obj;
                al5Var.s = bwVar != null ? bwVar.b : null;
                s86Var.m(al5Var.w, true);
                if (bwVar != null) {
                    al5Var.w = s86.j(bwVar.d, w86Var.i, 0.0f);
                    int w0 = xrb.w0(null, xrb.Ce, false);
                    al5Var.w.g(xrb.p1(0.8f, w0), xrb.p1(1.3f, w0), xrb.p1(1.0f, w0), xrb.p1(4.0f, w0));
                    al5Var.w.x.setStrokeWidth(hl.O(1.25f));
                    s86Var.b(al5Var.w, bwVar);
                }
                View view = al5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                cv1 cv1Var = ((mu1) obj3).a;
                cv1Var.pc = ((a77) obj2).e1();
                cv1Var.qc = 0;
                cv1Var.rc = null;
                ((fc2) obj).invalidate();
                break;
        }
    }

    public vt(al5 al5Var, bw bwVar, w86 w86Var) {
        this.e = al5Var;
        this.f = bwVar;
        this.g = w86Var;
    }
}
