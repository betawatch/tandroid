// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class xq0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xq0(long j, long j2, long j3, ca2 ca2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ca2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                zq0 zq0Var = (zq0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                zq0Var.c(j2, j3, j, true);
                p5f.c(zq0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                y71.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                y71.m0 = valueOf;
                ((ca2) obj).a(y71.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ xq0(zq0 zq0Var, long j, long j2, long j3) {
        this.e = zq0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
