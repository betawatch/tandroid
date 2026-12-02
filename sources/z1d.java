// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final class z1d implements u3a {
    public final ct9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public z1d(ct9 ct9Var, int i, long j, long j2) {
        this.a = ct9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / ct9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // u3a
    public final boolean c() {
        return true;
    }

    @Override // u3a
    public final boolean d() {
        return false;
    }

    @Override // u3a
    public final t3a e(long j) {
        ct9 ct9Var = this.a;
        long j2 = this.d - 1;
        long j3 = mhc.j((ct9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = ct9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        w3a w3aVar = new w3a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new t3a(w3aVar, w3aVar);
        }
        long j5 = j3 + 1;
        return new t3a(w3aVar, new w3a(i(j5), (i * j5) + j4));
    }

    @Override // u3a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = mhc.a;
        return mhc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
