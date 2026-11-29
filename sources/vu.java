// default package

import android.view.View;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class vu extends l11 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public vu(jv1 jv1Var, s67 s67Var, bd2 bd2Var) {
        this.g = jv1Var;
        this.e = s67Var;
        this.f = bd2Var;
    }

    @Override // l11
    public final void b() {
        switch (this.d) {
            case 0:
                rk5 rk5Var = (rk5) this.e;
                rk5Var.c.m(rk5Var.w, true);
                View view = rk5Var.s;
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

    @Override // l11
    public final void c(boolean z) {
        switch (this.d) {
            case 1:
                if (!z) {
                    hm.d3(new zp1(((jv1) this.g).a, (byte) 7), 250L);
                    break;
                }
                break;
            default:
                super.c(z);
                break;
        }
    }

    @Override // l11
    public final void d() {
        byte b = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        Object obj3 = this.g;
        switch (b) {
            case 0:
                o86 o86Var = (o86) obj3;
                rk5 rk5Var = (rk5) obj2;
                rk5Var.getClass();
                k86 k86Var = rk5Var.c;
                bx bxVar = (bx) obj;
                rk5Var.s = bxVar != null ? bxVar.b : null;
                k86Var.m(rk5Var.w, true);
                if (bxVar != null) {
                    rk5Var.w = k86.j(bxVar.d, o86Var.i, 0.0f);
                    int w0 = brb.w0(null, brb.Ce, false);
                    rk5Var.w.g(brb.p1(0.8f, w0), brb.p1(1.3f, w0), brb.p1(1.0f, w0), brb.p1(4.0f, w0));
                    rk5Var.w.x.setStrokeWidth(hm.N(1.25f));
                    k86Var.b(rk5Var.w, bxVar);
                }
                View view = rk5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                zv1 zv1Var = ((jv1) obj3).a;
                zv1Var.oc = ((s67) obj2).e1();
                zv1Var.pc = 0;
                zv1Var.qc = null;
                ((bd2) obj).invalidate();
                break;
        }
    }

    public vu(rk5 rk5Var, bx bxVar, o86 o86Var) {
        this.e = rk5Var;
        this.f = bxVar;
        this.g = o86Var;
    }
}
