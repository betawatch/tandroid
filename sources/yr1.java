// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class yr1 implements Runnable {
    public final /* synthetic */ ov1 a;

    public yr1(ov1 ov1Var) {
        this.a = ov1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ov1 ov1Var = this.a;
        z77 z77Var = ov1Var.v5;
        if (z77Var == null || ov1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, z77Var.k.ttl_period - (ov1Var.getConnectionsManager().getCurrentTime() - ov1Var.v5.k.date));
        ov1Var.n9.setSubtext(ue6.a0(null, null, 2131753838, max < 86400 ? gl.h0(max, false, true) : ue6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        gl.e3(ov1Var.o9, 1000L);
    }
}
