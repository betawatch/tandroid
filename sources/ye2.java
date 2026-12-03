// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ye2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gf2 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ye2(gf2 gf2Var, long j, byte b) {
        this.a = b;
        this.b = gf2Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.c;
        gf2 gf2Var = this.b;
        switch (b) {
            case 0:
                gf2Var.n = j;
                gf2Var.r = true;
                gf2Var.d0();
                break;
            default:
                gf2Var.i0(j);
                break;
        }
    }
}
