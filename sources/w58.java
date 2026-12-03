// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class w58 extends TimerTask {
    public final /* synthetic */ x58 a;

    public w58(x58 x58Var) {
        this.a = x58Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        x58 x58Var = this.a;
        if (x58Var.w == null) {
            return;
        }
        double currentTimeMillis = System.currentTimeMillis();
        x58Var.E = (int) (x58Var.E - (currentTimeMillis - x58Var.G));
        x58Var.G = currentTimeMillis;
        ol.d3(new v58(this, (byte) 0));
    }
}
