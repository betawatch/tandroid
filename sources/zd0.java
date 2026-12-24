// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public class zd0 implements v9a {
    public final /* synthetic */ byte a;
    public final long b;
    public final Object c;

    public zd0(long j, long j2) {
        this.a = (byte) 2;
        this.b = j;
        x9a x9aVar = j2 == 0 ? x9a.c : new x9a(0L, j2);
        this.c = new u9a(x9aVar, x9aVar);
    }

    @Override // v9a
    public final boolean d() {
        switch (this.a) {
            case 0:
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // v9a
    public final boolean e() {
        byte b = this.a;
        return false;
    }

    @Override // v9a
    public final u9a f(long j) {
        long j2;
        long j3;
        byte b = this.a;
        int i = 1;
        Object obj = this.c;
        switch (b) {
            case 0:
                be0 be0Var = (be0) obj;
                u9a b2 = be0Var.i[0].b(j);
                while (true) {
                    ek2[] ek2VarArr = be0Var.i;
                    if (i >= ek2VarArr.length) {
                        return b2;
                    }
                    u9a b3 = ek2VarArr[i].b(j);
                    if (b3.a.b < b2.a.b) {
                        b2 = b3;
                    }
                    i++;
                }
            case 1:
                bo4 bo4Var = (bo4) obj;
                bo4Var.k.getClass();
                a57 a57Var = bo4Var.k;
                long[] jArr = (long[]) a57Var.b;
                long[] jArr2 = (long[]) a57Var.c;
                int f = spc.f(jArr, spc.j((bo4Var.e * j) / 1000000, 0L, bo4Var.j - 1), false);
                if (f == -1) {
                    j3 = 0;
                    j2 = 0;
                } else {
                    j2 = jArr[f];
                    j3 = jArr2[f];
                }
                int i2 = bo4Var.e;
                long j4 = (j2 * 1000000) / i2;
                long j5 = this.b;
                x9a x9aVar = new x9a(j4, j3 + j5);
                if (j4 == j || f == jArr.length - 1) {
                    return new u9a(x9aVar, x9aVar);
                }
                int i3 = f + 1;
                return new u9a(x9aVar, new x9a((jArr[i3] * 1000000) / i2, j5 + jArr2[i3]));
            default:
                return (u9a) obj;
        }
    }

    @Override // v9a
    public final long h() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return ((bo4) this.c).b();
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
