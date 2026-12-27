// default package

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class wi0 {
    public final da5 a;
    public final ab5 b;
    public final go0 c;
    public final go0 d;
    public final go0 e;
    public final bb5 f;
    public final go0 g;
    public final s95 h;
    public final eb5 i;
    public final eb5 j;
    public Runnable k;
    public final va5 l;
    public boolean m;
    public FrameLayout n;
    public ViewGroup o;
    public yu5 p;

    public wi0(da5 da5Var, aa5 aa5Var) {
        this.a = da5Var;
        da5Var.a = new tg0(this, (byte) 2);
        ab5 ab5Var = new ab5();
        this.b = ab5Var;
        ab5Var.a(aa5Var.h());
        da5Var.G.add(new ba5(ab5Var, aa5Var));
        this.d = new go0(ab5Var, ab5Var, ab5Var);
        if (Build.VERSION.SDK_INT < 31) {
            this.l = cb5.a;
            this.h = null;
            this.i = null;
            this.j = null;
            go0 go0Var = new go0(ab5Var, ab5Var, ab5Var);
            this.c = go0Var;
            go0Var.j = da5Var;
            this.f = null;
            this.e = go0Var;
            this.g = go0Var;
            return;
        }
        s95 s95Var = new s95();
        this.h = s95Var;
        eb5 eb5Var = new eb5(ab5Var);
        eb5Var.f = ab5Var;
        eb5Var.h = s95Var.d(2);
        this.i = eb5Var;
        eb5 eb5Var2 = new eb5(ab5Var);
        this.j = eb5Var2;
        eb5Var2.f = ab5Var;
        eb5Var2.h = s95Var.d(3);
        go0 go0Var2 = new go0(eb5Var, eb5Var2, ab5Var);
        this.c = go0Var2;
        go0Var2.j = da5Var;
        go0Var2.k = true;
        bb5 bb5Var = new bb5(eb5Var, eb5Var2);
        this.f = bb5Var;
        go0 go0Var3 = new go0(eb5Var2, eb5Var2, ab5Var);
        this.g = go0Var3;
        go0Var3.j = da5Var;
        go0 go0Var4 = new go0(bb5Var, eb5Var2, ab5Var);
        this.e = go0Var4;
        go0Var4.j = da5Var;
        go0Var4.k = true;
        this.l = s95Var.d(1);
    }

    public static ja5 a(da5 da5Var, va5 va5Var, ab5 ab5Var, View view) {
        ja5 ja5Var = new ja5(va5Var);
        ka5 ka5Var = new ka5(an.M(32.0f));
        ka5 ka5Var2 = new ka5(an.M(56.0f));
        ka5 ka5Var3 = new ka5(an.M(48.0f));
        if (ja5Var.y != 1) {
            ja5Var.y = 1;
            ja5Var.w = true;
            ja5Var.x = true;
            ja5Var.invalidateSelf();
        }
        ja5Var.K = ab5Var;
        ja5Var.w = true;
        ja5Var.updateColors();
        ja5Var.invalidateSelf();
        ja5Var.M = (short) 160;
        ab5 ab5Var2 = ja5Var.K;
        if (ab5Var2 != null) {
            ja5Var.L = fqd.q1(0.627451f, ab5Var2.b);
        }
        ja5Var.w = true;
        ja5Var.invalidateSelf();
        ja5Var.H = ka5Var;
        ja5Var.w = true;
        ja5Var.invalidateSelf();
        ja5Var.I = ka5Var2;
        ja5Var.w = true;
        ja5Var.invalidateSelf();
        ja5Var.O = (short) 210;
        ab5 ab5Var3 = ja5Var.K;
        if (ab5Var3 != null) {
            ja5Var.N = fqd.q1(0.8235294f, ab5Var3.b);
        }
        ja5Var.x = true;
        ja5Var.invalidateSelf();
        ja5Var.J = ka5Var3;
        ja5Var.x = true;
        ja5Var.invalidateSelf();
        da5Var.c.add(new ca5(view, ja5Var));
        return ja5Var;
    }

    public static ja5 c(da5 da5Var, va5 va5Var, ab5 ab5Var, View view, int i, int i2, int i3) {
        ja5 ja5Var = new ja5(va5Var);
        if (ja5Var.y != 4) {
            ja5Var.y = 4;
            ja5Var.w = true;
            ja5Var.x = true;
            ja5Var.invalidateSelf();
        }
        ja5Var.K = ab5Var;
        ja5Var.w = true;
        ja5Var.updateColors();
        ja5Var.invalidateSelf();
        ja5Var.M = (short) 160;
        ab5 ab5Var2 = ja5Var.K;
        if (ab5Var2 != null) {
            ja5Var.L = fqd.q1(0.627451f, ab5Var2.b);
        }
        ja5Var.w = true;
        ja5Var.invalidateSelf();
        ja5Var.H = new ka5(i);
        ja5Var.w = true;
        ja5Var.invalidateSelf();
        ja5Var.I = new ka5(i2);
        ja5Var.w = true;
        ja5Var.invalidateSelf();
        ja5Var.O = (short) 210;
        ab5 ab5Var3 = ja5Var.K;
        if (ab5Var3 != null) {
            ja5Var.N = fqd.q1(0.8235294f, ab5Var3.b);
        }
        ja5Var.x = true;
        ja5Var.invalidateSelf();
        ja5Var.J = new ka5(i3);
        ja5Var.x = true;
        ja5Var.invalidateSelf();
        da5Var.c.add(new ca5(view, ja5Var));
        return ja5Var;
    }

    public static int g(int i) {
        return Math.max(an.M(8.0f), an.M(48.0f) - i);
    }

    public static int h(int i) {
        int currentActionBarHeight = a.getCurrentActionBarHeight();
        return an.M(7.0f) + ((i + currentActionBarHeight) - ((currentActionBarHeight - an.M(46.0f)) / 2));
    }

    public static void i(ViewGroup viewGroup, int i, int i2, int i3, int i4) {
        int i5 = -g(i);
        int i6 = (i + i3) - i5;
        int i7 = -g(i2);
        an.A3(viewGroup, 0, i5, 0, i7);
        viewGroup.setPadding(0, i6, 0, (i2 + i4) - i7);
    }

    public final ja5 b(View view) {
        return a(this.a, this.l, this.b, view);
    }

    public final ja5 d(View view) {
        return c(this.a, this.l, this.b, view, an.M(28.0f), an.M(40.0f), an.M(30.0f));
    }

    public final eb5 e() {
        if (da5.f().a) {
            return this.j;
        }
        return null;
    }

    public final eb5 f() {
        if (da5.f().a) {
            return this.i;
        }
        return null;
    }

    public final void j(FrameLayout frameLayout, pn9 pn9Var, View view, bqd bqdVar) {
        this.n = frameLayout;
        this.o = pn9Var;
        pn9Var.setCaptureSectionsDecoratorAllowed(true);
        this.p = new vi0(pn9Var, frameLayout, (byte) 1);
        this.a.b(pn9Var);
        pn9Var.setClipToPadding(false);
        l(frameLayout, view, bqdVar);
    }

    public final void k(FrameLayout frameLayout, View view, bqd bqdVar) {
        this.n = frameLayout;
        this.o = null;
        l(frameLayout, view, bqdVar);
    }

    public final void l(FrameLayout frameLayout, View view, bqd bqdVar) {
        if (view != null) {
            an.F2(view);
            frameLayout.addView(view, hyg.e(-1, -2, 48));
            boolean z = view instanceof o3b;
            go0 go0Var = this.c;
            if (z) {
                o3b o3bVar = (o3b) view;
                o3bVar.setExtraHeight(an.M(6.0f));
                jo0 m = d0g.m(bqdVar);
                o3bVar.d0 = go0Var;
                o3bVar.e0 = m;
                o3bVar.C();
                o3bVar.E0 = this.e;
                o3bVar.F0 = this.f;
                return;
            }
            if (view instanceof a) {
                a aVar = (a) view;
                aVar.setAddToContainer(false);
                aVar.setCenterTitleAndGlass(true);
                aVar.setExtraHeight(an.M(6.0f));
                aVar.X0 = true;
                aVar.U(go0Var, d0g.m(bqdVar), false);
            }
        }
    }
}
