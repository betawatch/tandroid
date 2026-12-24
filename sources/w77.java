// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class w77 extends o97 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ er b;

    public /* synthetic */ w77(er erVar, byte b) {
        this.a = b;
        this.b = erVar;
    }

    @Override // o97
    public final void d(t97 t97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((z77) erVar).f();
                break;
            case 2:
                ((v87) erVar).e();
                break;
            case 3:
                ((g97) erVar).n();
                break;
        }
    }

    @Override // o97
    public final void e(t97 t97Var) {
        ei3 b;
        i97 i97Var;
        byte b2 = this.a;
        er erVar = this.b;
        switch (b2) {
            case 0:
                ((z77) erVar).f();
                break;
            case 1:
                ((l87) erVar).q(true);
                break;
            case 2:
                ((v87) erVar).e();
                break;
            default:
                g97 g97Var = (g97) erVar;
                if (t97Var == g97Var.r && t97.a() != null) {
                    s97 s97Var = t97Var.a;
                    v97.b();
                    for (t97 t97Var2 : DesugarCollections.unmodifiableList(s97Var.b)) {
                        if (!DesugarCollections.unmodifiableList(g97Var.r.v).contains(t97Var2) && (b = g97Var.r.b(t97Var2)) != null && (i97Var = (i97) b.a) != null && i97Var.d && !g97Var.w.contains(t97Var2)) {
                            g97Var.o();
                            g97Var.l();
                            break;
                        }
                    }
                }
                g97Var.n();
                break;
        }
    }

    @Override // o97
    public final void f(t97 t97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((z77) erVar).f();
                break;
            case 2:
                ((v87) erVar).e();
                break;
            case 3:
                ((g97) erVar).n();
                break;
        }
    }

    @Override // o97
    public final void g(t97 t97Var) {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 0:
                ((z77) erVar).dismiss();
                break;
            case 2:
                ((v87) erVar).dismiss();
                break;
            case 3:
                g97 g97Var = (g97) erVar;
                g97Var.r = t97Var;
                g97Var.o();
                g97Var.l();
                break;
        }
    }

    @Override // o97
    public final void i() {
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 1:
                ((l87) erVar).q(false);
                break;
            case 3:
                ((g97) erVar).n();
                break;
        }
    }

    @Override // o97
    public final void k(t97 t97Var) {
        y87 y87Var;
        byte b = this.a;
        er erVar = this.b;
        switch (b) {
            case 1:
                l87 l87Var = (l87) erVar;
                SeekBar seekBar = (SeekBar) l87Var.l0.get(t97Var);
                int i = t97Var.p;
                short s = l87.J0;
                if (seekBar != null && l87Var.g0 != t97Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = g97.n0;
                g97 g97Var = (g97) erVar;
                if (g97Var.Q != t97Var && (y87Var = (y87) g97Var.P.get(t97Var.c)) != null) {
                    int i3 = y87Var.v.p;
                    y87Var.u(i3 == 0);
                    y87Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
