// default package

import org.telegram.messenger.support.LongSparseIntArray;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class yd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ nwc c;

    public /* synthetic */ yd7(gj7 gj7Var, nwc nwcVar, byte b) {
        this.a = b;
        this.b = gj7Var;
        this.c = nwcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        nwc nwcVar = this.c;
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                nm.h3(new yd7(gj7Var, nwcVar, b2));
                break;
            default:
                long G1 = xa7.G1(nwcVar.peer_id);
                boolean z = nwcVar.blocked;
                LongSparseIntArray longSparseIntArray = gj7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(G1);
                } else if (longSparseIntArray.indexOfKey(G1) < 0) {
                    longSparseIntArray.put(G1, 1);
                }
                gj7Var.getNotificationCenter().k(46, new Object[0]);
                gj7Var.S1().m0(G1, nwcVar.blocked_my_stories_from, false);
                break;
        }
    }
}
