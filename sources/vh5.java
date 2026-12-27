// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vh5 {
    public final pn9 a;
    public final uh5 b;
    public final xh5 c;
    public final wh5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public un9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final th5 v;
    public final kb5 w;

    public vh5(pn9 pn9Var, uh5 uh5Var, xh5 xh5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new th5(this, (byte) 0);
        this.w = new kb5(this, (byte) 8);
        this.a = pn9Var;
        this.b = uh5Var;
        this.c = xh5Var;
        this.d = new wh5(pn9Var, this);
    }

    public final void a(float f, float f2, int i, int i2) {
        this.r = true;
        try {
            this.b.v(f, f2, i, i2);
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
        pn9 pn9Var = this.a;
        pn9Var.I0();
        uh5 uh5Var = this.b;
        xh5 xh5Var = this.c;
        uh5Var.G(xh5Var);
        if (xh5Var.l > 0) {
            int K = uh5Var.K();
            this.g = K;
            this.f = K;
            if (xh5Var.g(K) < 0) {
                return false;
            }
            int childCount = pn9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = pn9Var.getChildAt(i2);
                int c = uh5Var.c(childAt);
                if (c != Integer.MIN_VALUE) {
                    if (c == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (c == -2) {
                        top = childAt.getTop() + xh5Var.m;
                        break;
                    }
                    if (c >= 0) {
                        if (c < xh5Var.l) {
                            i = (xh5Var.k ? 1 : 0) + c;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (xh5Var.m(i3, c) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = xh5Var.n(i3) * (r7 / i3);
                                }
                                f3 = top2 - n;
                            }
                        }
                        i = -1;
                        if (i >= 0) {
                        }
                    } else {
                        if (c <= -3) {
                            i = (-3) - c;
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
                boolean g = uh5Var.g();
                float max = Math.max(uh5Var.I(), f3);
                float height = pn9Var.getHeight();
                xh5Var.o = g;
                xh5Var.p = max;
                xh5Var.q = height;
                xh5Var.r = f;
                xh5Var.s = f2;
                xh5Var.t = this.f;
                xh5Var.u = f3;
                xh5Var.v = -1;
                xh5Var.o(xh5Var.d[r12]);
                this.i = xh5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                un9 adapter = pn9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                uh5Var.A();
                uh5Var.z();
                pn9Var.invalidate();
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
                this.b.N(i, i != this.f);
            }
        }
    }

    public final void d() {
        xh5 xh5Var = this.c;
        int i = xh5Var.G > 0.0f ? xh5Var.w : xh5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        pn9 pn9Var = this.a;
        float height = pn9Var.getHeight();
        int[] iArr = this.m;
        if (xh5Var.h(height, iArr)) {
            int childCount = pn9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int c = this.b.c(pn9Var.getChildAt(i4));
                if (c >= 0) {
                    i2 = Math.min(i2, c);
                    i3 = Math.max(i3, c);
                }
            }
            if (i2 > iArr[0] || i3 < iArr[1]) {
                j();
            }
        }
    }

    public final void e() {
        int i = this.j;
        xh5 xh5Var = this.c;
        o(false, xh5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = xh5Var.c(0) == this.j ? 0 : 1;
        float a = xh5Var.a(i2);
        pn9 pn9Var = this.a;
        float height = pn9Var.getHeight();
        int[] iArr = this.m;
        if (xh5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            xh5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        pn9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            wh5 wh5Var = this.d;
            if (wh5Var.e == 2) {
                wh5Var.e = (byte) 3;
                wh5Var.g = -1;
                wh5Var.f = -1;
            }
            xh5 xh5Var = this.c;
            this.j = xh5Var.j(xh5Var.B);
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
        pn9 pn9Var = this.a;
        if (!z) {
            this.p = true;
            pn9Var.postOnAnimation(this.w);
        }
        pn9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.N(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        xh5 xh5Var = this.c;
        int[] iArr = this.m;
        if (!xh5Var.h(height, iArr)) {
            a(xh5.i(xh5Var.a(0), xh5Var.a(1), xh5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = xh5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        xh5Var.l(i2, i, fArr);
        a(xh5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        xh5 xh5Var = this.c;
        int i = xh5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = xh5Var.G < 0.5f ? 0 : 1;
            int c = xh5Var.c(i3);
            int k = xh5Var.k(c, (Math.max(0, (int) Math.floor((xh5Var.s - xh5Var.a(i3)) / xh5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((xh5Var.r - xh5Var.H) / xh5Var.E)) - (i3 == 0 ? xh5Var.A : 0))));
            if (xh5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = xh5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < xh5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.i(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = xh5Var.c(i6);
            int m = xh5Var.v < 0 ? -1 : xh5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        xh5 xh5Var = this.c;
        float f = xh5Var.B;
        float f2 = xh5Var.d[i];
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
        this.k.addUpdateListener(new c12(this, log, log2, (byte) 5));
        this.k.addListener(new io4((Object) this, (byte) 7));
        this.k.start();
    }

    public final void m() {
        un9 un9Var = this.n;
        if (un9Var != null) {
            un9Var.a.unregisterObserver(this.v);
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
        xh5 xh5Var = this.c;
        boolean z = xh5Var.j;
        boolean z2 = xh5Var.k;
        int i = xh5Var.m;
        uh5 uh5Var = this.b;
        uh5Var.G(xh5Var);
        if (xh5Var.l <= 0 || xh5Var.j != z || xh5Var.k != z2 || xh5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? uh5Var.E(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, xh5Var.l - 1);
            }
        }
        int i3 = xh5Var.v;
        if (i3 >= 0) {
            int i4 = xh5Var.w;
            if (!xh5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : xh5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (xh5Var.m(i4, i2) / i4) - iArr[1];
                    xh5Var.x -= xh5Var.n(i3) * i5;
                    xh5Var.y -= xh5Var.n(i4) * m2;
                    xh5Var.z -= i5 - m2;
                }
                float b = xh5Var.b(xh5Var.x, i3);
                float b2 = xh5Var.b(xh5Var.y, i4);
                if (b != xh5Var.x || b2 != xh5Var.y) {
                    xh5Var.x = b;
                    xh5Var.y = b2;
                    xh5Var.z = Math.round(((b - b2) * 2.0f) / (xh5Var.n(i4) + xh5Var.n(i3)));
                }
                xh5Var.u = xh5Var.t == i3 ? xh5Var.x : xh5Var.y;
            }
            xh5Var.o(xh5Var.B);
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
        this.b.s();
    }

    public vh5(j0b j0bVar, uh5 uh5Var, int[] iArr) {
        this(j0bVar, uh5Var, new xh5(iArr));
    }
}
