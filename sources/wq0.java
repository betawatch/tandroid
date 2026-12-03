// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class wq0 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wq0(long j, long j2, long j3, ba2 ba2Var) {
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = ba2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Object obj = this.e;
        switch (b) {
            case 0:
                yq0 yq0Var = (yq0) obj;
                long j = this.d;
                long j2 = this.b;
                long j3 = this.c;
                yq0Var.c(j2, j3, j, true);
                q5f.c(yq0Var.currentAccount, j3);
                break;
            default:
                long j4 = this.b;
                long j5 = this.c;
                x71.l0 = Long.valueOf(j4 * j5);
                Long valueOf = Long.valueOf(this.d * j5);
                x71.m0 = valueOf;
                ((ba2) obj).a(x71.l0, valueOf);
                break;
        }
    }

    public /* synthetic */ wq0(yq0 yq0Var, long j, long j2, long j3) {
        this.e = yq0Var;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }
}
