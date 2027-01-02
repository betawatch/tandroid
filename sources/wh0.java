// default package

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wh0 {
    public final n15 a;
    public final k25 b;
    public final bn0 c;
    public final bn0 d;
    public final bn0 e;
    public final l25 f;
    public final bn0 g;
    public final c15 h;
    public final o25 i;
    public final o25 j;
    public Runnable k;
    public final f25 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public jk5 p;

    public wh0(n15 n15Var, k15 k15Var) {
        this.a = n15Var;
        n15Var.a = new tf0(this, (byte) 2);
        k25 k25Var = new k25();
        this.b = k25Var;
        k25Var.a(k15Var.j());
        n15Var.G.add(new l15(k25Var, k15Var));
        this.d = new bn0(k25Var, k25Var, k25Var);
        if (Build.VERSION.SDK_INT < 31) {
            this.l = m25.a;
            this.h = null;
            this.i = null;
            this.j = null;
            bn0 bn0Var = new bn0(k25Var, k25Var, k25Var);
            this.c = bn0Var;
            bn0Var.j = n15Var;
            this.f = null;
            this.e = bn0Var;
            this.g = bn0Var;
            return;
        }
        c15 c15Var = new c15();
        this.h = c15Var;
        o25 o25Var = new o25(k25Var);
        o25Var.f = k25Var;
        o25Var.h = c15Var.d(2);
        this.i = o25Var;
        o25 o25Var2 = new o25(k25Var);
        this.j = o25Var2;
        o25Var2.f = k25Var;
        o25Var2.h = c15Var.d(3);
        bn0 bn0Var2 = new bn0(o25Var, o25Var2, k25Var);
        this.c = bn0Var2;
        bn0Var2.j = n15Var;
        bn0Var2.k = true;
        l25 l25Var = new l25(o25Var, o25Var2);
        this.f = l25Var;
        bn0 bn0Var3 = new bn0(o25Var2, o25Var2, k25Var);
        this.g = bn0Var3;
        bn0Var3.j = n15Var;
        bn0 bn0Var4 = new bn0(l25Var, o25Var2, k25Var);
        this.e = bn0Var4;
        bn0Var4.j = n15Var;
        bn0Var4.k = true;
        this.l = c15Var.d(1);
    }

    public static t15 a(n15 n15Var, f25 f25Var, k25 k25Var, View view) {
        t15 t15Var = new t15(f25Var);
        u15 u15Var = new u15(pm.M(32.0f));
        u15 u15Var2 = new u15(pm.M(56.0f));
        u15 u15Var3 = new u15(pm.M(48.0f));
        if (t15Var.y != 1) {
            t15Var.y = 1;
            t15Var.w = true;
            t15Var.x = true;
            t15Var.invalidateSelf();
        }
        t15Var.K = k25Var;
        t15Var.w = true;
        t15Var.updateColors();
        t15Var.invalidateSelf();
        t15Var.M = (short) 160;
        k25 k25Var2 = t15Var.K;
        if (k25Var2 != null) {
            t15Var.L = eve.q1(0.627451f, k25Var2.b);
        }
        t15Var.w = true;
        t15Var.invalidateSelf();
        t15Var.H = u15Var;
        t15Var.w = true;
        t15Var.invalidateSelf();
        t15Var.I = u15Var2;
        t15Var.w = true;
        t15Var.invalidateSelf();
        t15Var.O = (short) 210;
        k25 k25Var3 = t15Var.K;
        if (k25Var3 != null) {
            t15Var.N = eve.q1(0.8235294f, k25Var3.b);
        }
        t15Var.x = true;
        t15Var.invalidateSelf();
        t15Var.J = u15Var3;
        t15Var.x = true;
        t15Var.invalidateSelf();
        n15Var.c.add(new m15(view, t15Var));
        return t15Var;
    }

    public static t15 c(n15 n15Var, f25 f25Var, k25 k25Var, View view, int i, int i2, int i3) {
        t15 t15Var = new t15(f25Var);
        if (t15Var.y != 4) {
            t15Var.y = 4;
            t15Var.w = true;
            t15Var.x = true;
            t15Var.invalidateSelf();
        }
        t15Var.K = k25Var;
        t15Var.w = true;
        t15Var.updateColors();
        t15Var.invalidateSelf();
        t15Var.M = (short) 160;
        k25 k25Var2 = t15Var.K;
        if (k25Var2 != null) {
            t15Var.L = eve.q1(0.627451f, k25Var2.b);
        }
        t15Var.w = true;
        t15Var.invalidateSelf();
        t15Var.H = new u15(i);
        t15Var.w = true;
        t15Var.invalidateSelf();
        t15Var.I = new u15(i2);
        t15Var.w = true;
        t15Var.invalidateSelf();
        t15Var.O = (short) 210;
        k25 k25Var3 = t15Var.K;
        if (k25Var3 != null) {
            t15Var.N = eve.q1(0.8235294f, k25Var3.b);
        }
        t15Var.x = true;
        t15Var.invalidateSelf();
        t15Var.J = new u15(i3);
        t15Var.x = true;
        t15Var.invalidateSelf();
        n15Var.c.add(new m15(view, t15Var));
        return t15Var;
    }

    public static int g(int i) {
        return Math.max(pm.M(8.0f), pm.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return pm.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - pm.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = (i + i3) - i5;
        int i7 = -g(i2);
        pm.A3(viewGroup, 0, i5, 0, i7);
        viewGroup.setPadding(0, i6, 0, (i2 + i4) - i7);
    }

    public final t15 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final t15 d(View view) {
        return c(this.a, this.l, this.b, view, pm.M(28.0f), pm.M(40.0f), pm.M(30.0f));
    }

    public final o25 e() {
        if (n15.f().a) {
            return this.j;
        }
        return null;
    }

    public final o25 f() {
        if (n15.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, a89 a89Var, View view, ave aveVar) {
        this.n = frameLayout;
        this.o = a89Var;
        a89Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new vh0(a89Var, frameLayout, (byte) 1);
        this.a.b(a89Var);
        a89Var.setClipToPadding(false);
        l(frameLayout, view, aveVar);
    }

    public final void k(FrameLayout frameLayout, View view, ave aveVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, aveVar);
    }

    public final void l(FrameLayout frameLayout, View view, ave aveVar) {
        if (view != null) {
            pm.F2(view);
            frameLayout.addView(view, f2i.e(-1, -2, 48));
            boolean z = view instanceof sja;
            bn0 bn0Var = this.c;
            if (z) {
                sja sjaVar = (sja) view;
                sjaVar.setExtraHeight(pm.M(6.0f));
                en0 m = n3h.m(aveVar);
                sjaVar.d0 = bn0Var;
                sjaVar.e0 = m;
                sjaVar.C();
                sjaVar.E0 = this.e;
                sjaVar.F0 = this.f;
                return;
            }
            if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(pm.M(6.0f));
                aVar.X0 = true;
                aVar.U(bn0Var, n3h.m(aveVar), false);
            }
        }
    }
}
