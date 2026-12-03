// default package

import android.graphics.Color;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class zl0 implements yl0 {
    public final rtb a;
    public final int b;
    public final float c;
    public int d;
    public int e;
    public int f;
    public int h;
    public int n;
    public int r;

    public zl0(rtb rtbVar, int i, float f) {
        this.n = -1;
        this.r = uub.b;
        this.a = rtbVar;
        this.b = i;
        this.c = f;
        d();
    }

    @Override // yl0
    public final float B0() {
        if (b()) {
            return ol.O(2.25f);
        }
        return -1.0f;
    }

    @Override // yl0
    public int Q1() {
        a();
        return this.d;
    }

    @Override // yl0
    public int V() {
        a();
        if (!b() || Color.alpha(wtb.v0(this.n, this.a)) == 0) {
            return this.f;
        }
        return 0;
    }

    public final void a() {
        if (this.r != uub.b) {
            d();
        }
    }

    public final boolean b() {
        return this.n >= 0 && wtb.g1(this.a);
    }

    public boolean c() {
        return ol.B(wtb.v0(this.b, this.a)) < 0.721f;
    }

    public final void d() {
        this.r = uub.b;
        this.d = wtb.p1(this.c, wtb.v0(this.b, this.a));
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

    @Override // yl0
    public final int m0() {
        if (b()) {
            return wtb.v0(this.n, this.a);
        }
        return 0;
    }

    @Override // yl0
    public final float m1() {
        return ol.O(0.6f);
    }

    @Override // yl0
    public final int p1() {
        if (b()) {
            return wtb.v0(wtb.ya, this.a);
        }
        return 0;
    }

    @Override // yl0
    public int v0() {
        a();
        if (!b() || Color.alpha(wtb.v0(this.n, this.a)) == 0) {
            return this.h;
        }
        return 0;
    }

    @Override // yl0
    public final float x0() {
        if (b()) {
            return ol.O(1.0f);
        }
        return -1.0f;
    }

    @Override // yl0
    public int x1() {
        a();
        return b() ? wtb.v0(wtb.xa, this.a) : this.e;
    }

    public zl0(int i, rtb rtbVar) {
        this(rtbVar, i, fc6.e(262144) ? 0.85f : 0.76f);
    }
}
