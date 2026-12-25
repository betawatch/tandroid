// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wx1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;

    public /* synthetic */ xo1(wx1 wx1Var, long j, long j2, byte b) {
        this.a = b;
        this.b = wx1Var;
        this.c = j;
        this.d = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        long j = this.d;
        long j2 = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.ca(j2, j);
                break;
            default:
                wx1Var.A9(j2, j);
                break;
        }
    }
}
