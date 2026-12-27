// default package

import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class xh5 {
    public final oo9 a;
    public final wh5 b;
    public final zh5 c;
    public final yh5 d;
    public byte e;
    public int f;
    public int g;
    public boolean h;
    public float i;
    public int j;
    public ValueAnimator k;
    public final float[] l;
    public final int[] m;
    public to9 n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public int s;
    public Object t;
    public final int[] u;
    public final vh5 v;
    public final lb5 w;

    public xh5(oo9 oo9Var, wh5 wh5Var, zh5 zh5Var) {
        this.e = (byte) 0;
        this.l = new float[2];
        this.m = new int[2];
        this.s = TLObject.FLAG_31;
        this.u = new int[2];
        this.v = new vh5(this, (byte) 0);
        this.w = new lb5(this, (byte) 8);
        this.a = oo9Var;
        this.b = wh5Var;
        this.c = zh5Var;
        this.d = new yh5(oo9Var, this);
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
        oo9 oo9Var = this.a;
        oo9Var.I0();
        wh5 wh5Var = this.b;
        zh5 zh5Var = this.c;
        wh5Var.G(zh5Var);
        if (zh5Var.l > 0) {
            int K = wh5Var.K();
            this.g = K;
            this.f = K;
            if (zh5Var.g(K) < 0) {
                return false;
            }
            int childCount = oo9Var.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 >= childCount) {
                    f3 = Float.NaN;
                    break;
                }
                View childAt = oo9Var.getChildAt(i2);
                int c = wh5Var.c(childAt);
                if (c != Integer.MIN_VALUE) {
                    if (c == -1) {
                        top = childAt.getTop();
                        break;
                    }
                    if (c == -2) {
                        top = childAt.getTop() + zh5Var.m;
                        break;
                    }
                    if (c >= 0) {
                        if (c < zh5Var.l) {
                            i = (zh5Var.k ? 1 : 0) + c;
                            if (i >= 0) {
                                float top2 = childAt.getTop();
                                int i3 = this.f;
                                if (zh5Var.m(i3, c) < 0) {
                                    n = 0.0f;
                                } else {
                                    n = zh5Var.n(i3) * (r7 / i3);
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
                boolean g = wh5Var.g();
                float max = Math.max(wh5Var.I(), f3);
                float height = oo9Var.getHeight();
                zh5Var.o = g;
                zh5Var.p = max;
                zh5Var.q = height;
                zh5Var.r = f;
                zh5Var.s = f2;
                zh5Var.t = this.f;
                zh5Var.u = f3;
                zh5Var.v = -1;
                zh5Var.o(zh5Var.d[r12]);
                this.i = zh5Var.B;
                this.h = false;
                this.e = (byte) 1;
                m();
                to9 adapter = oo9Var.getAdapter();
                this.n = adapter;
                if (adapter != null) {
                    adapter.B(this.v);
                }
                k();
                wh5Var.A();
                wh5Var.z();
                oo9Var.invalidate();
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
        zh5 zh5Var = this.c;
        int i = zh5Var.G > 0.0f ? zh5Var.w : zh5Var.v;
        if (i > this.g) {
            this.g = i;
            j();
            return;
        }
        if (this.h) {
            return;
        }
        oo9 oo9Var = this.a;
        float height = oo9Var.getHeight();
        int[] iArr = this.m;
        if (zh5Var.h(height, iArr)) {
            int childCount = oo9Var.getChildCount();
            int i2 = ConnectionsManager.DEFAULT_DATACENTER_ID;
            int i3 = TLObject.FLAG_31;
            for (int i4 = 0; i4 < childCount; i4++) {
                int c = this.b.c(oo9Var.getChildAt(i4));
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
        zh5 zh5Var = this.c;
        o(false, zh5Var.d[i]);
        this.e = (byte) 3;
        this.g = this.j;
        int i2 = zh5Var.c(0) == this.j ? 0 : 1;
        float a = zh5Var.a(i2);
        oo9 oo9Var = this.a;
        float height = oo9Var.getHeight();
        int[] iArr = this.m;
        if (zh5Var.h(height, iArr)) {
            int i3 = iArr[0];
            float[] fArr = this.l;
            zh5Var.l(i2, i3, fArr);
            a(a, fArr[1], this.j, i3);
        } else {
            a(a, 0.0f, this.j, TLObject.FLAG_31);
        }
        oo9Var.invalidate();
    }

    public final void f() {
        byte b = this.e;
        if (b == 1) {
            yh5 yh5Var = this.d;
            if (yh5Var.e == 2) {
                yh5Var.e = (byte) 3;
                yh5Var.g = -1;
                yh5Var.f = -1;
            }
            zh5 zh5Var = this.c;
            this.j = zh5Var.j(zh5Var.B);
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
        oo9 oo9Var = this.a;
        if (!z) {
            this.p = true;
            oo9Var.postOnAnimation(this.w);
        }
        oo9Var.invalidate();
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
        zh5 zh5Var = this.c;
        int[] iArr = this.m;
        if (!zh5Var.h(height, iArr)) {
            a(zh5.i(zh5Var.a(0), zh5Var.a(1), zh5Var.G), 0.0f, this.g, TLObject.FLAG_31);
            return;
        }
        int i = (iArr[0] + iArr[1]) / 2;
        int i2 = zh5Var.G > 0.0f ? 1 : 0;
        float[] fArr = this.l;
        zh5Var.l(i2, i, fArr);
        a(zh5Var.a(i2), fArr[1], this.g, i);
    }

    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    public final void k() {
        if (this.o) {
            return;
        }
        zh5 zh5Var = this.c;
        int i = zh5Var.v;
        int i2 = TLObject.FLAG_31;
        if (i >= 0) {
            int i3 = zh5Var.G < 0.5f ? 0 : 1;
            int c = zh5Var.c(i3);
            int k = zh5Var.k(c, (Math.max(0, (int) Math.floor((zh5Var.s - zh5Var.a(i3)) / zh5Var.F)) * c) + Math.max(0, Math.min(c - 1, ((int) Math.floor((zh5Var.r - zh5Var.H) / zh5Var.E)) - (i3 == 0 ? zh5Var.A : 0))));
            if (zh5Var.j) {
                if (k == 0) {
                    i2 = -1;
                } else {
                    k--;
                }
            }
            ?? r6 = zh5Var.k;
            if (k < r6) {
                i2 = (-3) - k;
            } else {
                int i4 = k - (r6 == true ? 1 : 0);
                if (i4 >= 0 && i4 < zh5Var.l) {
                    i2 = i4;
                }
            }
        }
        this.s = i2;
        this.t = i2 >= 0 ? this.b.i(i2) : null;
        int i5 = this.s;
        for (int i6 = 0; i6 <= 1; i6++) {
            int c2 = zh5Var.c(i6);
            int m = zh5Var.v < 0 ? -1 : zh5Var.m(c2, i5);
            this.u[i6] = m < 0 ? -1 : m / c2;
        }
    }

    public final void l(int i) {
        this.e = (byte) 2;
        this.j = i;
        zh5 zh5Var = this.c;
        float f = zh5Var.B;
        float f2 = zh5Var.d[i];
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
        this.k.addUpdateListener(new d12(this, log, log2, (byte) 5));
        this.k.addListener(new jo4((Object) this, (byte) 7));
        this.k.start();
    }

    public final void m() {
        to9 to9Var = this.n;
        if (to9Var != null) {
            to9Var.a.unregisterObserver(this.v);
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
        zh5 zh5Var = this.c;
        boolean z = zh5Var.j;
        boolean z2 = zh5Var.k;
        int i = zh5Var.m;
        wh5 wh5Var = this.b;
        wh5Var.G(zh5Var);
        if (zh5Var.l <= 0 || zh5Var.j != z || zh5Var.k != z2 || zh5Var.m != i) {
            this.q = true;
            return;
        }
        int i2 = this.s;
        if (i2 >= 0) {
            Object obj = this.t;
            i2 = obj != null ? wh5Var.E(obj) : Integer.MIN_VALUE;
            if (i2 == Integer.MIN_VALUE) {
                i2 = Math.min(this.s, zh5Var.l - 1);
            }
        }
        int i3 = zh5Var.v;
        if (i3 >= 0) {
            int i4 = zh5Var.w;
            if (!zh5Var.o) {
                int[] iArr = this.u;
                int m = (iArr[0] < 0 || iArr[1] < 0) ? -1 : zh5Var.m(i3, i2);
                if (m >= 0) {
                    int i5 = (m / i3) - iArr[0];
                    int m2 = (zh5Var.m(i4, i2) / i4) - iArr[1];
                    zh5Var.x -= zh5Var.n(i3) * i5;
                    zh5Var.y -= zh5Var.n(i4) * m2;
                    zh5Var.z -= i5 - m2;
                }
                float b = zh5Var.b(zh5Var.x, i3);
                float b2 = zh5Var.b(zh5Var.y, i4);
                if (b != zh5Var.x || b2 != zh5Var.y) {
                    zh5Var.x = b;
                    zh5Var.y = b2;
                    zh5Var.z = Math.round(((b - b2) * 2.0f) / (zh5Var.n(i4) + zh5Var.n(i3)));
                }
                zh5Var.u = zh5Var.t == i3 ? zh5Var.x : zh5Var.y;
            }
            zh5Var.o(zh5Var.B);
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

    public xh5(i1b i1bVar, wh5 wh5Var, int[] iArr) {
        this(i1bVar, wh5Var, new zh5(iArr));
    }
}
