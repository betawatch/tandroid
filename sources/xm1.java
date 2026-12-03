// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xm1(bw1 bw1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = bw1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.U9(j2, j);
                break;
            default:
                bw1Var.s9(j2, j);
                break;
        }
    }
}
