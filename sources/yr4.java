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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yr4 extends FrameLayout implements z94, vsb {
    public int E;
    public int F;
    public float G;
    public float H;
    public boolean I;
    public final qm0 a;
    public final qm0 b;
    public final u69 c;
    public final RadialProgressView d;
    public final ysb e;
    public ArrayList f;
    public final boolean h;
    public final e25 n;
    public final ul0 r;
    public final wb1 s;
    public rf0 w;
    public int x;
    public boolean y;

    public yr4(ysb ysbVar, Context context, boolean z) {
        super(context);
        q53 q53Var = q53.h;
        this.a = new qm0(0, this, q53Var, 380L, true);
        this.b = new qm0(1, this, q53Var, 380L, false);
        this.e = ysbVar;
        this.h = z;
        u69 u69Var = new u69(context);
        this.c = u69Var;
        u69Var.setScaleType(ImageView.ScaleType.CENTER);
        addView(u69Var, uxe.c(-1.0f, -1));
        RadialProgressView radialProgressView = new RadialProgressView(context, null);
        this.d = radialProgressView;
        radialProgressView.setSize(gl.M(18.0f));
        radialProgressView.setStrokeWidth(2.0f);
        addView(radialProgressView, uxe.c(-1.0f, -1));
        d(radialProgressView, 0.0f);
        f4f.a(this);
        if (z) {
            wb1 wb1Var = new wb1(ctb.h5, null);
            this.s = wb1Var;
            e25 e25Var = new e25();
            this.n = e25Var;
            ul0 ul0Var = new ul0(e25Var, e25Var, e25Var);
            this.r = ul0Var;
            ul0Var.q(wb1Var);
            float O = gl.O(0.4f);
            float O2 = gl.O(0.4f);
            tl0 tl0Var = ul0Var.S;
            tl0Var.i = O;
            tl0Var.j = O2;
            ul0Var.Q = null;
            yo8.r(ul0Var, gl.M(18.0f), 5.66f);
        } else {
            setOutlineProvider(bnc.a);
            setTranslationZ(gl.O(0.5f));
        }
        updateColors();
    }

    public static FrameLayout.LayoutParams b() {
        return uxe.d(48, 48.0f, (ve6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static FrameLayout.LayoutParams c() {
        return uxe.d(48, 48.0f, (ve6.a0 ? 3 : 5) | 80, 20.0f, 0.0f, 20.0f, 14.0f);
    }

    public static void d(View view, float f) {
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        view.setScaleX(gl.S1(0.4f, 1.0f, f));
        view.setScaleY(gl.S1(0.4f, 1.0f, f));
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
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.draw(canvas);
        }
        super.draw(canvas);
    }

    public final void e(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        this.b.a(z, z2);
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
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.setBounds(0, 0, i, i2);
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

    @Override // vsb
    public final void updateColors() {
        RadialProgressView radialProgressView;
        u69 u69Var = this.c;
        if (u69Var == null || (radialProgressView = this.d) == null) {
            return;
        }
        boolean z = this.w != null && getBackground() == this.w;
        boolean z2 = this.h;
        ysb ysbVar = this.e;
        if (!z2) {
            int i = ctb.O9;
            int v0 = ctb.v0(i, ysbVar);
            if (v0 != this.x || !this.y) {
                this.x = v0;
                this.y = true;
                u69Var.setColorFilter(v0, PorterDuff.Mode.SRC_IN);
            }
            radialProgressView.setProgressColor(ctb.v0(i, ysbVar));
            int v02 = ctb.v0(ctb.Fi, ysbVar);
            int v03 = ctb.v0(ctb.Hi, ysbVar);
            if (!z) {
                this.E = v02;
                this.F = v03;
                rf0 h0 = ctb.h0(gl.M(48.0f), v02, v03);
                this.w = h0;
                setBackground(h0);
                return;
            }
            if (v02 == this.E && v03 == this.F) {
                return;
            }
            this.E = v02;
            this.F = v03;
            ctb.F1(this.w, v02, false);
            ctb.F1(this.w, v03, true);
            this.w.invalidateSelf();
            return;
        }
        int i2 = ctb.v8;
        int v04 = ctb.v0(i2, ysbVar);
        if (v04 != this.x || !this.y) {
            this.x = v04;
            this.y = true;
            u69Var.setColorFilter(v04, PorterDuff.Mode.SRC_IN);
        }
        radialProgressView.setProgressColor(ctb.v0(i2, ysbVar));
        e25 e25Var = this.n;
        if (e25Var != null) {
            e25Var.a(ctb.w0(null, ctb.d6, false));
        }
        wb1 wb1Var = this.s;
        if (wb1Var != null) {
            wb1Var.d();
        }
        ul0 ul0Var = this.r;
        if (ul0Var != null) {
            ul0Var.updateColors();
        }
        invalidate();
        int M = gl.M(18.0f);
        int v05 = ctb.v0(ctb.i6, ysbVar);
        if (z) {
            if (v05 != this.F) {
                this.F = v05;
                ctb.F1(this.w, v05, true);
                return;
            }
            return;
        }
        this.F = v05;
        int M2 = gl.M(6.0f);
        rf0 W = ctb.W(M, v05, M2, M2, M2, M2);
        this.w = W;
        setBackground(W);
    }

    @Override // z94
    public final void v(int i, float f, float f2, aa4 aa4Var) {
        int i2 = 0;
        if (i == 0) {
            d(this, f);
            setClickable(f >= 0.99f);
            setAdditionalTranslationY((1.0f - f) * gl.M(this.h ? 64.0f : 40.0f));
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

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // z94
    public final void D(float f, int i) {
    }

    public yr4(Context context, ysb ysbVar) {
        this(ysbVar, context, false);
    }
}
