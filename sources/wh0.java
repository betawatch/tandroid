// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class wh0 implements h84 {
    public static final ta g = new ta(7);
    public final u4c a;
    public final int b;
    public final int[] c;
    public final np4[] d;
    public final long[] e;
    public int f;

    public wh0(int i, u4c u4cVar, int[] iArr) {
        np4[] np4VarArr;
        int i2 = 0;
        kze.p(iArr.length > 0);
        u4cVar.getClass();
        this.a = u4cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new np4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            np4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            np4VarArr[i3] = u4cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(np4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = u4cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // h84
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // h84
    public final u4c c() {
        return this.a;
    }

    @Override // h84
    public final int e(np4 np4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == np4Var) {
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
            wh0 wh0Var = (wh0) obj;
            if (this.a.equals(wh0Var.a) && Arrays.equals(this.c, wh0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // h84
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // h84
    public final boolean g(long j, yi2 yi2Var, List list) {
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

    @Override // h84
    public final np4 i(int i) {
        return this.d[i];
    }

    @Override // h84
    public final int j(int i) {
        return this.c[i];
    }

    @Override // h84
    public int k(long j, List list) {
        return list.size();
    }

    @Override // h84
    public final int length() {
        return this.c.length;
    }

    @Override // h84
    public final int m() {
        return this.c[d()];
    }

    @Override // h84
    public final np4 n() {
        return this.d[d()];
    }

    @Override // h84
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
        jArr[i] = Math.max(jArr[i], ifc.a(elapsedRealtime, j));
        return true;
    }

    @Override // h84
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // h84
    public void enable() {
    }

    @Override // h84
    public void l() {
    }

    @Override // h84
    public final void s() {
    }

    @Override // h84
    public final void t() {
    }

    @Override // h84
    public final void h(boolean z) {
    }

    @Override // h84
    public void q(float f) {
    }
}
