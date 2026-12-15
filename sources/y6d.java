// default package

import java.math.RoundingMode;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class y6d implements u7a {
    public final bx9 a;
    public final int b;
    public final long c;
    public final long d;
    public final long e;

    public y6d(bx9 bx9Var, int i, long j, long j2) {
        this.a = bx9Var;
        this.b = i;
        this.c = j;
        long j3 = (j2 - j) / bx9Var.c;
        this.d = j3;
        this.e = i(j3);
    }

    @Override // u7a
    public final boolean d() {
        return true;
    }

    @Override // u7a
    public final boolean e() {
        return false;
    }

    @Override // u7a
    public final t7a f(long j) {
        bx9 bx9Var = this.a;
        long j2 = this.d - 1;
        long j3 = gmc.j((bx9Var.b * j) / (this.b * 1000000), 0L, j2);
        int i = bx9Var.c;
        long j4 = this.c;
        long i2 = i(j3);
        w7a w7aVar = new w7a(i2, (i * j3) + j4);
        if (i2 >= j || j3 == j2) {
            return new t7a(w7aVar, w7aVar);
        }
        long j5 = j3 + 1;
        return new t7a(w7aVar, new w7a(i(j5), (i * j5) + j4));
    }

    @Override // u7a
    public final long h() {
        return this.e;
    }

    public final long i(long j) {
        long j2 = j * this.b;
        long j3 = this.a.b;
        String str = gmc.a;
        return gmc.b0(j2, 1000000L, j3, RoundingMode.DOWN);
    }
}
