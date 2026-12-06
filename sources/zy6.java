// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class zy6 extends s07 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vp b;

    public /* synthetic */ zy6(vp vpVar, byte b) {
        this.a = b;
        this.b = vpVar;
    }

    @Override // s07
    public final void d(x07 x07Var) {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 0:
                ((cz6) vpVar).f();
                break;
            case 2:
                ((zz6) vpVar).e();
                break;
            case 3:
                ((k07) vpVar).n();
                break;
        }
    }

    @Override // s07
    public final void e(x07 x07Var) {
        ad3 b;
        m07 m07Var;
        byte b2 = this.a;
        vp vpVar = this.b;
        switch (b2) {
            case 0:
                ((cz6) vpVar).f();
                break;
            case 1:
                ((pz6) vpVar).q(true);
                break;
            case 2:
                ((zz6) vpVar).e();
                break;
            default:
                k07 k07Var = (k07) vpVar;
                if (x07Var == k07Var.r && x07.a() != null) {
                    w07 w07Var = x07Var.a;
                    z07.b();
                    for (x07 x07Var2 : DesugarCollections.unmodifiableList(w07Var.b)) {
                        if (!DesugarCollections.unmodifiableList(k07Var.r.v).contains(x07Var2) && (b = k07Var.r.b(x07Var2)) != null && (m07Var = (m07) b.b) != null && m07Var.d && !k07Var.w.contains(x07Var2)) {
                            k07Var.o();
                            k07Var.l();
                            break;
                        }
                    }
                }
                k07Var.n();
                break;
        }
    }

    @Override // s07
    public final void f(x07 x07Var) {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 0:
                ((cz6) vpVar).f();
                break;
            case 2:
                ((zz6) vpVar).e();
                break;
            case 3:
                ((k07) vpVar).n();
                break;
        }
    }

    @Override // s07
    public final void g(x07 x07Var) {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 0:
                ((cz6) vpVar).dismiss();
                break;
            case 2:
                ((zz6) vpVar).dismiss();
                break;
            case 3:
                k07 k07Var = (k07) vpVar;
                k07Var.r = x07Var;
                k07Var.o();
                k07Var.l();
                break;
        }
    }

    @Override // s07
    public final void i() {
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 1:
                ((pz6) vpVar).q(false);
                break;
            case 3:
                ((k07) vpVar).n();
                break;
        }
    }

    @Override // s07
    public final void k(x07 x07Var) {
        c07 c07Var;
        byte b = this.a;
        vp vpVar = this.b;
        switch (b) {
            case 1:
                pz6 pz6Var = (pz6) vpVar;
                SeekBar seekBar = (SeekBar) pz6Var.i0.get(x07Var);
                int i = x07Var.p;
                short s = pz6.G0;
                if (seekBar != null && pz6Var.d0 != x07Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = k07.k0;
                k07 k07Var = (k07) vpVar;
                if (k07Var.N != x07Var && (c07Var = (c07) k07Var.M.get(x07Var.c)) != null) {
                    int i3 = c07Var.v.p;
                    c07Var.u(i3 == 0);
                    c07Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
