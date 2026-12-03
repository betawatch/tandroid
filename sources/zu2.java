// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Runnable b;

    public /* synthetic */ zu2(Runnable runnable, byte b) {
        this.a = b;
        this.b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Runnable runnable = this.b;
        switch (b) {
            case 0:
                ConnectionsManager.lambda$cancelRequest$9(runnable);
                break;
            case 1:
                runnable.run();
                break;
            case 2:
                if (runnable != null) {
                    runnable.run();
                    break;
                }
                break;
            case 3:
                OpusDred.lambda$whenReadyForGroupCall$2(runnable);
                break;
            case 4:
                ol.r(runnable);
                ol.d3(runnable);
                break;
            case 5:
                ol.r(runnable);
                ol.d3(runnable);
                break;
            default:
                ol.r(runnable);
                ol.d3(runnable);
                break;
        }
    }
}
