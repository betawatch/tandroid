// default package

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ws1 implements Runnable {
    public final /* synthetic */ kw1 a;

    public ws1(kw1 kw1Var) {
        this.a = kw1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        kw1 kw1Var = this.a;
        pa7 pa7Var = kw1Var.v5;
        if (pa7Var == null || kw1Var.n9 == null) {
            return;
        }
        int max = Math.max(0, pa7Var.k.ttl_period - (kw1Var.getConnectionsManager().getCurrentTime() - kw1Var.v5.k.date));
        kw1Var.n9.setSubtext(kh6.a0(null, null, 2131753838, max < 86400 ? bm.h0(max, false, true) : kh6.G(Math.round(max / 86400.0f), "Days", new Object[0])));
        bm.g3(kw1Var.o9, 1000L);
    }
}
