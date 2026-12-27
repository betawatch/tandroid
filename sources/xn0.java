// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class xn0 implements wn0 {
    public final bqd a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public xn0(float f, int i, bqd bqdVar) {
        this.n = -1;
        this.r = hrd.b;
        this.a = bqdVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // wn0
    public int D1() {
        a();
        return b() ? fqd.u0(fqd.ra, this.a) : this.e;
    }

    @Override // wn0
    public int F0() {
        a();
        if (!b() || Color.alpha(fqd.u0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // wn0
    public final float I0() {
        if (b()) {
            return an.O(1.0f);
        }
        return -1.0f;
    }

    @Override // wn0
    public final float J0() {
        if (b()) {
            return an.O(2.25f);
        }
        return -1.0f;
    }

    public final void a() {
        if (this.r != hrd.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && fqd.h1(this.a);
    }

    public boolean c() {
        return an.B(fqd.u0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = hrd.b;
        this.d = fqd.q1(this.c, fqd.u0(this.b, this.a));
        if (c()) {
            this.f = 687865855;
            this.h = 352321535;
            this.e = 0;
        } else {
            this.f = -1;
            this.h = -1;
            this.e = TLObject.FLAG_29;
        }
    }

    @Override // wn0
    public int l() {
        a();
        return this.d;
    }

    @Override // wn0
    public int l0() {
        a();
        if (!b() || Color.alpha(fqd.u0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    @Override // wn0
    public final float n1() {
        return an.O(0.6f);
    }

    @Override // wn0
    public int o1() {
        if (b()) {
            return fqd.u0(fqd.sa, this.a);
        }
        return 0;
    }

    @Override // wn0
    public int y0() {
        if (b()) {
            return fqd.u0(this.n, this.a);
        }
        return 0;
    }

    public xn0(int i, bqd bqdVar) {
        this(gl6.e(262144) ? 0.85f : 0.76f, i, bqdVar);
    }
}
