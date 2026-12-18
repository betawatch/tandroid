// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class yr0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ yr0(long j, long j2, long j3, ob2 ob2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ob2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                as0 as0Var = (as0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                as0Var.c(j2, j3, j, true);
                alf.c(as0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                c91.o0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                c91.p0 = valueOf;
                ((ob2) obj).a(c91.o0, valueOf);
                break;
        }
    }

    public /* synthetic */ yr0(as0 as0Var, long j, long j2, long j3) {
        this.e = as0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
