// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr1 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ byte b;
    public final /* synthetic */ wx1 c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yr1(int i, wx1 wx1Var, boolean z) {
        this.b = i;
        this.c = wx1Var;
        this.d = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        boolean z = this.d;
        wx1 wx1Var = this.c;
        byte b2 = this.b;
        switch (b) {
            case 0:
                wx1Var.vd(b2, z);
                break;
            default:
                if (b2 != 2) {
                    wx1Var.ra();
                    wx1Var.Qc();
                }
                xt2.f(b61.b0(wx1Var), b2, z);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ yr1(wx1 wx1Var, boolean z, int i) {
        this.c = wx1Var;
        this.d = z;
        this.b = i;
    }
}
