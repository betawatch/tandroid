// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class vb8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ytb b;

    public /* synthetic */ vb8(ytb ytbVar, byte b) {
        this.a = b;
        this.b = ytbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ytb ytbVar = this.b;
        switch (b) {
            case 0:
                nc8 nc8Var = ytbVar.U1;
                if (nc8Var != null) {
                    nc8Var.E0();
                    break;
                }
                break;
            default:
                ytbVar.k2.t1.setVisibility(8);
                break;
        }
    }
}
