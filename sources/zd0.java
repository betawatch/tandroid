// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public class zd0 implements a8a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public zd0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        c8a c8aVar = j2 == 0 ? c8a.c : new c8a(0L, j2);
        this.c = new z7a(c8aVar, c8aVar);
    }

    @Override // a8a
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // a8a
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // a8a
    public final z7a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                be0 be0Var = (be0) obj;
                z7a b2 = be0Var.i[0].b(j);
                while (true) {
                    ek2[] ek2VarArr = be0Var.i;
                    if (i >= ek2VarArr.length) {
                        return b2;
                    }
                    z7a b3 = ek2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                eo4 eo4Var = (eo4) obj;
                eo4Var.k.getClass();
                x37 x37Var = eo4Var.k;
                long[] jArr = (long[]) x37Var.b;
                long[] jArr2 = (long[]) x37Var.c;
                int f = smc.f(jArr, smc.j((eo4Var.e * j) / 1000000, 0L, eo4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = eo4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                c8a c8aVar = new c8a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new z7a(c8aVar, c8aVar);
                }
                int i3 = f + 1;
                return new z7a(c8aVar, new c8a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (z7a) obj;
        }
    }

    @Override // a8a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((eo4) this.c).b();
            default:
                return this.b;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zd0(long j) {
        this(j, 0L);
        this.a = (byte) 2;
    }

    public /* synthetic */ zd0(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }
}
