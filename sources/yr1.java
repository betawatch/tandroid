// default package

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yr1 implements Runnable {
    public final /* synthetic */ ov1 a;

    public yr1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ov1 ov1Var = this.a;
        a87 a87Var = ov1Var.v5;
        if (a87Var == null || ov1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, a87Var.k.ttl_period - (ov1Var.getConnectionsManager().getCurrentTime() - ov1Var.v5.k.date));
        ov1Var.n9.setSubtext(ve6.a0(null, null, 2131753838, max < 86400 ? gl.h0(max, false, true) : ve6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        gl.e3(ov1Var.o9, 1000L);
    }
}
