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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class wy4 extends FrameLayout implements hg4, e8c {
    public int H;
    public int I;
    public float J;
    public float K;
    public boolean L;
    public final fp0 a;
    public final fp0 b;
    public final yj9 c;
    public final RadialProgressView d;
    public final h8c e;
    public ArrayList f;
    public final boolean h;
    public final hb5 n;
    public final io0 r;
    public final me1 s;
    public l4a w;
    public int x;
    public boolean y;

    public wy4(h8c h8cVar, Context context, boolean z) {
        super(context);
        m93 m93Var = m93.h;
        this.a = new fp0(0, this, m93Var, 380L, true);
        this.b = new fp0(1, this, m93Var, 380L, false);
        this.e = h8cVar;
        this.h = z;
        yj9 yj9Var = new yj9(context);
        this.c = yj9Var;
        yj9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(yj9Var, mgf.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(cn.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, mgf.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        anf.a(this);
        if (z) {
            me1 me1Var = new me1(l8c.b5, null);
            this.s = me1Var;
            hb5 hb5Var = new hb5();
            this.n = hb5Var;
            io0 io0Var = new io0(hb5Var, hb5Var, hb5Var);
            this.r = io0Var;
            io0Var.q(me1Var);
            float O = cn.O(0.4f);
            float O2 = cn.O(0.4f);
            ho0 ho0Var = io0Var.V;
            ho0Var.i = O;
            ho0Var.j = O2;
            io0Var.T = null;
            j19.s(io0Var, cn.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(d5d.a);
            setTranslationZ(cn.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return mgf.d(48, 48.0f, (xo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return mgf.d(48, 48.0f, (xo6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(cn.V1(0.4f, 1.0f, f));
        view.setScaleY(cn.V1(0.4f, 1.0f, f));
        view.setVisibility(f > 0.0f ? 0 : 8);
    }

    private void setAdditionalTranslationY(float f) {
        if (this.J != f) {
            this.L = true;
            super.setTranslationY(this.K + f);
            this.L = false;
            this.J = f;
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
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.draw(canvas);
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
        return this.L ? super.getTranslationY() : this.K;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.setBounds(0, 0, i, i2);
        }
    }

    public void setImageResource(int i) {
        this.c.setImageResource(i);
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        if (this.K != f) {
            this.L = true;
            super.setTranslationY(this.J + f);
            this.L = false;
            this.K = f;
        }
    }

    @Override // e8c
    public final void updateColors() {
        RadialProgressView radialProgressView;
        yj9 yj9Var = this.c;
        if (yj9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        h8c h8cVar = this.e;
        if (!z2) {
            int i = l8c.I9;
            int u0 = l8c.u0(i, h8cVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                yj9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(l8c.u0(i, h8cVar));
            int u02 = l8c.u0(l8c.xi, h8cVar);
            int u03 = l8c.u0(l8c.zi, h8cVar);
            if (!z) {
                this.H = u02;
                this.I = u03;
                l4a g0 = l8c.g0(cn.M(48.0f), u02, u03);
                this.w = g0;
                setBackground(g0);
                return;
            }
            if (u02 == this.H && u03 == this.I) {
                return;
            }
            this.H = u02;
            this.I = u03;
            l8c.G1(this.w, u02, false);
            l8c.G1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = l8c.p8;
        int u04 = l8c.u0(i2, h8cVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            yj9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(l8c.u0(i2, h8cVar));
        hb5 hb5Var = this.n;
        if (hb5Var != null) {
            hb5Var.a(l8c.v0(null, l8c.X5, false));
        }
        me1 me1Var = this.s;
        if (me1Var != null) {
            me1Var.d();
        }
        io0 io0Var = this.r;
        if (io0Var != null) {
            io0Var.updateColors();
        }
        invalidate();
        int M = cn.M(18.0f);
        int u05 = l8c.u0(l8c.c6, h8cVar);
        if (z) {
            if (u05 != this.I) {
                this.I = u05;
                l8c.G1(this.w, u05, true);
                return;
            }
            return;
        }
        this.I = u05;
        int M2 = cn.M(6.0f);
        l4a U = l8c.U(M, u05, M2, M2, M2, M2);
        this.w = U;
        setBackground(U);
    }

    @Override // hg4
    public final void w(int i, float f, float f2, ig4 ig4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * cn.M(this.h ? 64.0f : 40.0f));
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

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // hg4
    public final void v0(float f, int i) {
    }

    public wy4(Context context, h8c h8cVar) {
        this(h8cVar, context, false);
    }
}
