// default package

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class v4a extends t4a {
    public final ys9 j;
    public final ys9 k;
    public final long l;

    public v4a(x79 x79Var, long j, long j2, long j3, long j4, long j5, ArrayList arrayList, long j6, ys9 ys9Var, ys9 ys9Var2, long j7, long j8) {
        super(x79Var, j, j2, j3, j5, arrayList, j6, j7, j8);
        this.j = ys9Var;
        this.k = ys9Var2;
        this.l = j4;
    }

    @Override // y4a
    public final y4a a() {
        return new v4a(this.a, this.b, 0L, this.d, this.l, this.e, this.f, this.i, this.j, this.k, this.g, this.h);
    }

    @Override // y4a
    public final x79 b(fh9 fh9Var) {
        ys9 ys9Var = this.j;
        if (ys9Var == null) {
            return this.a;
        }
        er4 er4Var = fh9Var.a;
        return new x79(0L, -1L, ys9Var.j(er4Var.k, 0L, 0L, er4Var.a));
    }

    @Override // t4a
    public final long e(long j) {
        if (this.f != null) {
            return r0.size();
        }
        long j2 = this.l;
        if (j2 != -1) {
            return (j2 - this.d) + 1;
        }
        if (j == -9223372036854775807L) {
            return -1L;
        }
        BigInteger multiply = BigInteger.valueOf(j).multiply(BigInteger.valueOf(this.b));
        BigInteger multiply2 = BigInteger.valueOf(this.e).multiply(BigInteger.valueOf(1000000L));
        RoundingMode roundingMode = RoundingMode.CEILING;
        int i = si0.a;
        return new BigDecimal(multiply).divide(new BigDecimal(multiply2), 0, roundingMode).toBigIntegerExact().longValue();
    }

    @Override // t4a
    public final x79 i(dh9 dh9Var, long j) {
        ArrayList arrayList = this.f;
        long j2 = j - this.d;
        long j3 = arrayList != null ? ((w4a) arrayList.get((int) j2)).a : j2 * this.e;
        er4 er4Var = dh9Var.a;
        return new x79(0L, -1L, this.k.j(er4Var.k, j, j3, er4Var.a));
    }
}
