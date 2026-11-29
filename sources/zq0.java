// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class zq0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ zq0(long j, long j2, long j3, q92 q92Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = q92Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                br0 br0Var = (br0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                br0Var.c(j2, j3, j, true);
                f2f.c(br0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                z71.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                z71.m0 = valueOf;
                ((q92) obj).a(z71.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ zq0(br0 br0Var, long j, long j2, long j3) {
        this.e = br0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
