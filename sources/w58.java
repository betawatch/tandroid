// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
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
