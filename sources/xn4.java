// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yn4 b;

    public /* synthetic */ xn4(yn4 yn4Var, byte b) {
        this.a = b;
        this.b = yn4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yn4 yn4Var = this.b;
        switch (b) {
            case 0:
                yn4Var.d();
                break;
            case 1:
                yn4Var.a();
                break;
            default:
                yn4Var.b(yn4Var.H);
                break;
        }
    }
}
