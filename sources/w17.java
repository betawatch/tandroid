// default package

import android.widget.SeekBar;
import j$.util.DesugarCollections;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class w17 extends n37 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq b;

    public /* synthetic */ w17(dq dqVar, byte b) {
        this.a = b;
        this.b = dqVar;
    }

    @Override // n37
    public final void d(s37 s37Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((z17) dqVar).f();
                break;
            case 2:
                ((v27) dqVar).e();
                break;
            case 3:
                ((g37) dqVar).n();
                break;
        }
    }

    @Override // n37
    public final void e(s37 s37Var) {
        en4 b;
        i37 i37Var;
        byte b2 = this.a;
        dq dqVar = this.b;
        switch (b2) {
            case 0:
                ((z17) dqVar).f();
                break;
            case 1:
                ((l27) dqVar).q(true);
                break;
            case 2:
                ((v27) dqVar).e();
                break;
            default:
                g37 g37Var = (g37) dqVar;
                if (s37Var == g37Var.r && s37.a() != null) {
                    r37 r37Var = s37Var.a;
                    u37.b();
                    for (s37 s37Var2 : DesugarCollections.unmodifiableList(r37Var.b)) {
                        if (!DesugarCollections.unmodifiableList(g37Var.r.v).contains(s37Var2) && (b = g37Var.r.b(s37Var2)) != null && (i37Var = (i37) b.b) != null && i37Var.d && !g37Var.w.contains(s37Var2)) {
                            g37Var.o();
                            g37Var.l();
                            break;
                        }
                    }
                }
                g37Var.n();
                break;
        }
    }

    @Override // n37
    public final void f(s37 s37Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((z17) dqVar).f();
                break;
            case 2:
                ((v27) dqVar).e();
                break;
            case 3:
                ((g37) dqVar).n();
                break;
        }
    }

    @Override // n37
    public final void g(s37 s37Var) {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 0:
                ((z17) dqVar).dismiss();
                break;
            case 2:
                ((v27) dqVar).dismiss();
                break;
            case 3:
                g37 g37Var = (g37) dqVar;
                g37Var.r = s37Var;
                g37Var.o();
                g37Var.l();
                break;
        }
    }

    @Override // n37
    public final void i() {
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                ((l27) dqVar).q(false);
                break;
            case 3:
                ((g37) dqVar).n();
                break;
        }
    }

    @Override // n37
    public final void k(s37 s37Var) {
        y27 y27Var;
        byte b = this.a;
        dq dqVar = this.b;
        switch (b) {
            case 1:
                l27 l27Var = (l27) dqVar;
                SeekBar seekBar = (SeekBar) l27Var.i0.get(s37Var);
                int i = s37Var.p;
                short s = l27.G0;
                if (seekBar != null && l27Var.d0 != s37Var) {
                    seekBar.setProgress(i);
                    break;
                }
                break;
            case 3:
                int i2 = g37.k0;
                g37 g37Var = (g37) dqVar;
                if (g37Var.N != s37Var && (y27Var = (y27) g37Var.M.get(s37Var.c)) != null) {
                    int i3 = y27Var.v.p;
                    y27Var.u(i3 == 0);
                    y27Var.x.setProgress(i3);
                    break;
                }
                break;
        }
    }
}
