// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class vi0 implements sa4 {
    public static final ua g = new ua(7);
    public final a0f a;
    public final int b;
    public final int[] c;
    public final et4[] d;
    public final long[] e;
    public int f;

    public vi0(int i, a0f a0fVar, int[] iArr) {
        et4[] et4VarArr;
        int i2 = 0;
        wyh.q(iArr.length > 0);
        a0fVar.getClass();
        this.a = a0fVar;
        int length = iArr.length;
        this.b = length;
        this.d = new et4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            et4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            et4VarArr[i3] = a0fVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(et4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = a0fVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // sa4
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // sa4
    public final a0f c() {
        return this.a;
    }

    @Override // sa4
    public final int e(et4 et4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == et4Var) {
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

    @Override // sa4
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // sa4
    public final boolean g(long j, mj2 mj2Var, List list) {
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

    @Override // sa4
    public final et4 i(int i) {
        return this.d[i];
    }

    @Override // sa4
    public final int j(int i) {
        return this.c[i];
    }

    @Override // sa4
    public int k(long j, List list) {
        return list.size();
    }

    @Override // sa4
    public final int length() {
        return this.c.length;
    }

    @Override // sa4
    public final int m() {
        return this.c[d()];
    }

    @Override // sa4
    public final et4 n() {
        return this.d[d()];
    }

    @Override // sa4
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
        jArr[i] = Math.max(jArr[i], lbf.a(elapsedRealtime, j));
        return true;
    }

    @Override // sa4
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // sa4
    public void enable() {
    }

    @Override // sa4
    public void l() {
    }

    @Override // sa4
    public final void s() {
    }

    @Override // sa4
    public final void t() {
    }

    @Override // sa4
    public final void h(boolean z) {
    }

    @Override // sa4
    public void q(float f) {
    }
}
