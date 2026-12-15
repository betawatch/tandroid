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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wt4 extends FrameLayout implements qb4, xxb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final on0 a;
    public final on0 b;
    public final hb9 c;
    public final RadialProgressView d;
    public final ayb e;
    public ArrayList f;
    public final boolean h;
    public final j55 n;
    public final rm0 r;
    public final wc1 s;
    public xv9 w;
    public int x;
    public boolean y;

    public wt4(ayb aybVar, Context context, boolean z) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.e = aybVar;
        this.h = z;
        hb9 hb9Var = new hb9(context);
        this.c = hb9Var;
        hb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(hb9Var, j3f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, j3f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        t9f.a(this);
        if (z) {
            wc1 wc1Var = new wc1(eyb.b5, null);
            this.s = wc1Var;
            j55 j55Var = new j55();
            this.n = j55Var;
            rm0 rm0Var = new rm0(j55Var, j55Var, j55Var);
            this.r = rm0Var;
            rm0Var.q(wc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            qm0 qm0Var = rm0Var.T;
            qm0Var.i = O;
            qm0Var.j = O2;
            rm0Var.R = null;
            dt8.s(rm0Var, bm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(jsc.a);
            setTranslationZ(bm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return j3f.d(48, 48.0f, (ii6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return j3f.d(48, 48.0f, (ii6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(bm.U1(0.4f, 1.0f, f));
        view.setScaleY(bm.U1(0.4f, 1.0f, f));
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
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.draw(canvas);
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
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.setBounds(0, 0, i, i2);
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

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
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

    @Override // xxb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        hb9 hb9Var = this.c;
        if (hb9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        ayb aybVar = this.e;
        if (!z2) {
            int i = eyb.I9;
            int u0 = eyb.u0(i, aybVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                hb9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(eyb.u0(i, aybVar));
            int u02 = eyb.u0(eyb.xi, aybVar);
            int u03 = eyb.u0(eyb.zi, aybVar);
            if (!z) {
                this.E = u02;
                this.F = u03;
                xv9 f0 = eyb.f0(bm.M(48.0f), u02, u03);
                this.w = f0;
                setBackground(f0);
                return;
            }
            if (u02 == this.E && u03 == this.F) {
                return;
            }
            this.E = u02;
            this.F = u03;
            eyb.F1(this.w, u02, false);
            eyb.F1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = eyb.p8;
        int u04 = eyb.u0(i2, aybVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            hb9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(eyb.u0(i2, aybVar));
        j55 j55Var = this.n;
        if (j55Var != null) {
            j55Var.a(eyb.v0(null, eyb.X5, false));
        }
        wc1 wc1Var = this.s;
        if (wc1Var != null) {
            wc1Var.d();
        }
        rm0 rm0Var = this.r;
        if (rm0Var != null) {
            rm0Var.updateColors();
        }
        invalidate();
        int M = bm.M(18.0f);
        int u05 = eyb.u0(eyb.c6, aybVar);
        if (z) {
            if (u05 != this.F) {
                this.F = u05;
                eyb.F1(this.w, u05, true);
                return;
            }
            return;
        }
        this.F = u05;
        int M2 = bm.M(6.0f);
        xv9 T = eyb.T(M, u05, M2, M2, M2, M2);
        this.w = T;
        setBackground(T);
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    public wt4(Context context, ayb aybVar) {
        this(aybVar, context, false);
    }
}
