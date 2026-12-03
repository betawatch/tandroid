// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class v58 extends TimerTask {
    public final /* synthetic */ w58 a;

    public v58(w58 w58Var) {
        this.a = w58Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        w58 w58Var = this.a;
        if (w58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        w58Var.E = (int) (w58Var.E - (currentTimeMillis - w58Var.G));
        w58Var.G = currentTimeMillis;
        ol.d3(new u58(this, (byte) 0));
    }
}
