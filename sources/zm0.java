// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import j$.util.Objects;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class zm0 extends d15 implements xue {
    private static Path l0 = new Path();
    public int H;
    public int I;
    public int J;
    public int K;
    public float L;
    public float N;
    public int O;
    public int P;
    public a25 S;
    public a25 T;
    public boolean U;
    public final ym0 V;
    public tm0 W;
    public boolean X;
    public float Y;
    public float Z;
    public float a0;
    public boolean b0;
    public int c0;
    public m3h d0;
    public boolean e0;
    public final f25 f;
    public f25 f0;
    public boolean g0;
    public final f25 h;
    public final wm0 h0;
    public um0 i0;
    public vm0 j0;
    public xm0 k0;
    public final f25 n;
    public f25 r;
    public rm0 w;
    public int x;
    public int y;
    public boolean s = true;
    public float M = -1.0f;
    public int Q = fwe.b;
    public final d25 R = new d25();

    public zm0(f25 f25Var, f25 f25Var2, f25 f25Var3) {
        ym0 ym0Var = new ym0();
        this.V = ym0Var;
        this.a0 = 1.0f;
        this.c0 = n15.I;
        this.e0 = true;
        this.h0 = new wm0(this);
        this.f = f25Var;
        this.h = f25Var2;
        this.n = f25Var3;
        e25 e25Var = this.b;
        if (!e25Var.a) {
            f25Var = f25Var3;
        } else if (!this.b0 || !e25Var.b || Build.VERSION.SDK_INT < 33) {
            f25Var = f25Var2;
        }
        this.r = f25Var;
        ym0Var.i = pm.O(1.0f);
        ym0Var.j = pm.O(0.6666667f);
        this.Y = pm.O(1.0f);
        this.Z = pm.O(0.33333334f);
    }

    public static void l(Outline outline, Rect rect, float[] fArr) {
        if (t7i.a(fArr)) {
            outline.setRoundRect(rect, Math.min(fArr[0], Math.min(rect.width(), rect.height()) / 2.0f));
            return;
        }
        Path path = l0;
        if (path == null) {
            l0 = new Path();
        } else {
            path.rewind();
        }
        l0.addRoundRect(rect.left, rect.top, rect.right, rect.bottom, fArr, Path.Direction.CW);
        outline.setConvexPath(l0);
    }

    public static f25 w(f25 f25Var) {
        while (f25Var instanceof p25) {
            f25Var = ((p25) f25Var).a;
        }
        return f25Var;
    }

    @Override // d15
    public final void a() {
        m3h p = p();
        xm0 xm0Var = this.k0;
        if (p != xm0Var || xm0Var == null) {
            return;
        }
        xm0Var.e();
    }

    @Override // d15
    public final void b(Rect rect) {
        rect.set(this.V.m);
    }

    @Override // d15
    public final int c() {
        return this.O;
    }

    @Override // d15
    public final int d() {
        return this.P;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        f25 f25Var;
        int i = fwe.b;
        if (this.Q != i) {
            this.Q = i;
            try {
                updateColors();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
        int i2 = n15.I;
        if (this.c0 != i2) {
            this.c0 = i2;
            e25 f = n15.f();
            if (!Objects.equals(this.b, f)) {
                this.b = f;
                g(f);
            }
        }
        ym0 ym0Var = this.V;
        if (ym0Var.m.isEmpty()) {
            return;
        }
        m3h p = p();
        f25 f25Var2 = this.r;
        if (p == this.k0 && !canvas.isHardwareAccelerated()) {
            f25 w = w(w(this.r));
            if (Build.VERSION.SDK_INT >= 29 && (w instanceof o25) && (f25Var = ((o25) w).a) != null) {
                w = w(f25Var);
            }
            f25Var2 = w;
            p = k(f25Var2);
        }
        p.b(canvas, f25Var2);
        float f2 = this.c / 255.0f;
        Rect rect = ym0Var.m;
        boolean e2 = ym0Var.e();
        d25 d25Var = this.R;
        if (!e2) {
            d25Var.a(canvas, rect.left, rect.top, rect.right, rect.bottom, ym0Var.b, n(), f2);
            return;
        }
        Path path = ym0Var.k;
        long j = ym0Var.x;
        float f3 = rect.left;
        float f4 = rect.top;
        float f5 = rect.right;
        float f6 = rect.bottom;
        a25 n = n();
        d25Var.getClass();
        float f7 = f6 - f4;
        if (f5 - f3 < 1.0f || f7 < 1.0f || f2 <= 0.0f) {
            return;
        }
        if (n.a()) {
            d25Var.d(canvas, 2, path, j, f3, f4, f5, f6, n, n.f, f2);
        }
        if (n.a > 0.05f) {
            int i3 = n.b;
            if ((i3 >>> 24) != 0) {
                d25Var.d(canvas, 0, path, j, f3, f4, f5, f6, n, i3, f2);
            }
        }
        if (n.c > 0.05f) {
            int i4 = n.d;
            if ((i4 >>> 24) != 0) {
                d25Var.d(canvas, 1, path, j, f3, f4, f5, f6, n, i4, f2);
            }
        }
        if (n.k > 0.05f) {
            int i5 = n.l;
            if ((i5 >>> 24) != 0) {
                d25Var.d(canvas, 3, path, j, f3, f4, f5, f6, n, i5, f2);
            }
        }
    }

    @Override // d15
    public final boolean e() {
        m3h p = p();
        xm0 xm0Var = this.k0;
        return p != xm0Var || xm0Var == null || xm0Var.c();
    }

    @Override // d15
    public final void f(int i) {
        xm0 xm0Var = this.k0;
        if (xm0Var != null) {
            xm0Var.f(i / 255.0f);
        }
    }

    @Override // d15
    public final void g(e25 e25Var) {
        this.e0 = true;
        updateColors();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        ym0 ym0Var = this.V;
        boolean e = ym0Var.e();
        float[] fArr = ym0Var.b;
        if (!e) {
            l(outline, ym0Var.m, fArr);
        } else if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(ym0Var.k);
        } else {
            RectF rectF = ym0Var.s;
            outline.setRoundRect((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom, fArr[0]);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        ym0 ym0Var = this.V;
        int i = ym0Var.d;
        rect.set(i, i, i, i);
        return ym0Var.e;
    }

    @Override // d15
    public final void h() {
        xm0 xm0Var = this.k0;
        if (xm0Var != null) {
            xm0Var.h = true;
        }
    }

    @Override // d15
    public final boolean j() {
        m3h p = p();
        xm0 xm0Var = this.k0;
        return p == xm0Var && xm0Var != null;
    }

    public final m3h k(f25 f25Var) {
        f25 w = w(f25Var);
        if (Color.alpha(this.y) == 255 || (w instanceof k25)) {
            return this.h0;
        }
        if (w instanceof j25) {
            um0 um0Var = this.i0;
            if (um0Var != null) {
                return um0Var;
            }
            um0 um0Var2 = new um0(this);
            this.i0 = um0Var2;
            return um0Var2;
        }
        vm0 vm0Var = this.j0;
        if (vm0Var != null) {
            return vm0Var;
        }
        vm0 vm0Var2 = new vm0(this);
        this.j0 = vm0Var2;
        return vm0Var2;
    }

    public final Path m() {
        return this.V.k;
    }

    public final a25 n() {
        a25 a25Var;
        a25 a25Var2 = this.S;
        if (a25Var2 != null) {
            return a25Var2;
        }
        a25 a25Var3 = this.T;
        if (a25Var3 != null) {
            return a25Var3;
        }
        boolean z = this.U;
        ym0 ym0Var = this.V;
        if (z) {
            float f = ym0Var.i;
            int i = this.H;
            a25Var = new a25(0.0f, 0, 0.0f, 0, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f, (f + ym0Var.j) / 2.0f, im2.f(0.5f, i, this.I));
        } else {
            a25Var = new a25(ym0Var.i, this.H, ym0Var.j, this.I, this.L, this.K, 1.0f, 1.0f, 1.0f, 0.0f);
        }
        this.T = a25Var;
        return a25Var;
    }

    public final void o() {
        xm0 xm0Var = this.k0;
        if (xm0Var != null) {
            xm0Var.d();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        ym0 ym0Var = this.V;
        ym0Var.a.set(rect);
        ym0Var.a();
        o();
    }

    public final m3h p() {
        m3h m3hVar;
        if (this.e0) {
            e25 e25Var = this.b;
            f25 f25Var = !e25Var.a ? this.n : (this.b0 && e25Var.b && Build.VERSION.SDK_INT >= 33) ? this.f : this.h;
            if (this.r != f25Var) {
                this.r = f25Var;
                xm0 xm0Var = this.k0;
                if (xm0Var != null) {
                    xm0Var.h = true;
                }
            }
        }
        f25 w = w(this.r);
        boolean z = Color.alpha(this.y) == 255;
        m3h m3hVar2 = this.d0;
        if (m3hVar2 != null && !this.e0 && this.f0 == w && this.g0 == z) {
            return m3hVar2;
        }
        this.e0 = false;
        this.f0 = w;
        this.g0 = z;
        int i = Build.VERSION.SDK_INT;
        if (i < 29 || !(this.r instanceof an0) || (w instanceof k25) || (w instanceof j25)) {
            m3hVar = k(w);
        } else {
            xm0 xm0Var2 = this.k0;
            m3hVar = xm0Var2;
            if (xm0Var2 == null) {
                xm0 xm0Var3 = new xm0(this);
                xm0Var3.g(this.s);
                xm0Var3.f(this.c / 255.0f);
                xm0Var3.d();
                this.k0 = xm0Var3;
                m3hVar = xm0Var3;
            }
        }
        xm0 xm0Var4 = this.k0;
        if (xm0Var4 != null) {
            xm0Var4.h(m3hVar == xm0Var4 && this.b0 && this.b.b && i >= 33);
        }
        m3h m3hVar3 = this.d0;
        if (m3hVar3 != m3hVar && m3hVar3 != null) {
            m3hVar3.a();
        }
        this.d0 = m3hVar;
        return m3hVar;
    }

    public final void q(rm0 rm0Var) {
        this.w = rm0Var;
        if (this.M < 0.0f) {
            this.M = this.Y;
            this.N = this.Z;
        }
        updateColors();
        if (rm0Var instanceof en0) {
            en0 en0Var = (en0) rm0Var;
            float f = en0Var.f;
            float f2 = en0Var.h;
            ym0 ym0Var = this.V;
            ym0Var.i = f;
            ym0Var.j = f2;
            this.T = null;
            float c = en0Var.c();
            float b = en0Var.b();
            this.Y = c;
            this.Z = b;
        }
    }

    public final void r(int i) {
        ym0 ym0Var = this.V;
        if (ym0Var.d != i) {
            ym0Var.d = i;
            ym0Var.a();
            o();
        }
    }

    public final void s(float f) {
        ym0 ym0Var = this.V;
        Arrays.fill(ym0Var.b, f);
        Arrays.fill(ym0Var.c, f);
        ym0Var.a();
        o();
    }

    public final void t(float f, float f2, float f3, float f4) {
        ym0 ym0Var = this.V;
        float[] fArr = ym0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        fArr[5] = f3;
        fArr[4] = f3;
        fArr[7] = f4;
        fArr[6] = f4;
        ym0Var.a();
        o();
    }

    public final void u(float f, float f2, float f3, float f4, boolean z) {
        ym0 ym0Var = this.V;
        float[] fArr = ym0Var.b;
        fArr[1] = f;
        fArr[0] = f;
        fArr[3] = f2;
        fArr[2] = f2;
        float f5 = z ? 0.0f : f3;
        fArr[5] = f5;
        fArr[4] = f5;
        float f6 = z ? 0.0f : f4;
        fArr[7] = f6;
        fArr[6] = f6;
        float[] fArr2 = ym0Var.c;
        fArr2[1] = f;
        fArr2[0] = f;
        fArr2[3] = f2;
        fArr2[2] = f2;
        fArr2[5] = f3;
        fArr2[4] = f3;
        fArr2[7] = f4;
        fArr2[6] = f4;
        ym0Var.a();
        o();
    }

    @Override // d15
    public final void updateColors() {
        this.Q = fwe.b;
        rm0 rm0Var = this.w;
        if (rm0Var != null) {
            if (rm0Var instanceof sm0) {
                ((sm0) rm0Var).d();
            }
            this.y = this.w.m();
            this.x = this.w.w1();
            this.H = this.w.T();
            this.I = this.w.r0();
            this.J = this.w.a1();
            this.K = this.w.l0();
            this.L = this.w.R0();
            rm0 rm0Var2 = this.w;
            if (rm0Var2 instanceof en0) {
                en0 en0Var = (en0) rm0Var2;
                float c = en0Var.c();
                float b = en0Var.b();
                this.Y = c;
                this.Z = b;
            } else if (rm0Var2.N0() >= 0.0f) {
                float N0 = this.w.N0();
                float M0 = this.w.M0();
                this.Y = N0;
                this.Z = M0;
            } else {
                float f = this.M;
                if (f >= 0.0f) {
                    float f2 = this.N;
                    this.Y = f;
                    this.Z = f2;
                }
            }
            this.T = null;
            xm0 xm0Var = this.k0;
            if (xm0Var != null) {
                xm0Var.h = true;
            }
        }
    }

    public final void v(int i) {
        this.V.f = i;
        o();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
