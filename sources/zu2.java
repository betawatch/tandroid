// default package

import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class zu2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;

    public /* synthetic */ zu2(boolean z, int i, int i2) {
        this.a = (byte) 2;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ConnectionsManager.lambda$onPremiumFloodWait$21(this.b, this.c, this.d);
                break;
            case 1:
                ConnectionsManager.lambda$onRequestNewServerIpAndPort$16(this.b, this.c, this.d);
                break;
            default:
                ConnectionsManager.lambda$onPremiumFloodWait$20(this.c, this.b, this.d);
                break;
        }
    }

    public /* synthetic */ zu2(int i, boolean z, int i2, byte b) {
        this.a = b;
        this.b = i;
        this.c = z;
        this.d = i2;
    }
}
