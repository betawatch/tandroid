// default package

import android.util.SparseIntArray;
import android.view.View;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class zkb extends k7f {
    public int a;
    public final rkb b;
    public final di6 c;
    public final SparseIntArray d = new SparseIntArray();
    public int e = -1;
    public int f = -1;
    public int g = -1;
    public int h = -1;
    public int i = -1;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = -1;
    public int o = -1;
    public int p = -1;
    public int q = -1;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = -1;
    public int v = -1;
    public int w = -1;
    public int x = -1;

    public zkb(rkb rkbVar, di6 di6Var) {
        this.b = rkbVar;
        this.c = di6Var;
    }

    @Override // k7f
    public final boolean a(int i, int i2) {
        return this.d.get(i) == this.b.d(i2);
    }

    @Override // k7f
    public final boolean b(int i, int i2) {
        SparseIntArray sparseIntArray = this.d;
        int i3 = sparseIntArray.get(i);
        rkb rkbVar = this.b;
        if (i3 == 13 && rkbVar.d(i2) == 13) {
            return true;
        }
        if (sparseIntArray.get(i) == 10 && rkbVar.d(i2) == 10) {
            return true;
        }
        int i4 = this.w;
        if (i >= i4 && i <= this.x) {
            return i - i4 == i2 - rkbVar.M;
        }
        if (i == this.e && i2 == rkbVar.e) {
            return true;
        }
        if (i == this.f && i2 == rkbVar.h) {
            return true;
        }
        if (i == this.g && i2 == rkbVar.r) {
            return true;
        }
        if (i == this.h && i2 == rkbVar.s) {
            return true;
        }
        if (i == this.i && i2 == rkbVar.w) {
            return true;
        }
        if (i == this.j && i2 == rkbVar.x) {
            return true;
        }
        if (i == this.k && i2 == rkbVar.y) {
            return true;
        }
        if (i == this.l && i2 == rkbVar.n) {
            return true;
        }
        if (i == this.m && i2 == rkbVar.H) {
            return true;
        }
        if (i == this.q && i2 == rkbVar.O) {
            return true;
        }
        if (i == this.r && i2 == rkbVar.P) {
            return true;
        }
        if (i == this.s && i2 == rkbVar.Q) {
            return true;
        }
        if (i == this.t && i2 == rkbVar.R) {
            return true;
        }
        if (i == this.u && i2 == rkbVar.S) {
            return true;
        }
        if (i == this.v && i2 == rkbVar.T) {
            return true;
        }
        if (i == this.n && i2 == rkbVar.I) {
            return true;
        }
        if (i == this.o && i2 == rkbVar.J) {
            return true;
        }
        return i == this.p && i2 == rkbVar.K;
    }

    @Override // k7f
    public final int c() {
        return this.b.g0;
    }

    @Override // k7f
    public final int d() {
        return this.a;
    }

    public final void e() {
        int i;
        long j;
        View m;
        SparseIntArray sparseIntArray = this.d;
        sparseIntArray.clear();
        rkb rkbVar = this.b;
        this.a = rkbVar.g0;
        int i2 = 0;
        for (int i3 = 0; i3 < this.a; i3++) {
            sparseIntArray.put(i3, rkbVar.d(i3));
        }
        this.e = rkbVar.e;
        this.f = rkbVar.h;
        this.g = rkbVar.r;
        this.h = rkbVar.s;
        this.i = rkbVar.w;
        this.j = rkbVar.x;
        this.k = rkbVar.y;
        this.l = rkbVar.n;
        this.m = rkbVar.H;
        this.w = rkbVar.M;
        this.x = rkbVar.N;
        this.n = rkbVar.I;
        this.o = rkbVar.J;
        this.p = rkbVar.K;
        this.q = rkbVar.O;
        this.r = rkbVar.P;
        this.s = rkbVar.Q;
        this.t = rkbVar.R;
        this.u = rkbVar.S;
        this.v = rkbVar.T;
        rkbVar.E();
        di6 di6Var = this.c;
        int K0 = di6Var.K0();
        int M0 = di6Var.M0();
        while (true) {
            if (K0 > M0) {
                i = 0;
                j = -1;
                break;
            } else {
                if (rkbVar.c(K0) != -1 && (m = di6Var.m(K0)) != null) {
                    j = rkbVar.c(K0);
                    i = m.getTop();
                    break;
                }
                K0++;
            }
        }
        v28.a(this, true).c(rkbVar);
        if (j != -1) {
            while (true) {
                if (i2 >= rkbVar.g0) {
                    i2 = -1;
                    break;
                } else if (rkbVar.c(i2) == j) {
                    break;
                } else {
                    i2++;
                }
            }
            if (i2 > 0) {
                di6Var.g1(i2, i);
            }
        }
    }
}
