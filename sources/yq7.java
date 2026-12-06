// default package

import org.telegram.tgnet.tl.TL_feed;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rr7 b;
    public final /* synthetic */ nr7 c;

    public /* synthetic */ yq7(rr7 rr7Var, nr7 nr7Var, byte b) {
        this.a = b;
        this.b = rr7Var;
        this.c = nr7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nr7 nr7Var = this.c;
        rr7 rr7Var = this.b;
        switch (b) {
            case 0:
                rr7Var.r1(nr7Var);
                break;
            default:
                rr7Var.getClass();
                nr7Var.I = null;
                TL_feed.TL_feed_readFeed tL_feed_readFeed = new TL_feed.TL_feed_readFeed();
                tL_feed_readFeed.max_position = nr7Var.H;
                rr7Var.getConnectionsManager().sendRequest(tL_feed_readFeed, new uq7(rr7Var, (byte) 1));
                break;
        }
    }
}
