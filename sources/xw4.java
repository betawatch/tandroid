// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class xw4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax4 b;

    public /* synthetic */ xw4(ax4 ax4Var, byte b) {
        this.a = b;
        this.b = ax4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ax4 ax4Var = this.b;
        switch (b) {
            case 0:
                ax4Var.dismiss();
                break;
            default:
                ax4Var.z0();
                break;
        }
    }
}
