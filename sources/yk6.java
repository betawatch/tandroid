// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wl3 b;

    public /* synthetic */ yk6(wl3 wl3Var, byte b) {
        this.a = b;
        this.b = wl3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wl3 wl3Var = this.b;
        switch (b) {
            case 0:
                ol.d3(new yk6(wl3Var, (byte) 1));
                break;
            default:
                wl3Var.a("CANCELLED");
                break;
        }
    }
}
