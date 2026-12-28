// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class vi0 implements ra4 {
    public static final ua g = new ua(7);
    public final wwe a;
    public final int b;
    public final int[] c;
    public final dt4[] d;
    public final long[] e;
    public int f;

    public vi0(int i, wwe wweVar, int[] iArr) {
        dt4[] dt4VarArr;
        int i2 = 0;
        evh.q(iArr.length > 0);
        wweVar.getClass();
        this.a = wweVar;
        int length = iArr.length;
        this.b = length;
        this.d = new dt4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            dt4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            dt4VarArr[i3] = wweVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(dt4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = wweVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // ra4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // ra4
    public final wwe c() {
        return this.a;
    }

    @Override // ra4
    public final int e(dt4 dt4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == dt4Var) {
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
            vi0 vi0Var = (vi0) obj;
            if (this.a.equals(vi0Var.a) && Arrays.equals(this.c, vi0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // ra4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // ra4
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

    @Override // ra4
    public final dt4 i(int i) {
        return this.d[i];
    }

    @Override // ra4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // ra4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // ra4
    public final int length() {
        return this.c.length;
    }

    @Override // ra4
    public final int m() {
        return this.c[d()];
    }

    @Override // ra4
    public final dt4 n() {
        return this.d[d()];
    }

    @Override // ra4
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
        jArr[i] = Math.max(jArr[i], t7f.a(elapsedRealtime, j));
        return true;
    }

    @Override // ra4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // ra4
    public void enable() {
    }

    @Override // ra4
    public void l() {
    }

    @Override // ra4
    public final void s() {
    }

    @Override // ra4
    public final void t() {
    }

    @Override // ra4
    public final void h(boolean z) {
    }

    @Override // ra4
    public void q(float f) {
    }
}
