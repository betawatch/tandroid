// default package

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public abstract class wg0 implements p74 {
    public static final ta g = new ta(7);
    public final r5c a;
    public final int b;
    public final int[] c;
    public final np4[] d;
    public final long[] e;
    public int f;

    public wg0(int i, r5c r5cVar, int[] iArr) {
        np4[] np4VarArr;
        int i2 = 0;
        u0f.p(iArr.length > 0);
        r5cVar.getClass();
        this.a = r5cVar;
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
            np4VarArr[i3] = r5cVar.d[iArr[i3]];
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
                this.c[i2] = r5cVar.a(this.d[i2]);
                i2++;
            }
        }
    }

    @Override // p74
    public final boolean a(int i, long j) {
        return this.e[i] > j;
    }

    @Override // p74
    public final r5c c() {
        return this.a;
    }

    @Override // p74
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
            wg0 wg0Var = (wg0) obj;
            if (this.a.equals(wg0Var.a) && Arrays.equals(this.c, wg0Var.c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p74
    public final void f() {
        Arrays.fill(this.e, 0L);
    }

    @Override // p74
    public final boolean g(long j, ai2 ai2Var, List list) {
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

    @Override // p74
    public final np4 i(int i) {
        return this.d[i];
    }

    @Override // p74
    public final int j(int i) {
        return this.c[i];
    }

    @Override // p74
    public int k(long j, List list) {
        return list.size();
    }

    @Override // p74
    public final int length() {
        return this.c.length;
    }

    @Override // p74
    public final int m() {
        return this.c[d()];
    }

    @Override // p74
    public final np4 n() {
        return this.d[d()];
    }

    @Override // p74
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
        jArr[i] = Math.max(jArr[i], egc.a(elapsedRealtime, j));
        return true;
    }

    @Override // p74
    public final int u(int i) {
        for (int i2 = 0; i2 < this.b; i2++) {
            if (this.c[i2] == i) {
                return i2;
            }
        }
        return -1;
    }

    @Override // p74
    public void enable() {
    }

    @Override // p74
    public void l() {
    }

    @Override // p74
    public final void s() {
    }

    @Override // p74
    public final void t() {
    }

    @Override // p74
    public final void h(boolean z) {
    }

    @Override // p74
    public void q(float f) {
    }
}
