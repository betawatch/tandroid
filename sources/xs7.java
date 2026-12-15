// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pt7 b;
    public final /* synthetic */ lt7 c;

    public /* synthetic */ xs7(pt7 pt7Var, lt7 lt7Var, byte b) {
        this.a = b;
        this.b = pt7Var;
        this.c = lt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lt7 lt7Var = this.c;
        pt7 pt7Var = this.b;
        switch (b) {
            case 0:
                pt7Var.v1(lt7Var);
                break;
            default:
                pt7Var.getClass();
                lt7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = lt7Var.H;
                pt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ts7(pt7Var, (byte) 1));
                break;
        }
    }
}
