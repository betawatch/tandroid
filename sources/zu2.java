// default package

import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
