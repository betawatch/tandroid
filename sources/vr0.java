// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vr0(long j, long j2, long j3, ga2 ga2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ga2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                xr0 xr0Var = (xr0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                xr0Var.c(j2, j3, j, true);
                f1i.c(xr0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                t81.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                t81.p0 = valueOf;
                ((ga2) obj).a(t81.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ vr0(xr0 xr0Var, long j, long j2, long j3) {
        this.e = xr0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
