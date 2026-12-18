// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zg5 {
    public final bn9 a;
    public final yg5 b;
    public final bh5 c;
    public final ah5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public gn9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final xg5 v;
    public final ff5 w;

    public zg5(bn9 bn9Var, yg5 yg5Var, bh5 bh5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new xg5(this, (byte) 0);
        this.w = new ff5(this, (byte) 2);
        this.a = bn9Var;
        this.b = yg5Var;
        this.c = bh5Var;
        this.d = new ah5(bn9Var, this);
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
        bn9 bn9Var = this.a;
        bn9Var.I0();
        yg5 yg5Var = this.b;
        bh5 bh5Var = this.c;
        yg5Var.M(bh5Var);
        if (bh5Var.l > 0) {
            int Q = yg5Var.Q();
            this.g = Q;
            this.f = Q;
            if (bh5Var.g(Q) < 0) {
                return false;
            }
            int childCount = bn9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = bn9Var.getChildAt(i2);
                int c = yg5Var.c(childAt);
                if (c != Integer.MIN_VALUE) {
                    if (c == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (c == -2) {
                        top = childAt.getTop() + bh5Var.m;
                        break;
                    }
                    if (c >= 0) {
                        if (c < bh5Var.l) {
                            i = (bh5Var.k ? 1 : 0) + c;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (bh5Var.m(i3, c) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = bh5Var.n(i3) * (r7 / i3);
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
                boolean g = yg5Var.g();
                float max = Math.max(yg5Var.N(), f3);
                float height = bn9Var.getHeight();
                bh5Var.o = g;
                bh5Var.p = max;
                bh5Var.q = height;
                bh5Var.r = f;
                bh5Var.s = f2;
                bh5Var.t = this.f;
                bh5Var.u = f3;
                bh5Var.v = -1;
                bh5Var.o(bh5Var.d[r12]);
                this.i = bh5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                gn9 adapter = bn9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                yg5Var.F();
                yg5Var.E();
                bn9Var.invalidate();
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
                this.b.R(i, i != this.f);
            }
        }
    }

    public final void d() {
        bh5 bh5Var = this.c;
        int i = bh5Var.G > 0.0f ? bh5Var.w : bh5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        bn9 bn9Var = this.a;
        float height = bn9Var.getHeight();
        int[] iArr = this.m;
        if (bh5Var.h(height, iArr)) {
            int childCount = bn9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int c = this.b.c(bn9Var.getChildAt(i4));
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
        bh5 bh5Var = this.c;
        o(false, bh5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = bh5Var.c(0) == this.j ? 0 : 1;
        float a = bh5Var.a(i2);
        bn9 bn9Var = this.a;
        float height = bn9Var.getHeight();
        int[] iArr = this.m;
        if (bh5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            bh5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        bn9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            ah5 ah5Var = this.d;
            if (ah5Var.e == 2) {
                ah5Var.e = (byte) 3;
                ah5Var.g = -1;
                ah5Var.f = -1;
            }
            bh5 bh5Var = this.c;
            this.j = bh5Var.j(bh5Var.B);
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
        bn9 bn9Var = this.a;
        if (!z) {
            this.p = true;
            bn9Var.postOnAnimation(this.w);
        }
        bn9Var.invalidate();
    }

    public final void i() {
        this.h = false;
        if (this.e == 3) {
            this.e = (byte) 0;
            m();
            int i = this.j;
            this.b.R(i, i != this.f);
        }
    }

    public final void j() {
        this.h = true;
        float height = this.a.getHeight();
        bh5 bh5Var = this.c;
        int[] iArr = this.m;
        if (!bh5Var.h(height, iArr)) {
            a(bh5.i(bh5Var.a(0), bh5Var.a(1), bh5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = bh5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        bh5Var.l(i2, i, fArr);
        a(bh5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        bh5 bh5Var = this.c;
        int i = bh5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = bh5Var.G < 0.5f ? 0 : 1;
            int c = bh5Var.c(i3);
            int k = bh5Var.k(c, (Math.max(0, (int) Math.floor((bh5Var.s - bh5Var.a(i3)) / bh5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((bh5Var.r - bh5Var.H) / bh5Var.E)) - (i3 == 0 ? bh5Var.A : 0))));
            if (bh5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = bh5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < bh5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.k(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = bh5Var.c(i6);
            int m = bh5Var.v < 0 ? -1 : bh5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        bh5 bh5Var = this.c;
        float f = bh5Var.B;
        float f2 = bh5Var.d[i];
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
        byte b = 5;
        this.k.addUpdateListener(new m02(this, log, log2, b));
        this.k.addListener(new g15(this, b));
        this.k.start();
    }

    public final void m() {
        gn9 gn9Var = this.n;
        if (gn9Var != null) {
            gn9Var.a.unregisterObserver(this.v);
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
        bh5 bh5Var = this.c;
        boolean z = bh5Var.j;
        boolean z2 = bh5Var.k;
        int i = bh5Var.m;
        yg5 yg5Var = this.b;
        yg5Var.M(bh5Var);
        if (bh5Var.l <= 0 || bh5Var.j != z || bh5Var.k != z2 || bh5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? yg5Var.K(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, bh5Var.l - 1);
            }
        }
        int i3 = bh5Var.v;
        if (i3 >= 0) {
            int i4 = bh5Var.w;
            if (!bh5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : bh5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (bh5Var.m(i4, i2) / i4) - iArr[1];
                    bh5Var.x -= bh5Var.n(i3) * i5;
                    bh5Var.y -= bh5Var.n(i4) * m2;
                    bh5Var.z -= i5 - m2;
                }
                float b = bh5Var.b(bh5Var.x, i3);
                float b2 = bh5Var.b(bh5Var.y, i4);
                if (b != bh5Var.x || b2 != bh5Var.y) {
                    bh5Var.x = b;
                    bh5Var.y = b2;
                    bh5Var.z = Math.round(((b - b2) * 2.0f) / (bh5Var.n(i4) + bh5Var.n(i3)));
                }
                bh5Var.u = bh5Var.t == i3 ? bh5Var.x : bh5Var.y;
            }
            bh5Var.o(bh5Var.B);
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
        this.b.t();
    }

    public zg5(c0b c0bVar, yg5 yg5Var, int[] iArr) {
        this(c0bVar, yg5Var, new bh5(iArr));
    }
}
