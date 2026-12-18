// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xy7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pz7 b;
    public final /* synthetic */ lz7 c;

    public /* synthetic */ xy7(pz7 pz7Var, lz7 lz7Var, byte b) {
        this.a = b;
        this.b = pz7Var;
        this.c = lz7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        lz7 lz7Var = this.c;
        pz7 pz7Var = this.b;
        switch (b) {
            case 0:
                pz7Var.C1(lz7Var);
                break;
            default:
                pz7Var.getClass();
                lz7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = lz7Var.H;
                pz7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new ty7(pz7Var, (byte) 1));
                break;
        }
    }
}
