// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class zp0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zp0(long j, long j2, long j3, t82 t82Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = t82Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                bq0 bq0Var = (bq0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                bq0Var.c(j2, j3, j, true);
                t1f.c(bq0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                a71.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                a71.m0 = valueOf;
                ((t82) obj).a(a71.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ zp0(bq0 bq0Var, long j, long j2, long j3) {
        this.e = bq0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
