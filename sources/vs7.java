// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt7 b;
    public final /* synthetic */ jt7 c;

    public /* synthetic */ vs7(nt7 nt7Var, jt7 jt7Var, byte b) {
        this.a = b;
        this.b = nt7Var;
        this.c = jt7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt7 jt7Var = this.c;
        nt7 nt7Var = this.b;
        switch (b) {
            case 0:
                nt7Var.v1(jt7Var);
                break;
            default:
                nt7Var.getClass();
                jt7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = jt7Var.H;
                nt7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new rs7(nt7Var, (byte) 1));
                break;
        }
    }
}
