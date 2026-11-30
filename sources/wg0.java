// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public abstract class wg0 implements n74 {
    public static final sa g = new sa(7);
    public final k4c a;
    public final int b;
    public final int[] c;
    public final ip4[] d;
    public final long[] e;
    public int f;

    public wg0(int i, k4c k4cVar, int[] iArr) {
        ip4[] ip4VarArr;
        int i2 = 0;
        yye.p(iArr.length > 0);
        k4cVar.getClass();
        this.a = k4cVar;
        int length = iArr.length;
        this.b = length;
        this.d = new ip4[length];
        int i3 = 0;
        while (true) {
            int length2 = iArr.length;
            ip4VarArr = this.d;
            if (i3 >= length2) {
                break;
            }
            ip4VarArr[i3] = k4cVar.d[iArr[i3]];
            i3++;
        }
        Arrays.sort(ip4VarArr, g);
        this.c = new int[this.b];
        while (true) {
            int i4 = this.b;
            if (i2 >= i4) {
                this.e = new long[i4];
                return;
            } else {
                this.c[i2] = k4cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // n74
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // n74
    public final k4c c() {
        return this.a;
    }

    @Override // n74
    public final int e(ip4 ip4Var) {
        for (int i = 0; i < this.b; i++) {
            if (this.d[i] == ip4Var) {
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
            wg0 wg0Var = (wg0) obj;
            if (this.a.equals(wg0Var.a) && Arrays.equals(this.c, wg0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // n74
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // n74
    public final boolean g(long j, zh2 zh2Var, List list) {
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

    @Override // n74
    public final ip4 i(int i) {
        return this.d[i];
    }

    @Override // n74
    public final int j(int i) {
        return this.c[i];
    }

    @Override // n74
    public int k(long j, List list) {
        return list.size();
    }

    @Override // n74
    public final int length() {
        return this.c.length;
    }

    @Override // n74
    public final int m() {
        return this.c[d()];
    }

    @Override // n74
    public final ip4 n() {
        return this.d[d()];
    }

    @Override // n74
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
        jArr[i] = Math.max(jArr[i], xec.a(elapsedRealtime, j));
        return true;
    }

    @Override // n74
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // n74
    public void enable() {
    }

    @Override // n74
    public void l() {
    }

    @Override // n74
    public final void s() {
    }

    @Override // n74
    public final void t() {
    }

    @Override // n74
    public final void h(boolean z) {
    }

    @Override // n74
    public void q(float f) {
    }
}
