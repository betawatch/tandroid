// default package

import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class wk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cq7 b;
    public final /* synthetic */ TL_update.TL_updatePeerBlocked c;

    public /* synthetic */ wk7(cq7 cq7Var, TL_update.TL_updatePeerBlocked tL_updatePeerBlocked, byte b) {
        this.a = b;
        this.b = cq7Var;
        this.c = tL_updatePeerBlocked;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        TL_update.TL_updatePeerBlocked tL_updatePeerBlocked = this.c;
        cq7 cq7Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new wk7(cq7Var, tL_updatePeerBlocked, b2));
                break;
            default:
                long F1 = qh7.F1(tL_updatePeerBlocked.peer_id);
                boolean z = tL_updatePeerBlocked.blocked;
                LongSparseIntArray longSparseIntArray = cq7Var.C0;
                if (!z) {
                    longSparseIntArray.delete(F1);
                } else if (longSparseIntArray.indexOfKey(F1) < 0) {
                    longSparseIntArray.put(F1, 1);
                }
                cq7Var.getNotificationCenter().k(46, new Object[0]);
                cq7Var.S1().m0(F1, tL_updatePeerBlocked.blocked_my_stories_from, false);
                break;
        }
    }
}
