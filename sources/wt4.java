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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wt4 extends FrameLayout implements qb4, zxb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final on0 a;
    public final on0 b;
    public final jb9 c;
    public final RadialProgressView d;
    public final cyb e;
    public ArrayList f;
    public final boolean h;
    public final l55 n;
    public final rm0 r;
    public final wc1 s;
    public zv9 w;
    public int x;
    public boolean y;

    public wt4(cyb cybVar, Context context, boolean z) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.e = cybVar;
        this.h = z;
        jb9 jb9Var = new jb9(context);
        this.c = jb9Var;
        jb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(jb9Var, l3f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, l3f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        v9f.a(this);
        if (z) {
            wc1 wc1Var = new wc1(gyb.b5, null);
            this.s = wc1Var;
            l55 l55Var = new l55();
            this.n = l55Var;
            rm0 rm0Var = new rm0(l55Var, l55Var, l55Var);
            this.r = rm0Var;
            rm0Var.q(wc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            qm0 qm0Var = rm0Var.T;
            qm0Var.i = O;
            qm0Var.j = O2;
            rm0Var.R = null;
            ft8.s(rm0Var, bm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(lsc.a);
            setTranslationZ(bm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return l3f.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return l3f.d(48, 48.0f, (ki6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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

    @Override // zxb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        jb9 jb9Var = this.c;
        if (jb9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        cyb cybVar = this.e;
        if (!z2) {
            int i = gyb.I9;
            int u0 = gyb.u0(i, cybVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                jb9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(gyb.u0(i, cybVar));
            int u02 = gyb.u0(gyb.xi, cybVar);
            int u03 = gyb.u0(gyb.zi, cybVar);
            if (!z) {
                this.E = u02;
                this.F = u03;
                zv9 f0 = gyb.f0(bm.M(48.0f), u02, u03);
                this.w = f0;
                setBackground(f0);
                return;
            }
            if (u02 == this.E && u03 == this.F) {
                return;
            }
            this.E = u02;
            this.F = u03;
            gyb.F1(this.w, u02, false);
            gyb.F1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = gyb.p8;
        int u04 = gyb.u0(i2, cybVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            jb9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(gyb.u0(i2, cybVar));
        l55 l55Var = this.n;
        if (l55Var != null) {
            l55Var.a(gyb.v0(null, gyb.X5, false));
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
        int u05 = gyb.u0(gyb.c6, cybVar);
        if (z) {
            if (u05 != this.F) {
                this.F = u05;
                gyb.F1(this.w, u05, true);
                return;
            }
            return;
        }
        this.F = u05;
        int M2 = bm.M(6.0f);
        zv9 T = gyb.T(M, u05, M2, M2, M2, M2);
        this.w = T;
        setBackground(T);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // qb4
    public final void E(float f, int i) {
    }

    public wt4(Context context, cyb cybVar) {
        this(cybVar, context, false);
    }
}
