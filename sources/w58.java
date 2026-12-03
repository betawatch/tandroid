// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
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
        pl.e3(new v58(this, (byte) 0));
    }
}
