// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.ui.Components.RadialProgressView;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wt4 extends FrameLayout implements nb4, h0c {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final mn0 a;
    public final mn0 b;
    public final fd9 c;
    public final RadialProgressView d;
    public final k0c e;
    public ArrayList f;
    public final boolean h;
    public final u55 n;
    public final qm0 r;
    public final tc1 s;
    public tx9 w;
    public int x;
    public boolean y;

    public wt4(k0c k0cVar, Context context, boolean z) {
        super(context);
        a73 a73Var = a73.h;
        this.a = new mn0(0, this, a73Var, 380L, true);
        this.b = new mn0(1, this, a73Var, 380L, false);
        this.e = k0cVar;
        this.h = z;
        fd9 fd9Var = new fd9(context);
        this.c = fd9Var;
        fd9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(fd9Var, n6f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, n6f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        bdf.a(this);
        if (z) {
            tc1 tc1Var = new tc1(p0c.b5, null);
            this.s = tc1Var;
            u55 u55Var = new u55();
            this.n = u55Var;
            qm0 qm0Var = new qm0(u55Var, u55Var, u55Var);
            this.r = qm0Var;
            qm0Var.q(tc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            pm0 pm0Var = qm0Var.S;
            pm0Var.i = O;
            pm0Var.j = O2;
            qm0Var.Q = null;
            vu8.s(qm0Var, bm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(svc.a);
            setTranslationZ(bm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return n6f.d(48, 48.0f, (wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return n6f.d(48, 48.0f, (wi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(bm.V1(0.4f, 1.0f, f));
        view.setScaleY(bm.V1(0.4f, 1.0f, f));
        view.setVisibility(f > 0.0f ? 0 : 8);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.G != f) {
            this.I = true;
            super.setTranslationY(this.H + f);
            this.I = false;
            this.G = f;
        }
    }

    public final void a(View view) {
        ArrayList arrayList = this.f;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f = arrayList;
        }
        arrayList.add(view);
        d(view, 1.0f - this.b.e);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public boolean getButtonVisible() {
        return this.a.f;
    }

    public boolean getProgressVisible() {
        return this.b.f;
    }

    @Override // android.view.View
    public float getTranslationY() {
        return this.I ? super.getTranslationY() : this.H;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (this.H != f) {
            this.I = true;
            super.setTranslationY(this.G + f);
            this.I = false;
            this.H = f;
        }
    }

    @Override // h0c
    public final void updateColors() {
        RadialProgressView radialProgressView;
        fd9 fd9Var = this.c;
        if (fd9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        k0c k0cVar = this.e;
        if (!z2) {
            int i = p0c.I9;
            int u0 = p0c.u0(i, k0cVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                fd9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(p0c.u0(i, k0cVar));
            int u02 = p0c.u0(p0c.xi, k0cVar);
            int u03 = p0c.u0(p0c.zi, k0cVar);
            if (!z) {
                this.E = u02;
                this.F = u03;
                tx9 g0 = p0c.g0(bm.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.E && u03 == this.F) {
                return;
            }
            this.E = u02;
            this.F = u03;
            p0c.F1(this.w, u02, false);
            p0c.F1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = p0c.p8;
        int u04 = p0c.u0(i2, k0cVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            fd9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(p0c.u0(i2, k0cVar));
        u55 u55Var = this.n;
        if (u55Var != null) {
            u55Var.a(p0c.v0(null, p0c.X5, false));
        }
        tc1 tc1Var = this.s;
        if (tc1Var != null) {
            tc1Var.d();
        }
        qm0 qm0Var = this.r;
        if (qm0Var != null) {
            qm0Var.updateColors();
        }
        invalidate();
        int M = bm.M(18.0f);
        int u05 = p0c.u0(p0c.c6, k0cVar);
        if (z) {
            if (u05 != this.F) {
                this.F = u05;
                p0c.F1(this.w, u05, true);
                return;
            }
            return;
        }
        this.F = u05;
        int M2 = bm.M(6.0f);
        tx9 U = p0c.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // nb4
    public final void y(int i, float f, float f2, ob4 ob4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * bm.M(this.h ? 64.0f : 40.0f));
        } else if (i == 1) {
            d(this.d, f);
            float f3 = 1.0f - f;
            d(this.c, f3);
            ArrayList arrayList = this.f;
            if (arrayList != null) {
                int size = arrayList.size();
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    d((View) obj, f3);
                }
            }
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // nb4
    public final void o0(float f, int i) {
    }

    public wt4(Context context, k0c k0cVar) {
        this(k0cVar, context, false);
    }
}
