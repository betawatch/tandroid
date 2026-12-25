// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bq0 b;

    public /* synthetic */ xp0(bq0 bq0Var, byte b) {
        this.a = b;
        this.b = bq0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bq0 bq0Var = this.b;
        switch (b) {
            case 0:
                bq0Var.dismiss();
                break;
            default:
                bq0Var.onBackPressed();
                break;
        }
    }
}
