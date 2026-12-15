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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vt4 extends FrameLayout implements pb4, vxb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final on0 a;
    public final on0 b;
    public final gb9 c;
    public final RadialProgressView d;
    public final yxb e;
    public ArrayList f;
    public final boolean h;
    public final i55 n;
    public final rm0 r;
    public final wc1 s;
    public wv9 w;
    public int x;
    public boolean y;

    public vt4(yxb yxbVar, Context context, boolean z) {
        super(context);
        f73 f73Var = f73.h;
        this.a = new on0(0, this, f73Var, 380L, true);
        this.b = new on0(1, this, f73Var, 380L, false);
        this.e = yxbVar;
        this.h = z;
        gb9 gb9Var = new gb9(context);
        this.c = gb9Var;
        gb9Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(gb9Var, h3f.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(bm.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, h3f.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        r9f.a(this);
        if (z) {
            wc1 wc1Var = new wc1(cyb.b5, null);
            this.s = wc1Var;
            i55 i55Var = new i55();
            this.n = i55Var;
            rm0 rm0Var = new rm0(i55Var, i55Var, i55Var);
            this.r = rm0Var;
            rm0Var.q(wc1Var);
            float O = bm.O(0.4f);
            float O2 = bm.O(0.4f);
            qm0 qm0Var = rm0Var.T;
            qm0Var.i = O;
            qm0Var.j = O2;
            rm0Var.R = null;
            ct8.s(rm0Var, bm.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(hsc.a);
            setTranslationZ(bm.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return h3f.d(48, 48.0f, (hi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return h3f.d(48, 48.0f, (hi6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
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

    @Override // pb4
    public final void u(int i, float f, float f2, qb4 qb4Var) {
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

    @Override // vxb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        gb9 gb9Var = this.c;
        if (gb9Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        yxb yxbVar = this.e;
        if (!z2) {
            int i = cyb.I9;
            int u0 = cyb.u0(i, yxbVar);
            if (u0 != this.x || !this.y) {
                this.x = u0;
                this.y = true;
                gb9Var.setColorFilter(u0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(cyb.u0(i, yxbVar));
            int u02 = cyb.u0(cyb.xi, yxbVar);
            int u03 = cyb.u0(cyb.zi, yxbVar);
            if (!z) {
                this.E = u02;
                this.F = u03;
                wv9 f0 = cyb.f0(bm.M(48.0f), u02, u03);
                this.w = f0;
                setBackground(f0);
                return;
            }
            if (u02 == this.E && u03 == this.F) {
                return;
            }
            this.E = u02;
            this.F = u03;
            cyb.F1(this.w, u02, false);
            cyb.F1(this.w, u03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = cyb.p8;
        int u04 = cyb.u0(i2, yxbVar);
        if (u04 != this.x || !this.y) {
            this.x = u04;
            this.y = true;
            gb9Var.setColorFilter(u04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(cyb.u0(i2, yxbVar));
        i55 i55Var = this.n;
        if (i55Var != null) {
            i55Var.a(cyb.v0(null, cyb.X5, false));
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
        int u05 = cyb.u0(cyb.c6, yxbVar);
        if (z) {
            if (u05 != this.F) {
                this.F = u05;
                cyb.F1(this.w, u05, true);
                return;
            }
            return;
        }
        this.F = u05;
        int M2 = bm.M(6.0f);
        wv9 T = cyb.T(M, u05, M2, M2, M2, M2);
        this.w = T;
        setBackground(T);
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // pb4
    public final void E(float f, int i) {
    }

    public vt4(Context context, yxb yxbVar) {
        this(yxbVar, context, false);
    }
}
