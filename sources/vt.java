// default package

import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class vt extends m01 {
    public final /* synthetic */ byte d = 1;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public vt(mu1 mu1Var, y57 y57Var, ec2 ec2Var) {
        this.g = mu1Var;
        this.e = y57Var;
        this.f = ec2Var;
    }

    @Override // m01
    public final void b() {
        switch (this.d) {
            case 0:
                wj5 wj5Var = (wj5) this.e;
                wj5Var.c.m(wj5Var.w, true);
                View view = wj5Var.s;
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
                    gl.e3(new bp1(((mu1) this.g).a, (byte) 7), 250L);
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
                t76 t76Var = (t76) obj3;
                wj5 wj5Var = (wj5) obj2;
                wj5Var.getClass();
                p76 p76Var = wj5Var.c;
                bw bwVar = (bw) obj;
                wj5Var.s = bwVar != null ? bwVar.b : null;
                p76Var.m(wj5Var.w, true);
                if (bwVar != null) {
                    wj5Var.w = p76.j(bwVar.d, t76Var.i, 0.0f);
                    int w0 = pqb.w0(null, pqb.Ce, false);
                    wj5Var.w.g(pqb.p1(0.8f, w0), pqb.p1(1.3f, w0), pqb.p1(1.0f, w0), pqb.p1(4.0f, w0));
                    wj5Var.w.x.setStrokeWidth(gl.O(1.25f));
                    p76Var.b(wj5Var.w, bwVar);
                }
                View view = wj5Var.s;
                if (view != null) {
                    view.invalidate();
                }
                super.d();
                break;
            default:
                cv1 cv1Var = ((mu1) obj3).a;
                cv1Var.mc = ((y57) obj2).e1();
                cv1Var.nc = 0;
                cv1Var.oc = null;
                ((ec2) obj).invalidate();
                break;
        }
    }

    public vt(wj5 wj5Var, bw bwVar, t76 t76Var) {
        this.e = wj5Var;
        this.f = bwVar;
        this.g = t76Var;
    }
}
