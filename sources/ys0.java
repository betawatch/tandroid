// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ys0(long j, long j2, long j3, pc2 pc2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = pc2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                at0 at0Var = (at0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                at0Var.c(j2, j3, j, true);
                nnf.c(at0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                da1.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                da1.p0 = valueOf;
                ((pc2) obj).a(da1.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ ys0(at0 at0Var, long j, long j2, long j3) {
        this.e = at0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
