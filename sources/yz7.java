// default package

import org.telegram.tlgen.TLMethod_feed_readFeed;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o08 b;
    public final /* synthetic */ k08 c;

    public /* synthetic */ yz7(o08 o08Var, k08 k08Var, byte b) {
        this.a = b;
        this.b = o08Var;
        this.c = k08Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k08 k08Var = this.c;
        o08 o08Var = this.b;
        switch (b) {
            case 0:
                o08Var.z1(k08Var);
                break;
            default:
                o08Var.getClass();
                k08Var.K = null;
                TLMethod_feed_readFeed tLMethod_feed_readFeed = new TLMethod_feed_readFeed();
                tLMethod_feed_readFeed.max_position = k08Var.J;
                o08Var.getConnectionsManager().sendRequest(tLMethod_feed_readFeed, new sz7(o08Var, (byte) 1));
                break;
        }
    }
}
