// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xk6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;

    public /* synthetic */ xk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pm.h3(new zv5(this, (byte) 21));
                break;
            default:
                if (this.b.a0 != null) {
                    pm.h3(new zv5(this, (byte) 22));
                    break;
                }
                break;
        }
    }
}
