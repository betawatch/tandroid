// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class xs6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ys6 b;

    public /* synthetic */ xs6(ys6 ys6Var, byte b) {
        this.a = b;
        this.b = ys6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                cm.f3(new nd6(this, (byte) 14));
                break;
            default:
                if (this.b.a0 != null) {
                    cm.f3(new nd6(this, (byte) 15));
                    break;
                }
                break;
        }
    }
}
