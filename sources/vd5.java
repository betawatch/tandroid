// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final class vd5 {
    public final ch9 a;
    public final ud5 b;
    public final xd5 c;
    public final wd5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public gh9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final td5 v;
    public final s45 w;

    public vd5(ch9 ch9Var, ud5 ud5Var, xd5 xd5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new td5(this, (byte) 0);
        this.w = new s45(this, (byte) 10);
        this.a = ch9Var;
        this.b = ud5Var;
        this.c = xd5Var;
        this.d = new wd5(ch9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.I(f, f2, i, i2);
        } finally {
            this.r = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0057, code lost:
    
        if (r9 < r2.k) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v0, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(float f, float f2) {
        float f3;
        int top;
        int i;
        float n;
        ch9 ch9Var = this.a;
        ch9Var.I0();
        ud5 ud5Var = this.b;
        xd5 xd5Var = this.c;
        ud5Var.p0(xd5Var);
        if (xd5Var.l > 0) {
            int C0 = ud5Var.C0();
            this.g = C0;
            this.f = C0;
            if (xd5Var.g(C0) < 0) {
                return false;
            }
            int childCount = ch9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = ch9Var.getChildAt(i2);
                int d = ud5Var.d(childAt);
                if (d != Integer.MIN_VALUE) {
                    if (d == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (d == -2) {
                        top = childAt.getTop() + xd5Var.m;
                        break;
                    }
                    if (d >= 0) {
                        if (d < xd5Var.l) {
                            i = (xd5Var.k ? 1 : 0) + d;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (xd5Var.m(i3, d) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = xd5Var.n(i3) * (r7 / i3);
                                }
                                f3 = top2 - n;
                            }
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    } else {
                        if (d <= -3) {
                            i = (-3) - d;
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    }
                }
                i2++;
            }
            f3 = top;
            if (!Float.isNaN(f3)) {
                boolean i4 = ud5Var.i();
                float max = Math.max(ud5Var.r0(), f3);
                float height = ch9Var.getHeight();
                xd5Var.o = i4;
                xd5Var.p = max;
                xd5Var.q = height;
                xd5Var.r = f;
                xd5Var.s = f2;
                xd5Var.t = this.f;
                xd5Var.u = f3;
                xd5Var.v = -1;
                xd5Var.o(xd5Var.d[r12]);
                this.i = xd5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                gh9 adapter = ch9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                ud5Var.Y();
                ud5Var.U();
                ch9Var.invalidate();
                return true;
            }
        }
        return false;
    }

    public final void c() {
        if (this.e != 0) {
            f();
            if (this.e == 3) {
                this.e = (byte) 0;
                this.h = false;
                m();
                int i = this.j;
                this.b.E0(i, i != this.f);
            }
        }
    }

    public final void d() {
        xd5 xd5Var = this.c;
        int i = xd5Var.G > 0.0f ? xd5Var.w : xd5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        ch9 ch9Var = this.a;
        float height = ch9Var.getHeight();
        int[] iArr = this.m;
        if (xd5Var.h(height, iArr)) {
            int childCount = ch9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int d = this.b.d(ch9Var.getChildAt(i4));
                if (d >= 0) {
                    i2 = Math.min(i2, d);
                    i3 = Math.max(i3, d);
                }
            }
            if (i2 > iArr[0] || i3 < iArr[1]) {
                j();
            }
        }
    }

    public final void e() {
        int i = this.j;
        xd5 xd5Var = this.c;
        o(false, xd5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = xd5Var.c(0) == this.j ? 0 : 1;
        float a = xd5Var.a(i2);
        ch9 ch9Var = this.a;
        float height = ch9Var.getHeight();
        int[] iArr = this.m;
        if (xd5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            xd5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        ch9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            wd5 wd5Var = this.d;
            if (wd5Var.e == 2) {
                wd5Var.e = (byte) 3;
                wd5Var.g = -1;
                wd5Var.f = -1;
            }
            xd5 xd5Var = this.c;
            this.j = xd5Var.j(xd5Var.B);
            this.e = (byte) 2;
            b = 2;
        }
        if (b == 2) {
            ValueAnimator valueAnimator = this.k;
            if (valueAnimator != null) {
                this.k = null;
                valueAnimator.cancel();
            }
            e();
        }
    }

    public final boolean g() {
        return this.e != 0;
    }

    public final void h() {
        if (this.r || this.e == 0) {
            return;
        }
        this.o = true;
        boolean z = this.p;
        ch9 ch9Var = this.a;
        if (!z) {
            this.p = true;
            ch9Var.postOnAnimation(this.w);
        }
        ch9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.E0(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        xd5 xd5Var = this.c;
        int[] iArr = this.m;
        if (!xd5Var.h(height, iArr)) {
            a(xd5.i(xd5Var.a(0), xd5Var.a(1), xd5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = xd5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        xd5Var.l(i2, i, fArr);
        a(xd5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        xd5 xd5Var = this.c;
        int i = xd5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = xd5Var.G < 0.5f ? 0 : 1;
            int c = xd5Var.c(i3);
            int k = xd5Var.k(c, (Math.max(0, (int) Math.floor((xd5Var.s - xd5Var.a(i3)) / xd5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((xd5Var.r - xd5Var.H) / xd5Var.E)) - (i3 == 0 ? xd5Var.A : 0))));
            if (xd5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = xd5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < xd5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.q(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = xd5Var.c(i6);
            int m = xd5Var.v < 0 ? -1 : xd5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        xd5 xd5Var = this.c;
        float f = xd5Var.B;
        float f2 = xd5Var.d[i];
        float log = (float) Math.log(f);
        float log2 = (float) Math.log(f2);
        float abs = Math.abs(log2 - log);
        if (abs < 0.002f) {
            e();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.k = ofFloat;
        ofFloat.setDuration((long) Math.min(280.0f, (abs * 300.0f) + 160.0f));
        this.k.setInterpolator(new DecelerateInterpolator(1.5f));
        this.k.addUpdateListener(new jz1(this, log, log2, (byte) 5));
        this.k.addListener(new ui4((Object) this, (byte) 8));
        this.k.start();
    }

    public final void m() {
        gh9 gh9Var = this.n;
        if (gh9Var != null) {
            gh9Var.a.unregisterObserver(this.v);
            this.n = null;
        }
        this.a.removeCallbacks(this.w);
        this.q = false;
        this.p = false;
        this.o = false;
        this.s = TLObject.FLAG_31;
        this.t = null;
    }

    public final void n() {
        if (!this.o || this.e == 0) {
            return;
        }
        this.o = false;
        xd5 xd5Var = this.c;
        boolean z = xd5Var.j;
        boolean z2 = xd5Var.k;
        int i = xd5Var.m;
        ud5 ud5Var = this.b;
        ud5Var.p0(xd5Var);
        if (xd5Var.l <= 0 || xd5Var.j != z || xd5Var.k != z2 || xd5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? ud5Var.d0(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, xd5Var.l - 1);
            }
        }
        int i3 = xd5Var.v;
        if (i3 >= 0) {
            int i4 = xd5Var.w;
            if (!xd5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : xd5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (xd5Var.m(i4, i2) / i4) - iArr[1];
                    xd5Var.x -= xd5Var.n(i3) * i5;
                    xd5Var.y -= xd5Var.n(i4) * m2;
                    xd5Var.z -= i5 - m2;
                }
                float b = xd5Var.b(xd5Var.x, i3);
                float b2 = xd5Var.b(xd5Var.y, i4);
                if (b != xd5Var.x || b2 != xd5Var.y) {
                    xd5Var.x = b;
                    xd5Var.y = b2;
                    xd5Var.z = Math.round(((b - b2) * 2.0f) / (xd5Var.n(i4) + xd5Var.n(i3)));
                }
                xd5Var.u = xd5Var.t == i3 ? xd5Var.x : xd5Var.y;
            }
            xd5Var.o(xd5Var.B);
        }
        k();
    }

    public final void o(boolean z, float f) {
        n();
        this.c.o(f);
        k();
        if (z) {
            d();
        }
        this.a.invalidate();
        this.b.F();
    }

    public vd5(esa esaVar, ud5 ud5Var, int[] iArr) {
        this(esaVar, ud5Var, new xd5(iArr));
    }
}
