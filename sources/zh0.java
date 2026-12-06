// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class zh0 implements j94 {
    public static final va g = new va(7);
    public final l9c a;
    public final int b;
    public final int[] c;
    public final or4[] d;
    public final long[] e;
    public int f;

    public zh0(int i, l9c l9cVar, int[] iArr) {
        or4[] or4VarArr;
        int i2 = 0;
        u4f.p(iArr.length > 0);
        l9cVar.getClass();
        this.a = l9cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new or4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            or4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            or4VarArr[i3] = l9cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(or4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = l9cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // j94
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // j94
    public final l9c c() {
        return this.a;
    }

    @Override // j94
    public final int e(or4 or4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == or4Var) {
                return i;
            }
        }
        return -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            zh0 zh0Var = (zh0) obj;
            if (this.a.equals(zh0Var.a) && Arrays.equals(this.c, zh0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // j94
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // j94
    public final boolean g(long j, lj2 lj2Var, List list) {
        return false;
    }

    public final int hashCode() {
        int i = this.f;
        if (i != 0) {
            return i;
        }
        int hashCode = Arrays.hashCode(this.c) + (System.identityHashCode(this.a) * 31);
        this.f = hashCode;
        return hashCode;
    }

    @Override // j94
    public final or4 i(int i) {
        return this.d[i];
    }

    @Override // j94
    public final int j(int i) {
        return this.c[i];
    }

    @Override // j94
    public int k(long j, List list) {
        return list.size();
    }

    @Override // j94
    public final int length() {
        return this.c.length;
    }

    @Override // j94
    public final int m() {
        return this.c[d()];
    }

    @Override // j94
    public final or4 n() {
        return this.d[d()];
    }

    @Override // j94
    public final boolean p(int i, long j) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean a = a(i, elapsedRealtime);
        int i2 = 0;
        while (i2 < this.b && !a) {
            a = (i2 == i || a(i2, elapsedRealtime)) ? false : true;
            i2++;
        }
        if (!a) {
            return false;
        }
        long[] jArr = this.e;
        jArr[i] = Math.max(jArr[i], dkc.a(elapsedRealtime, j));
        return true;
    }

    @Override // j94
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // j94
    public void enable() {
    }

    @Override // j94
    public void l() {
    }

    @Override // j94
    public final void s() {
    }

    @Override // j94
    public final void t() {
    }

    @Override // j94
    public final void h(boolean z) {
    }

    @Override // j94
    public void q(float f) {
    }
}
