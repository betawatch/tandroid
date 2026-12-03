// default package

import java.util.TimerTask;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vk6 extends TimerTask {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wk6 b;

    public /* synthetic */ vk6(wk6 wk6Var, byte b) {
        this.a = b;
        this.b = wk6Var;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                pl.e3(new rc6(this, (byte) 11));
                break;
            default:
                if (this.b.U != null) {
                    pl.e3(new rc6(this, (byte) 12));
                    break;
                }
                break;
        }
    }
}
