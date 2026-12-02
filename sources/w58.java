// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
