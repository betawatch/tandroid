// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class xs0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ xs0(long j, long j2, long j3, nc2 nc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = nc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                zs0 zs0Var = (zs0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                zs0Var.c(j2, j3, j, true);
                fmf.c(zs0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                ba1.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                ba1.p0 = valueOf;
                ((nc2) obj).a(ba1.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ xs0(zs0 zs0Var, long j, long j2, long j3) {
        this.e = zs0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
